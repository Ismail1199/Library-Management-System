import { useEffect, useState } from "react";

import DashboardLayout from "../../layouts/DashboardLayout";
import BookCard from "../../components/books/BookCard";

import bookService from "../../services/bookService";

export default function Books() {

    const [books, setBooks] = useState([]);

    const [filteredBooks, setFilteredBooks] = useState([]);

    const [search, setSearch] = useState("");

    const [loading, setLoading] = useState(true);

    useEffect(() => {

        loadBooks();

    }, []);

    const loadBooks = async () => {

        try {

            const data = await bookService.getAllBooks();

            setBooks(data);

            setFilteredBooks(data);

        }

        catch (err) {

            console.error(err);

        }

        finally {

            setLoading(false);

        }

    };

    useEffect(() => {

        const keyword = search.toLowerCase();

        setFilteredBooks(

            books.filter(book =>

                book.title.toLowerCase().includes(keyword) ||

                book.author.toLowerCase().includes(keyword) ||

                book.genre.toLowerCase().includes(keyword)

            )

        );

    }, [search, books]);

    return (

        <DashboardLayout>

            <div className="flex justify-between items-center mb-8">

                <div>

                    <h1 className="text-4xl font-bold">

                        Books

                    </h1>

                    <p className="text-gray-500">

                        Browse the complete collection

                    </p>

                </div>

                <input

                    type="text"

                    placeholder="Search books..."

                    value={search}

                    onChange={(e) => setSearch(e.target.value)}

                    className="border rounded-lg px-4 py-2 w-72"

                />

            </div>

            {

                loading ?

                (

                    <p>

                        Loading books...

                    </p>

                )

                :

                (

                    <div className="grid lg:grid-cols-3 md:grid-cols-2 gap-6">

                        {

                            filteredBooks.map(book => (

                                <BookCard

                                    key={book.id}

                                    book={book}

                                />

                            ))

                        }

                    </div>

                )

            }

        </DashboardLayout>

    );

}