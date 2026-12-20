import axios from 'axios'
import constants from './Constants.jsx'

const client = axios.create({ baseURL: constants.BASE_URL })

export async function getTodos() {
    const res = await client.get('')
    return res.data
}

export async function createTodo(description) {
    const res = await client.post('/new', { description })
    return res.data
}

export async function updateTodoStatus(id, status) {
    const res = await client.patch(`/${id}`, { status })
    return res.data
}
