import { useEffect, useState } from "react";
import {
    BookOpen,
    Library,
    User,
    ArrowRight
} from "lucide-react";
import { Link } from "react-router-dom";

import DashboardLayout from "../../layouts/DashboardLayout";
import { useAuth } from "../../context/AuthContext";

import bookService from "../../services/bookService";
import libraryService from "../../services/libraryService";

export default function Dashboard() {

    const { user } = useAuth();

    const [books, setBooks] = useState([]);

    const [libraries, setLibraries] = useState([]);

    useEffect(() => {

        loadData();

    }, []);

    async function loadData() {

        try {

            const booksData =
                await bookService.getAllBooks();

            const libraryData =
                await libraryService.getAllLibraries();

            setBooks(booksData);

            setLibraries(libraryData);

        }

        catch (err) {

            console.error(err);

        }

    }

    return (

        <DashboardLayout>

            <div className="mb-10">

                <h1 className="text-4xl font-bold">

                    Welcome,

                    {" "}

                    {user?.name}

                </h1>

                <p className="text-gray-500 mt-2">

                    {user?.role}

                </p>

            </div>

            <div className="grid lg:grid-cols-3 gap-6">

                <div className="bg-white rounded-xl shadow p-6">

                    <BookOpen
                        className="text-indigo-600 mb-4"
                        size={35}
                    />

                    <h2 className="text-3xl font-bold">

                        {books.length}

                    </h2>

                    <p className="text-gray-500">

                        Books

                    </p>

                </div>

                <div className="bg-white rounded-xl shadow p-6">

                    <Library
                        className="text-green-600 mb-4"
                        size={35}
                    />

                    <h2 className="text-3xl font-bold">

                        {libraries.length}

                    </h2>

                    <p className="text-gray-500">

                        Libraries

                    </p>

                </div>

                <div className="bg-white rounded-xl shadow p-6">

                    <User
                        className="text-orange-500 mb-4"
                        size={35}
                    />

                    <h2 className="text-3xl font-bold">

                        {user?.role}

                    </h2>

                    <p className="text-gray-500">

                        Logged In As

                    </p>

                </div>

            </div>

            <div className="grid lg:grid-cols-2 gap-8 mt-10">

                <div className="bg-white rounded-xl shadow p-6">

                    <div className="flex justify-between mb-6">

                        <h2 className="text-2xl font-bold">

                            Recent Books

                        </h2>

                        <Link

                            to="/books"

                            className="text-indigo-600 flex items-center gap-2"

                        >

                            View All

                            <ArrowRight size={18}/>

                        </Link>

                    </div>

                    <div className="space-y-4">

                        {

                            books.slice(0,5).map(book=>(

                                <div

                                    key={book.id}

                                    className="border rounded-lg p-4"

                                >

                                    <h3 className="font-semibold">

                                        {book.title}

                                    </h3>

                                    <p className="text-gray-500">

                                        {book.author}

                                    </p>

                                </div>

                            ))

                        }

                    </div>

                </div>

                <div className="bg-white rounded-xl shadow p-6">

                    <h2 className="text-2xl font-bold mb-6">

                        Quick Actions

                    </h2>

                    <div className="grid gap-4">

                        <Link

                            to="/books"

                            className="bg-indigo-600 text-white rounded-lg p-4"

                        >

                            Browse Books

                        </Link>

                        <Link

                            to="/libraries"

                            className="bg-green-600 text-white rounded-lg p-4"

                        >

                            Browse Libraries

                        </Link>

                        {

                            user?.role==="ADMIN"

                            &&

                            <Link

                                to="/books/create"

                                className="bg-orange-600 text-white rounded-lg p-4"

                            >

                                Add Book

                            </Link>

                        }

                    </div>

                </div>

            </div>

        </DashboardLayout>

    );

}