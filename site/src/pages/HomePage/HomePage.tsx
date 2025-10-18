// HomePage.tsx
import React, { useState } from 'react';
import './HomePage.css';
import LeaderboardModal from '../../components/LeaderboardModal/LeaderboardModal.tsx';
import LevelList from '../../components/LevelList/LevelList.tsx';
import { FaTrophy, FaUser } from 'react-icons/fa';
import { Link } from 'react-router-dom';

const HomePage: React.FC = () => {
    const [showLeaderboard, setShowLeaderboard] = useState(false);
    const handleLevelSelect = (levelNumber: number) => {
        // Переход на страницу игры с выбранным номером уровня
        console.log('Выбран уровень:', levelNumber);
    };

    const toggleLeaderboard = () => {
        setShowLeaderboard(!showLeaderboard);
    };

    return (
        <div className={`home-page ${showLeaderboard ? 'leaderboard-open' : ''}`}>
            <div className="leaderboard-icon" onClick={toggleLeaderboard}>
                <FaTrophy />
            </div>
            <div className="user-icon">
                <Link to={'/'}>
                    <FaUser />
                </Link>
            </div>
            <div className="content-container">
                {!showLeaderboard && <LevelList onLevelSelect={handleLevelSelect} />}
                {showLeaderboard && <LeaderboardModal onClose={toggleLeaderboard} />}
            </div>
        </div>
    );
};

export default HomePage;
