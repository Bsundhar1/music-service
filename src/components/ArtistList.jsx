import React from 'react'

export default function ArtistList({ artists = [], onDelete = () => {} }) {
  if (!artists.length) return <p>No artists yet</p>
  return (
    <table style={{ width: '100%', borderCollapse: 'collapse' }}>
      <thead><tr><th>#</th><th>Name</th><th>Genre</th><th>Actions</th></tr></thead>
      <tbody>
        {artists.map((a, i) => (
          <tr key={a.id}>
            <td>{i + 1}</td>
            <td>{a.name}</td>
            <td>{a.genre}</td>
            <td>
              <button onClick={() => onDelete(a.id)}>Delete</button>
            </td>
          </tr>
        ))}
      </tbody>
    </table>
  )
}
