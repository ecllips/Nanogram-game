import React from 'react';
import { Link } from 'react-router-dom';
import './LoginForm.css';

interface LoginFormProps {
    username: string;
    setUsername: (username: string) => void;
    password: string;
    setPassword: (password: string) => void;
    handleLogin: () => void;
}

const LoginForm: React.FC<LoginFormProps> = ({
                                                 username,
                                                 setUsername,
                                                 password,
                                                 setPassword,
                                                 handleLogin,
                                             }) => {
    return (
        <div className="login-form">
            <h2>Welcome back.</h2>
            <div className="form-group">
                <input
                    type="username"
                    placeholder="Username"
                    value={username}
                    onChange={(e) => setUsername(e.target.value)}
                    className="form-input"
                />
            </div>
            <div className="form-group">
                <input
                    type="password"
                    placeholder="Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    className="form-input"
                />
            </div>
            <div className="forgot-password">
                <Link to="#">Forgot your password?</Link>
            </div>
            <button onClick={handleLogin} className="login-button">
                LOGIN
            </button>
        </div>
    );
};

export default LoginForm;