import api from "../api/axios";

const addBook = async (
    libraryId,
    bookId,
    inventory
) => {

    const response = await api.post(

        `/libraries/${libraryId}/books/${bookId}`,

        inventory

    );

    return response.data;

};

export default {

    addBook

};