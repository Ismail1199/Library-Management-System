import api from "../api/axios";

const getAllBooks = async () => {

    const response = await api.get("/books");

    return response.data;

};

const getBookById = async (id) => {

    const response = await api.get(`/books/${id}`);

    return response.data;

};

const searchByTitle = async (title) => {

    const response = await api.get(
        `/books/search/title?title=${title}`
    );

    return response.data;

};

const searchByAuthor = async (author) => {

    const response = await api.get(
        `/books/search/author?author=${author}`
    );

    return response.data;

};

const searchByGenre = async (genre) => {

    const response = await api.get(
        `/books/search/genre?genre=${genre}`
    );

    return response.data;

};

const createBook = async (book) => {

    const response = await api.post("/books", book);

    return response.data;

};

export default {

    getAllBooks,

    getBookById,

    searchByTitle,

    searchByAuthor,

    searchByGenre,

    createBook

};