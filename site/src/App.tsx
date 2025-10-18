import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import LoginPage from "./pages/LoginPage/LoginPage.tsx";
import RegisterPage from "./pages/RegisterPage/RegisterPage.tsx";
import HomePage from "./pages/HomePage/HomePage.tsx";
import GamePage from "./pages/GamePage/GamePage.tsx";
import {AuthProvider} from "./AuthContext.tsx";

function App() {
    return (
        <AuthProvider>
            <Router>
                <Routes>
                    <Route path="/" element={<LoginPage />} />
                    <Route path="/register" element={<RegisterPage />} />
                    <Route path="/home" element={<HomePage />} />
                    <Route path="/game" element={<GamePage />} />
                </Routes>
            </Router>
        </AuthProvider>
    );
}

export default App;
