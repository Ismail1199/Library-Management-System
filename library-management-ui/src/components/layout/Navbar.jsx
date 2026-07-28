import { Search } from "lucide-react";
import { useAuth } from "../../context/AuthContext";

export default function Navbar() {

    const { user } = useAuth();

    return (

        <header className="fixed top-0 left-72 right-0 h-20 bg-white border-b shadow-sm flex items-center justify-between px-8 z-40">

            <div className="relative">

                <Search
                    size={18}
                    className="absolute left-3 top-3 text-gray-400"
                />

                <input

                    type="text"

                    placeholder="Search..."

                    className="w-80 border rounded-lg py-2 pl-10 pr-4 focus:ring-2 focus:ring-indigo-500 outline-none"

                />

            </div>

            <div className="text-right">

                <h2 className="font-semibold text-lg">

                    {user?.name}

                </h2>

                <p className="text-indigo-600 font-medium">

                    {user?.role}

                </p>

            </div>

        </header>

    );

}