import React, { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import './LevelList.css';
import {getNumberOfLevels} from "../../api.ts";

interface LevelListProps {
    onLevelSelect: (levelNumber: number) => void;
}

const LevelList: React.FC<LevelListProps> = ({ onLevelSelect }) => {
    const [levels, setLevels] = useState<number[]>([]);
    const [currentIndex, setCurrentIndex] = useState(0);
    const navigate = useNavigate();

    useEffect(() => {
        const fetchNumberOfLevels = async () => {
            try {
                const numberOfLevels = await getNumberOfLevels();
                const levelsArray = Array.from({ length: numberOfLevels }, (_, i) => i + 1);
                setLevels(levelsArray);
            } catch (error) {
                console.error('Ошибка получения количества уровней:', error);
            }
        };

        fetchNumberOfLevels();
    }, []);

    const handlePrev = () => {
        setCurrentIndex((currentIndex - 1 + levels.length) % levels.length);
    };

    const handleNext = () => {
        setCurrentIndex((currentIndex + 1) % levels.length);
    };

    const handleLevelSelect = (levelNumber: number) => {
        onLevelSelect(levelNumber);
        navigate('/game', { state: { levelNumber } });
    };

    return (
        <div className="level-list">
            <button style={{ color: '#6b46c1' }} onClick={handlePrev}>
                <svg xmlns="http://www.w3.org/2000/svg" role="img" aria-hidden="true" focusable="false" height="1em" viewBox="0 0 320 512">
                    <path style={{ fill: 'currentcolor' }} d="M9.4 233.4c-12.5 12.5-12.5 32.8 0 45.3l192 192c12.5 12.5 32.8 12.5 45.3 0s12.5-32.8 0-45.3L77.3 256 246.6 86.6c12.5-12.5 12.5-32.8 0-45.3s-32.8-12.5-45.3 0l-192 192z" />
                </svg>
            </button>
            <ul className="level-container">
                {levels.map((level, index) => (
                    <li
                        key={level}
                        className={`level-item ${
                            index === currentIndex
                                ? 'main-level'
                                : index === (currentIndex + 1) % levels.length
                                    ? 'next-level'
                                    : index === (currentIndex - 1 + levels.length) % levels.length
                                        ? 'prev-level'
                                        : 'hidden-level'
                        }`}
                        onClick={() => handleLevelSelect(level)}
                    >
                        <img src={`/src/assets/level-${level}.jpg`} alt={`Level ${level}`} />
                    </li>
                ))}
            </ul>
            <button style={{ color: '#6b46c1' }} onClick={handleNext}>
                <svg xmlns="http://www.w3.org/2000/svg" role="img" aria-hidden="true" focusable="false" height="1em" viewBox="0 0 320 512">
                    <path style={{ fill: 'currentcolor' }} d="M310.6 233.4c12.5 12.5 12.5 32.8 0 45.3l-192 192c-12.5 12.5-32.8 12.5-45.3 0s-12.5-32.8 0-45.3L242.7 256 73.4 86.6c-12.5-12.5-12.5-32.8 0-45.3s32.8-12.5 45.3 0l192 192z" />
                </svg>
            </button>
        </div>
    );
};

export default LevelList;