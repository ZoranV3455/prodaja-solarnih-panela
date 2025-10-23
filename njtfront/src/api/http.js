import axios from "axios"; //biblioteka za http zahteve

const http = axios.create({     //instanca http
  baseURL: "http://localhost:8080/api",
  headers: { "Content-Type": "application/json" },
});

//ubaci JWT na sve zahteve, ako postoji
http.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});

export default http;