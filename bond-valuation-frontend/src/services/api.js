
import axios from "axios";

const api = axios.create({
    baseURL: "http://localhost:8088/api",
    headers: {
        "Content-Type": "application/json",
    },
});

export const calculateValuation = async (data) => {
    const response = await api.post("/valuations/calculate", data);
    return response.data;
};

export const getValuationHistory = async () => {
    const response = await api.get("/valuations/history");
    return response.data;
};

export const getBondHistory = async (bondId) => {
    const response = await api.get(`/valuations/history/bond/${bondId}`);
    return response.data;
};

export default api;
