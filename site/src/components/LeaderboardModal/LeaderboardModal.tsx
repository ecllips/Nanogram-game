// LeaderboardModal.tsx
import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './LeaderboardModal.css';
import { getTopScores } from "../../api.ts";
import {useAuth} from "../../AuthContext.tsx";

interface LeaderboardModalProps {
    onClose: () => void;
}

const LeaderboardModal: React.FC<LeaderboardModalProps> = ({ onClose }) => {
    const [topScores, setTopScores] = useState([]);
    const [comment, setComment] = useState("");
    const [rating, setRating] = useState(0);
    const { username } = useAuth(); // Получаем имя пользователя из контекста

    useEffect(() => {
        fetchTopScores();
    }, []);

    const fetchTopScores = async () => {
        try {
            const scores = await getTopScores("Nonogram"); // Замените на правильное имя вашей игры
            setTopScores(scores);
        } catch (error) {
            // Обработка ошибки
        }
    };

    const handleCommentChange = (event: React.ChangeEvent<HTMLInputElement>) => {
        setComment(event.target.value);
    };

    const handleRatingChange = (event: React.ChangeEvent<HTMLInputElement>) => {
        setRating(parseInt(event.target.value));
    };

    const handleSubmitCommentAndRating = async () => {
        try {
            const currentDate = new Date().toISOString(); // Получаем текущую дату и время в формате ISO

            // Проверяем, что имя пользователя доступно
            if (!username) {
                console.error("Username is not available");
                return;
            }

            // Отправляем запросы только если имя пользователя доступно
            await axios.post(`http://localhost:8080/api/comment`, {
                player: username,
                game: "Nonogram", // Замените на имя вашей игры
                comment: comment,
                date: currentDate // Добавляем текущую дату и время
            });

            await axios.post(`http://localhost:8080/api/rating`, {
                player: username,
                game: "Nonogram", // Замените на имя вашей игры
                rating: rating,
                date: currentDate // Добавляем текущую дату и время
            });

            setComment("");
            setRating(0);
        } catch (error) {
            console.error('Error submitting comment and rating:', error);
            // Обработка ошибки
        }
    };


    return (
        <div className="leaderboard-modal">
            <div className="modal-content">
                <span className="close-button" onClick={onClose}>
                    &times;
                </span>
                <h2 className="gradient-text">Таблица лидеров</h2>
                <ol className="leaderboard-list">
                    {topScores.map((score: any, index: number) => (
                        <li key={index} className="leaderboard-item">
                            <div className="player-info">
                                <span className="player-name">{score.player}</span>
                                <span className="player-score">{score.points}</span>
                            </div>
                            <div className="player-rank gradient-text">{index + 1}</div>
                        </li>
                    ))}
                </ol>
                <div className="comment-form">
                    <input type="text" placeholder="Your comment" value={comment} onChange={handleCommentChange} />
                    <input type="number" placeholder="Your rating" value={rating} onChange={handleRatingChange} />
                    <button onClick={handleSubmitCommentAndRating}>Отправить</button>
                </div>
            </div>
        </div>
    );
};

export default LeaderboardModal;
