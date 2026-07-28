import { createContext, useContext, useEffect, useState } from "react";

import userService from "../services/userService";

const AuthContext = createContext();

export function AuthProvider({ children }) {

    const [token, setToken] = useState(

        localStorage.getItem("token")

    );

    const [user, setUser] = useState(null);

    const [loading, setLoading] = useState(true);

    useEffect(() => {

        initialize();

    }, []);

    const initialize = async () => {

        const savedToken = localStorage.getItem("token");

        if (!savedToken) {

            setLoading(false);

            return;

        }

        try {

            setToken(savedToken);

            const currentUser =
                await userService.getCurrentUser();

            setUser(currentUser);

        }

        catch {

            logout();

        }

        finally {

            setLoading(false);

        }

    };

    const login = async (jwtToken) => {

        localStorage.setItem("token", jwtToken);

        setToken(jwtToken);

        const currentUser =
            await userService.getCurrentUser();

        setUser(currentUser);

    };

    const logout = () => {

        localStorage.removeItem("token");

        setToken(null);

        setUser(null);

        window.location.href = "/login";

    };

    return (

        <AuthContext.Provider

            value={{

                token,

                user,

                loading,

                login,

                logout

            }}

        >

            {children}

        </AuthContext.Provider>

    );

}

export const useAuth = () => useContext(AuthContext);