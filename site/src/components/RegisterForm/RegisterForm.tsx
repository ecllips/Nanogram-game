import React from 'react';
import './RegisterForm.css';

interface RegisterFormProps {
    name: string;
    setName: (name: string) => void;
    email: string;
    setEmail: (email: string) => void;
    password: string;
    setPassword: (password: string) => void;
    handleRegister: () => void;
}

const RegisterForm: React.FC<RegisterFormProps> = ({
                                                       name,
                                                       setName,
                                                       email,
                                                       setEmail,
                                                       password,
                                                       setPassword,
                                                       handleRegister,
                                                   }) => {
    return (
        <div className="register-form">
            <div className="form-group">
                <input
                    type="text"
                    placeholder="Name"
                    value={name}
                    onChange={(e) => setName(e.target.value)}
                    className="form-input"
                />
            </div>
            <div className="form-group">
                <input
                    type="email"
                    placeholder="Email"
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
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
            <button onClick={handleRegister} className="register-button">
                SIGN UP
            </button>
        </div>
    );
};

export default RegisterForm;