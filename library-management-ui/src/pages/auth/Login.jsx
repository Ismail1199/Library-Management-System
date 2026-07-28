import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { BookOpen, Eye, EyeOff } from "lucide-react";
import toast from "react-hot-toast";

import authService from "../../services/authService";
import { useAuth } from "../../context/AuthContext";

export default function Login() {

    const [showPassword, setShowPassword] = useState(false);

    const [email, setEmail] = useState("");

    const [password, setPassword] = useState("");

    const [loading, setLoading] = useState(false);

    const navigate = useNavigate();

    const { login } = useAuth();

    const handleLogin = async (e) => {

        e.preventDefault();

        setLoading(true);

        try {

            const response = await authService.login(email, password);

            await login(response.token);

            toast.success("Login Successful");

            navigate("/dashboard");

        } catch (error) {

            toast.error(
                error.response?.data?.message ||
                "Invalid email or password"
            );

        } finally {

            setLoading(false);

        }

    };

    return (

        <div className="min-h-screen flex">

            {/* Left Section */}

            <div className="hidden lg:flex w-1/2 bg-indigo-700 text-white items-center justify-center">

                <div className="max-w-md">

                    <BookOpen size={70} className="mb-6" />

                    <h1 className="text-5xl font-bold mb-6">
                        Library Management System
                    </h1>

                    <p className="text-lg text-indigo-100 leading-8">
                        Search books across multiple libraries,
                        check availability instantly,
                        and manage inventory efficiently.
                    </p>

                </div>

            </div>

            {/* Right Section */}

            <div className="flex-1 flex items-center justify-center bg-slate-100">

                <div className="bg-white shadow-xl rounded-2xl w-full max-w-md p-10">

                    <h2 className="text-3xl font-bold text-slate-800 mb-2">
                        Welcome Back
                    </h2>

                    <p className="text-slate-500 mb-8">
                        Login to continue
                    </p>

                    <form
                        onSubmit={handleLogin}
                        className="space-y-6"
                    >

                        <div>

                            <label className="block mb-2 text-sm font-medium">
                                Email
                            </label>

                            <input
                                type="email"
                                value={email}
                                onChange={(e) => setEmail(e.target.value)}
                                placeholder="Enter email"
                                required
                                className="w-full border rounded-lg p-3 focus:ring-2 focus:ring-indigo-500 outline-none"
                            />

                        </div>

                        <div>

                            <label className="block mb-2 text-sm font-medium">
                                Password
                            </label>

                            <div className="relative">

                                <input
                                    type={showPassword ? "text" : "password"}
                                    value={password}
                                    onChange={(e) => setPassword(e.target.value)}
                                    placeholder="Enter password"
                                    required
                                    className="w-full border rounded-lg p-3 pr-12 focus:ring-2 focus:ring-indigo-500 outline-none"
                                />

                                <button
                                    type="button"
                                    onClick={() => setShowPassword(!showPassword)}
                                    className="absolute right-4 top-3 text-gray-500"
                                >

                                    {
                                        showPassword
                                            ? <EyeOff size={20} />
                                            : <Eye size={20} />
                                    }

                                </button>

                            </div>

                        </div>

                        <button
                            type="submit"
                            disabled={loading}
                            className="w-full bg-indigo-600 text-white py-3 rounded-lg hover:bg-indigo-700 transition disabled:bg-gray-400"
                        >

                            {loading ? "Logging in..." : "Login"}

                        </button>

                    </form>

                    <div className="mt-8 text-center text-sm">

                        Don't have an account?

                        <Link
                            to="/register"
                            className="text-indigo-600 ml-2 hover:underline font-medium"
                        >
                            Register
                        </Link>

                    </div>

                </div>

            </div>

        </div>

    );

}