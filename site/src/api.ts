import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/nonogram';

interface User {
    username: string;
    password: string;
    email?: string;
}

export const registerUser = async (user: User) => {
    try {
        await axios.post(`${API_BASE_URL}/register`, user);
    } catch (error) {
        console.error('Error registering user:', error);
        throw error;
    }
};

export const loginUser = async (username: string, password: string) => {
    try {
        const response = await axios.post(`${API_BASE_URL}/login`, null, {
            params: { username, password },
        });
        return response.data;
    } catch (error) {
        console.error('Error logging in:', error);
        throw error;
    }
};

export const getCurrentUser = async () => {
    try {
        const response = await axios.get(`${API_BASE_URL}/currentUser`);
        return response.data;
    } catch (error) {
        console.error('Error getting current user:', error);
        throw error;
    }
};

export const getNumberOfLevels = async () => {
    try {
        const response = await axios.get(`${API_BASE_URL}/levels`);
        return response.data;
    } catch (error) {
        console.error('Error getting number of levels:', error);
        throw error;
    }
};

export const getGameField = async (levelNumber: number) => {
    try {
        const response = await axios.get(`${API_BASE_URL}/level/${levelNumber}`);
        return response.data;
    } catch (error) {
        console.error('Error getting game field:', error);
        throw error;
    }
};

export const getTopScores = async (game: string) => {
    try {
        const response = await axios.get(`http://localhost:8080/api/score/${game}`);
        return response.data;
    } catch (error) {
        console.error('Error getting top scores:', error);
        throw error;
    }
};

// Функция для обработки нажатия на клавишу
export const sendKeyPress = async (row: number, column: number, levelNumber: number) => {
    try {
        // Отправляем POST запрос на сервер
        const response = await axios.post(`${API_BASE_URL}/keypress?row=${row}&column=${column}&levelNumber=${levelNumber}`);


        // Возвращаем результат запроса
        return response.data;
    } catch (error) {
        // Обрабатываем ошибку, если таковая возникла
        console.error('Error sending key press:', error);
        throw error;
    }
};


export const handleWin = async (levelNumber: number) => {
    try {
        const response = await axios.get(`${API_BASE_URL}/win?levelNumber=${levelNumber}`);
        return response.data;
    } catch (error) {
        console.error('Error handling win:', error);
        throw error;
    }
};

