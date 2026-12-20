import { useEffect, useState } from 'react'
import constants from './utils/Constants.jsx'
import { createTodo, getTodos, updateTodoStatus } from './utils/api.js'

function errorMessage(err) {
  return err.response?.data?.error ?? err.message
}

function App() {
  const [todos, setTodos] = useState([])
  const [description, setDescription] = useState('')
  const [error, setError] = useState('')
  const [loading, setLoading] = useState(true)

  async function load() {
    try {
      const items = await getTodos()
      items.sort((a, b) => new Date(a.createdAt) - new Date(b.createdAt))
      setTodos(items)
      setError('')
    } catch (err) {
      setError(errorMessage(err))
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    load()
  }, [])

  async function handleAdd(e) {
    e.preventDefault()
    const text = description.trim()
    if (!text) return
    try {
      await createTodo(text)
      setDescription('')
      await load()
    } catch (err) {
      setError(errorMessage(err))
    }
  }

  async function handleToggle(todo) {
    const next =
      todo.status === constants.STATUS_COMPLETE
        ? constants.STATUS_NEW
        : constants.STATUS_COMPLETE
    try {
      await updateTodoStatus(todo.id, next)
      await load()
    } catch (err) {
      setError(errorMessage(err))
    }
  }

  return (
    <div>
      <h1>Todo List</h1>

      <form onSubmit={handleAdd}>
        <input
          value={description}
          onChange={(e) => setDescription(e.target.value)}
          placeholder="New todo"
        />
        <button type="submit">Add</button>
      </form>

      {error && <p>Error: {error}</p>}
      {loading && <p>Loading...</p>}

      <ul>
        {todos.map((todo) => (
          <li key={todo.id}>
            <input
              type="checkbox"
              checked={todo.status === constants.STATUS_COMPLETE}
              onChange={() => handleToggle(todo)}
            />
            {todo.description} ({todo.status})
          </li>
        ))}
      </ul>
    </div>
  )
}

export default App
