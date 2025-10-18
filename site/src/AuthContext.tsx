// AuthContext.tsx
import React, { createContext, useContext, useState } from 'react';

interface AuthContextType {
    username: string | null;
    setLoggedInUser: (username: string | null) => void;
}

const AuthContext = createContext<AuthContextType>({
    username: null,
    setLoggedInUser: () => {},
});

export const useAuth = () => useContext(AuthContext);

export const AuthProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
    const [username, setUsername] = useState<string | null>(null);

    const setLoggedInUser = (username: string | null) => {
        setUsername(username);
    };

    return (
        <AuthContext.Provider value={{ username, setLoggedInUser }}>
            {children}
        </AuthContext.Provider>
    );
};
