import React, { useState } from 'react';
import {Link, useNavigate} from 'react-router-dom';
import './RegisterPage.css';
import RegisterForm from "../../components/RegisterForm/RegisterForm.tsx";
import {registerUser} from "../../api.ts";

const RegisterPage: React.FC = () => {
    const [name, setName] = useState('');
    const [email, setEmail] = useState('');
    const [password, setPassword] = useState('');
    const navigate = useNavigate();

    const handleRegister = async () => {
        try {
            await registerUser({ username: name, password: password, email: email });
            navigate('/');
        } catch (error) {
            console.error('Ошибка регистрации:', error);
        }
    };

    return (
        <div className="register-page">
            <div className="register-container">
                <div className="logo-container">
                    <img src="/src/assets/logo.png" alt="Logo" className="logo" />
                    <h2>Create Account</h2>
                </div>
                <RegisterForm
                    name={name}
                    setName={setName}
                    email={email}
                    setEmail={setEmail}
                    password={password}
                    setPassword={setPassword}
                    handleRegister={handleRegister}
                />
                <div className="login-link">
                    Already have an account? <Link to="/">Login</Link>
                </div>
            </div>
        </div>
    );
};

export default RegisterPage;