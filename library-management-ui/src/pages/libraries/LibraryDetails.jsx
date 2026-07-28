import { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import { ArrowLeft } from "lucide-react";

import DashboardLayout from "../../layouts/DashboardLayout";
import libraryService from "../../services/libraryService";

export default function LibraryDetails() {

    const { id } = useParams();

    const [library, setLibrary] = useState(null);

    useEffect(() => {

        loadLibrary();

    }, []);

    const loadLibrary = async () => {

        const data = await libraryService.getLibraryById(id);

        setLibrary(data);

    };

    if(!library){

        return (

            <DashboardLayout>

                Loading...

            </DashboardLayout>

        );

    }

    return (

        <DashboardLayout>

            <Link

                to="/libraries"

                className="inline-flex items-center gap-2 text-indigo-600 mb-6"

            >

                <ArrowLeft size={18}/>

                Back

            </Link>

            <div className="bg-white rounded-xl shadow p-8">

                <h1 className="text-4xl font-bold">

                    {library.name}

                </h1>

                <p className="mt-2">

                    {library.address}

                </p>

                <p className="mb-8">

                    {library.phone}

                </p>

                <h2 className="text-2xl font-bold mb-5">

                    Books Available

                </h2>

                <div className="space-y-4">

                    {

                        library.books.map(book=>(

                            <div

                                key={book.bookId}

                                className="border rounded-lg p-5"

                            >

                                <h3 className="text-xl font-semibold">

                                    {book.title}

                                </h3>

                                <p>

                                    {book.author}

                                </p>

                                <div className="grid md:grid-cols-4 gap-4 mt-4">

                                    <div>

                                        <strong>Rack</strong>

                                        <p>{book.rackNumber}</p>

                                    </div>

                                    <div>

                                        <strong>Copies</strong>

                                        <p>{book.availableCopies}</p>

                                    </div>

                                    <div>

                                        <strong>Genre</strong>

                                        <p>{book.genre}</p>

                                    </div>

                                    <div>

                                        <strong>Status</strong>

                                        <p>

                                            {

                                                book.available

                                                ?

                                                "Available"

                                                :

                                                "Unavailable"

                                            }

                                        </p>

                                    </div>

                                </div>

                            </div>

                        ))

                    }

                </div>

            </div>

        </DashboardLayout>

    );

}