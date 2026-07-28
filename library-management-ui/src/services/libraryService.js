import api from "../api/axios";

const getAllLibraries = async () => {

    const response = await api.get("/libraries");

    return response.data;

};

const getLibraryById = async (id) => {

    const response = await api.get(`/libraries/${id}`);

    return response.data;

};

const createLibrary = async (library) => {

    const response = await api.post("/libraries", library);

    return response.data;

};

export default {

    getAllLibraries,
    getLibraryById,
    createLibrary

};