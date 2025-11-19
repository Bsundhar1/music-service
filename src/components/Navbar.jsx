import React from 'react'
import { NavLink } from 'react-router-dom'

export default function Navbar() {
  const active = { fontWeight: 'bold', textDecoration: 'underline' }
  return (
    <nav style={{ padding: '0.5rem', borderBottom: '1px solid #ccc' }}>
      <NavLink to="/admin/artists" style={({ isActive }) => (isActive ? active : undefined)}>Artists</NavLink> |{' '}
      <NavLink to="/admin/albums" style={({ isActive }) => (isActive ? active : undefined)}>Albums</NavLink> |{' '}
      <NavLink to="/admin/songs" style={({ isActive }) => (isActive ? active : undefined)}>Songs</NavLink> |{' '}
      <NavLink to="/admin/playlists" style={({ isActive }) => (isActive ? active : undefined)}>Playlists</NavLink>
    </nav>
  )
}
