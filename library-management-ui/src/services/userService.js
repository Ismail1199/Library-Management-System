import api from "../api/axios";

const getCurrentUser = async () => {

    const response = await api.get("/users/me");

    return response.data;

};

export default {

    getCurrentUser

};