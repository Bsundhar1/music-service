// src/api/api.js
import axios from 'axios';

const api = axios.create({
  baseURL: '/api', // Vite proxy forwards this to backend
  headers: {
    'Content-Type': 'application/json'
  }
});

export default api;
