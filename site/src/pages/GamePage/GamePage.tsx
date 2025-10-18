import React, { useState } from 'react';
import { Link } from 'react-router-dom';
import './GamePage.css';
import GameBoard from "../../components/GameBoard/GameBoard.tsx";

const GamePage: React.FC = () => {
    const [lost, setLost] = useState(false);

    return (
        <div className="game-page">
            <h1>Nonogram</h1>

            {lost && (
                <div className="lost-popup">
                    <h2>YOU LOSE!</h2>
                </div>
            )}
            {!lost&& (
                <GameBoard setLost={setLost} />
            )}
            <Link to="/home" className="back-button">Back to Home</Link>
        </div>
    );
};

export default GamePage;
