import { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import {
    ArrowLeft,
    BookOpen,
    Library,
    MapPin,
    Package,
    CheckCircle,
    XCircle,
} from "lucide-react";

import DashboardLayout from "../../layouts/DashboardLayout";
import bookService from "../../services/bookService";

export default function BookDetails() {

    const { id } = useParams();

    const [book, setBook] = useState(null);

    const [loading, setLoading] = useState(true);

    useEffect(() => {

        loadBook();

    }, []);

    const loadBook = async () => {

        try {

            const data = await bookService.getBookById(id);

            setBook(data);

        }

        catch (error) {

            console.error(error);

        }

        finally {

            setLoading(false);

        }

    };

    if (loading) {

        return (

            <DashboardLayout>

                <div className="text-center py-20 text-lg">

                    Loading Book...

                </div>

            </DashboardLayout>

        );

    }

    if (!book) {

        return (

            <DashboardLayout>

                <div className="text-center py-20 text-red-600 text-lg">

                    Book not found.

                </div>

            </DashboardLayout>

        );

    }

    return (

        <DashboardLayout>

            <Link
                to="/books"
                className="inline-flex items-center gap-2 text-indigo-600 hover:text-indigo-800 mb-6"
            >
                <ArrowLeft size={18} />
                Back to Books
            </Link>

            <div className="bg-white rounded-2xl shadow-lg p-8">

                <div className="flex items-center gap-4 mb-8">

                    <BookOpen
                        size={55}
                        className="text-indigo-600"
                    />

                    <div>

                        <h1 className="text-4xl font-bold">

                            {book.title}

                        </h1>

                        <p className="text-gray-500 mt-1">

                            {book.author}

                        </p>

                    </div>

                </div>

                <div className="grid md:grid-cols-2 gap-8">

                    <div className="space-y-4">

                        <p>

                            <span className="font-semibold">

                                Author:

                            </span>

                            {" "}

                            {book.author}

                        </p>

                        <p>

                            <span className="font-semibold">

                                Genre:

                            </span>

                            {" "}

                            {book.genre}

                        </p>

                        <p>

                            <span className="font-semibold">

                                ISBN:

                            </span>

                            {" "}

                            {book.isbn}

                        </p>

                        <p>

                            <span className="font-semibold">

                                Publication Year:

                            </span>

                            {" "}

                            {book.publicationYear}

                        </p>

                    </div>

                </div>

                <div className="mt-10">

                    <h2 className="text-2xl font-bold mb-3">

                        Description

                    </h2>

                    <p className="text-gray-700 leading-7">

                        {book.description}

                    </p>

                </div>

                <hr className="my-10" />

                <div>

                    <h2 className="text-3xl font-bold mb-6">

                        Available In

                    </h2>

                    <div className="space-y-6">

                        {

                            book.libraries.map((library) => (

                                <div

                                    key={library.libraryId}

                                    className="border rounded-xl shadow-sm hover:shadow-md transition p-6"

                                >

                                    <div className="flex items-center gap-3 mb-4">

                                        <Library
                                            size={28}
                                            className="text-indigo-600"
                                        />

                                        <div>

                                            <h3 className="text-xl font-semibold">

                                                {library.libraryName}

                                            </h3>

                                            <div className="flex items-center gap-2 text-gray-500">

                                                <MapPin size={16} />

                                                {library.address}

                                            </div>

                                        </div>

                                    </div>

                                    <div className="grid md:grid-cols-3 gap-6">

                                        <div>

                                            <p className="font-semibold">

                                                Rack Number

                                            </p>

                                            <p>

                                                {library.rackNumber}

                                            </p>

                                        </div>

                                        <div>

                                            <p className="font-semibold">

                                                Available Copies

                                            </p>

                                            <div className="flex items-center gap-2">

                                                <Package size={18} />

                                                {library.availableCopies}

                                            </div>

                                        </div>

                                        <div>

                                            <p className="font-semibold">

                                                Status

                                            </p>

                                            {

                                                library.available ?

                                                (

                                                    <div className="flex items-center gap-2 text-green-600">

                                                        <CheckCircle size={18} />

                                                        Available

                                                    </div>

                                                )

                                                :

                                                (

                                                    <div className="flex items-center gap-2 text-red-600">

                                                        <XCircle size={18} />

                                                        Not Available

                                                    </div>

                                                )

                                            }

                                        </div>

                                    </div>

                                </div>

                            ))

                        }

                    </div>

                </div>

            </div>

        </DashboardLayout>

    );

}