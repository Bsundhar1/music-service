import React, { useState } from 'react'

export default function ArtistForm({ onCreate }) {
  const [name, setName] = useState('')
  const [genre, setGenre] = useState('')

  const submit = (e) => {
    e.preventDefault()
    if (!name.trim() || !genre.trim()) return alert('Name and genre required')
    onCreate({ name, genre })
    setName('')
    setGenre('')
  }

  return (
    <form onSubmit={submit} style={{ marginBottom: '1rem' }}>
      <input placeholder="Name" value={name} onChange={e => setName(e.target.value)} />
      <input placeholder="Genre" value={genre} onChange={e => setGenre(e.target.value)} style={{ marginLeft: 8 }} />
      <button type="submit" style={{ marginLeft: 8 }}>Add</button>
    </form>
  )
}
