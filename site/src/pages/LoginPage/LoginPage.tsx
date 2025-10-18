// LoginPage.tsx
import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import './LoginPage.css';
import LoginForm from "../../components/LoginForm/LoginForm.tsx";
import { loginUser } from "../../api.ts";
import {useAuth} from "../../AuthContext.tsx";

const LoginPage: React.FC = () => {
    const [username, setUsername] = useState('');
    const [password, setPassword] = useState('');
    const navigate = useNavigate();
    const { setLoggedInUser } = useAuth();

    const handleLogin = async () => {
        try {
            const authenticated = await loginUser(username, password);
            if (authenticated) {
                setLoggedInUser(username);
                navigate('/home');
            } else {
                console.log('Неверный логин или пароль');
            }
        } catch (error) {
            console.error('Ошибка входа:', error);
        }
    };

    return (
        <div className="login-page">
            <div className="login-container">
                <div className="logo-container">
                    <img src="/src/assets/logo.png" alt="Logo" className="logo" />
                    <h2>Login</h2>
                    <p>I've been waiting for you :)</p>
                </div>
                <LoginForm
                    username={username}
                    setUsername={setUsername}
                    password={password}
                    setPassword={setPassword}
                    handleLogin={handleLogin}
                />
                <div className="register-link">
                    Don't have an account? <Link to="/register">Sign up</Link>
                </div>
            </div>
        </div>
    );
};

export default LoginPage;
