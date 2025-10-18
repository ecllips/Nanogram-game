import React, { useState, useEffect } from 'react';
import { getGameField, handleWin, sendKeyPress } from "../../api.ts";
import styled from "styled-components";
import { useLocation } from "react-router-dom";

interface GameField {
    puzzle: number[][];
    rowHints: number[][];
    colHints: number[][];
}

interface TileProps {
    n: number;
    size: number;
    color: string;
}

interface GameBoardProps {
    setLost: React.Dispatch<React.SetStateAction<boolean>>;
}

const BoardWrapper = styled.div`
    width: 50vw;
    height: 50vw;
    max-width: 60vh;
    max-height: 60vh;
    border: 2px solid #9b59b6;
    box-sizing: border-box;
    display: flex;
    flex-wrap: wrap;
    position: relative;
    margin-top: 5vw;
    background: linear-gradient(135deg, #e84393, #9b59b6);
`;

const Tile = styled.div<TileProps>`
    width: ${({ size }) => `calc(100% / ${size})`};
    height: ${({ size }) => `calc(100% / ${size})`};
    border: 1px solid black;
    background: ${({ color }) => color};
    box-sizing: border-box;
    cursor: pointer;
    user-select: none;
    &:hover {
        filter: brightness(0.9);
    }
`;

const Rows = styled.div<{ size: number }>`
    display: flex;
    flex-direction: column;
    position: absolute;
    height: 100%;
    right: 100%;
    top: 0;
    align-items: flex-end;
`;

const Row = styled.div<{ size: number }>`
    height: calc(100% / ${({ size }) => size});
    width: calc(100% / ${({ size }) => size});
    display: flex;
    align-items: center;
    justify-content: flex-end;
    div {
        margin-right: 5px;
    }
`;

const getColor = (value: number) => {
    switch (value) {
        case 0:
            return '#f8f8f8';
        case 1:
            return '#9b59b6';
        case 2:
            return '#e84393';
        case 3:
            return '#e8cd43';
        case 4:
            return '#000000';
        default:
            return '#f8f8f8';
    }
};

const Cols = styled.div<{ size: number }>`
    display: flex;
    align-items: flex-end;
    position: absolute;
    left: 0;
    width: 100%;
    bottom: 100%;
`;

const Col = styled.div<{ size: number }>`
    height: calc(100% / ${({ size }) => size});
    width: calc(100% / ${({ size }) => size});
    display: flex;
    align-items: center;
    flex-direction: column;
    div {
        margin-bottom: 5px;
    }
`;

const HeartIcon = styled.span`
  font-size: 24px;
  color: #e84393;
  margin-right: 5px;
`;

const Heart: React.FC = () => {
    return <HeartIcon>&#x2665;</HeartIcon>;
};

const GameBoard: React.FC<GameBoardProps> = ({ setLost }) => {
    const [gameField, setGameField] = useState<GameField | null>(null);
    const [board, setBoard] = useState<number[][]>([]);
    const [valid, setValid] = useState(false);
    const location = useLocation();
    const [winPicture, setWinPicture] = useState<number[][] | null>(null);
    const levelNumber = location.state?.levelNumber;
    const [lives, setLives] = useState(3);

    useEffect(() => {
        const fetchGameField = async () => {
            try {
                const gameFieldData = await getGameField(levelNumber);
                setGameField(gameFieldData);
                const initialBoardState = gameFieldData.puzzle.map((col: number[]) =>
                    col.map(() => 0)
                );
                setBoard(initialBoardState);
            } catch (error) {
                console.error('Error fetching game field:', error);
            }
        };

        if (levelNumber) {
            fetchGameField();
        }
    }, [levelNumber]);

    const handleGameWin = async () => {
        try {
            const { winPicture: serverWinPicture } = await handleWin(levelNumber);
            setWinPicture(serverWinPicture);
            setBoard(serverWinPicture);
        } catch (error) {
            console.error('Error handling win:', error);
        }
    };

    const handleTileClick = async (i: number, j: number, e: React.MouseEvent) => {
        e.preventDefault();
        let n = 1;
        if (e.type === 'contextmenu') {
            n = 2;
        }
        if (e.metaKey || e.ctrlKey) {
            n = 0;
        }
        try {
            const response = await sendKeyPress(i, j, levelNumber);

            if (response === "Incorrect") {
                n = 2;
                setLives((prevLives) => prevLives - 1);
            } else if (response === "Loose") {
                setLost(true);
                setLives(0);
            }
        } catch (error) {
            console.error('Error sending key press:', error);
        }

        setBoard((prevBoard) => {
            const newBoard = prevBoard.slice().map((row) => row.slice());
            newBoard[i][j] = n;
            setValid(match(gameField?.puzzle || [], newBoard));
            if (match(gameField?.puzzle || [], newBoard)) {
                handleGameWin();
            }
            return newBoard;
        });
    };

    const handleTileMouseOver = (i: number, j: number, e: React.MouseEvent) => {
        if (e.buttons === 1 || e.buttons === 2) {
            const n = (e.metaKey || e.ctrlKey) ? 0 : e.buttons;
            setBoard((prevBoard) => {
                const newBoard = prevBoard.slice().map((row) => row.slice());
                newBoard[i][j] = n;
                return newBoard;
            });
        }
    };

    const countRows = () => {
        return gameField?.rowHints || [];
    };

    const countCols = () => {
        return gameField?.colHints || [];
    };

    const match = (arr1: number[][], arr2: number[][]) => {
        for (let i = 0; i < arr1.length; i++) {
            for (let j = 0; j < arr1[i].length; j++) {
                if (arr1[i][j] === 1) {
                    if (arr1[i][j] !== arr2[i][j]) {
                        return false;
                    }
                }
            }
        }
        return true;
    };

    return (
        <div>
            {gameField && (
                <div>
                    <BoardWrapper>
                        <Cols size={gameField.puzzle.length}>
                            {countCols().map((col, i) => (
                                <Col key={i} size={gameField.puzzle.length}>
                                    {col.map((n, j) => (
                                        <div key={`${i}-${j}`}>{n}</div>
                                    ))}
                                </Col>
                            ))}
                        </Cols>
                        {board.map((row, i) =>
                            row.map((t, j) => (
                                <Tile
                                    key={`${i}-${j}`}
                                    n={winPicture ? winPicture[i][j] : t}
                                    size={gameField.puzzle.length}
                                    color={winPicture ? getColor(winPicture[i][j]) : getColor(t)}
                                    onMouseDown={(e) => handleTileClick(i, j, e)}
                                    onContextMenu={(e) => handleTileClick(i, j, e)}
                                    onMouseEnter={(e) => handleTileMouseOver(i, j, e)}
                                    onMouseLeave={(e) => handleTileMouseOver(i, j, e)}
                                />
                            ))
                        )}
                        <Rows size={gameField.puzzle.length}>
                            {countRows().map((row, i) => (
                                <Row key={i} size={gameField.puzzle.length}>
                                    {row.map((n, j) => (
                                        <div key={`${i}-${j}`}>{n}</div>
                                    ))}
                                </Row>
                            ))}
                        </Rows>
                    </BoardWrapper>
                    <div>
                        {Array(lives).fill(null).map((_, index) => (
                            <Heart key={index}/>
                        ))}
                    </div>
                    {!valid && !winPicture && <div><h2>KEEP TRYING</h2></div>}
                    {winPicture && (
                        <div>
                            <h2>YOU WIN!</h2>
                        </div>
                    )}
                </div>
            )}
        </div>
    );
};

export default GameBoard;
