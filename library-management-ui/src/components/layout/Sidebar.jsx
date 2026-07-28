import {
    LayoutDashboard,
    BookOpen,
    Library,
    Boxes,
    PlusSquare,
    UserPlus,
    LogOut
} from "lucide-react";

import { NavLink } from "react-router-dom";
import { useAuth } from "../../context/AuthContext";

export default function Sidebar() {

    const { user, logout } = useAuth();

    const menuClass = ({ isActive }) =>

        `flex items-center gap-3 px-4 py-3 rounded-lg transition-all duration-200 ${
            isActive
                ? "bg-indigo-600 text-white shadow"
                : "text-gray-700 hover:bg-gray-100"
        }`;

    return (

        <aside className="fixed left-0 top-0 w-72 h-screen bg-white border-r shadow-lg flex flex-col">

            <div className="h-20 flex items-center px-6 border-b">

                <h1 className="text-3xl font-bold text-indigo-600">

                    📚 LibraryMS

                </h1>

            </div>

            <nav className="flex-1 overflow-y-auto p-5">

                <div className="space-y-2">

                    <NavLink
                        to="/dashboard"
                        className={menuClass}
                    >
                        <LayoutDashboard size={20} />
                        Dashboard
                    </NavLink>

                    <NavLink
                        to="/books"
                        className={menuClass}
                    >
                        <BookOpen size={20} />
                        Books
                    </NavLink>

                    <NavLink
                        to="/libraries"
                        className={menuClass}
                    >
                        <Library size={20} />
                        Libraries
                    </NavLink>

                    <NavLink
                        to="/inventory"
                        className={menuClass}
                    >
                        <Boxes size={20} />
                        Inventory
                    </NavLink>

                </div>

                {

                    user?.role === "ADMIN" && (

                        <>

                            <div className="border-t my-6"></div>

                            <p className="text-xs uppercase text-gray-400 font-semibold mb-3">

                                Administration

                            </p>

                            <div className="space-y-2">

                                <NavLink
                                    to="/books/create"
                                    className={menuClass}
                                >
                                    <PlusSquare size={20} />
                                    Add Book
                                </NavLink>

                                <NavLink
                                    to="/libraries/create"
                                    className={menuClass}
                                >
                                    <PlusSquare size={20} />
                                    Add Library
                                </NavLink>

                                <NavLink
                                    to="/users/create-librarian"
                                    className={menuClass}
                                >
                                    <UserPlus size={20} />
                                    Create Librarian
                                </NavLink>

                            </div>

                        </>

                    )

                }

            </nav>

            <div className="border-t p-5">

                <button

                    onClick={logout}

                    className="flex items-center gap-3 text-red-600 hover:text-red-700 font-medium"

                >

                    <LogOut size={20} />

                    Logout

                </button>

            </div>

        </aside>

    );

}