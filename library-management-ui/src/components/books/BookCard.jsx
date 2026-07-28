import { BookOpen, Eye } from "lucide-react";
import { Link } from "react-router-dom";

export default function BookCard({ book }) {

    return (

        <div className="bg-white rounded-xl shadow hover:shadow-lg transition duration-300 p-6 border">

            <div className="flex items-center gap-3 mb-4">

                <BookOpen className="text-indigo-600" size={32} />

                <div>

                    <h2 className="text-xl font-bold">

                        {book.title}

                    </h2>

                    <p className="text-gray-500">

                        {book.author}

                    </p>

                </div>

            </div>

            <div className="space-y-2 text-sm">

                <p>

                    <span className="font-semibold">

                        Genre:

                    </span>

                    {" "}

                    {book.genre}

                </p>

                <p>

                    <span className="font-semibold">

                        Published:

                    </span>

                    {" "}

                    {book.publicationYear}

                </p>

            </div>

            <Link

                to={`/books/${book.id}`}

                className="mt-6 inline-flex items-center gap-2 bg-indigo-600 text-white px-4 py-2 rounded-lg hover:bg-indigo-700"

            >

                <Eye size={18} />

                View Details

            </Link>

        </div>

    );

}