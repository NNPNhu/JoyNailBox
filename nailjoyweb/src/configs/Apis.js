import axios from "axios"
import cookie from 'react-cookies'

const BASE_URL = 'http://localhost:8080/SaleWebApp/api/'


export const endpoints = {
    'categories': '/categories',
    'products': '/products',
    'productDetails': (id) => `/products/${id}`,
    'productComments': (id) => `/products/${id}/comments`,
    'addComment': (id) => `/comments/${id}`,
    'register': '/users',
    'login': '/login',
    'profile': '/secure/profile',
    'pay': '/secure/cart',
    'ordersPending': "/orders/pending",
    'ordersCompleted': "/orders/completed",
    'ordersRejected': "/orders/rejected",
    'orderDetails': (id) => `/orders/${id}`
}

export const authApis = () => {
    console.info(cookie.load('token'));
    return axios.create({
        baseURL: BASE_URL,
        headers: {
            'Authorization': `Bearer ${cookie.load('token')}`,
            'Content-Type': 'application/json'
        }
    })
}

export default axios.create({
    baseURL: BASE_URL,
    headers: {
        'Content-Type': 'application/json'
    }
});