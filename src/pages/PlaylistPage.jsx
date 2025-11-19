import React, { useEffect, useState } from "react";
import axios from "axios";


const PlaylistsPage = () => {
  const [playlists, setPlaylists] = useState([]);
  const [songs, setSongs] = useState([]);
  const [formData, setFormData] = useState({
    name: "",
    description: "",
    selectedSongs: [],
  });

  useEffect(() => {
    fetchPlaylists();
    fetchSongs();
  }, []);

  const fetchPlaylists = async () => {
    try {
      const res = await axios.get("http://localhost:8080/api/playlists");
      setPlaylists(res.data);
    } catch (err) {
      console.error("Failed to fetch playlists", err);
    }
  };

  const fetchSongs = async () => {
    try {
      const res = await axios.get("http://localhost:8080/api/songs");
      setSongs(res.data);
    } catch (err) {
      console.error("Failed to fetch songs", err);
    }
  };

  const handleSongSelection = (songId) => {
    setFormData((prev) => {
      const selected = prev.selectedSongs.includes(songId)
        ? prev.selectedSongs.filter((id) => id !== songId)
        : [...prev.selectedSongs, songId];
      return { ...prev, selectedSongs: selected };
    });
  };

const handleSubmit = async (e) => {
  e.preventDefault();

  if (!formData.name) {
    alert("Playlist name is required");
    return;
  }

  const body = {
    name: formData.name,
    description: formData.description,
    songIds: formData.selectedSongs,
  };

  try {
    await axios.post("http://localhost:8080/api/playlists", body);
    setFormData({ name: "", description: "", selectedSongs: [] });
    fetchPlaylists();
  } catch (err) {
    console.error("Failed to create playlist", err);
    alert("Failed to create playlist. Check console for details.");
  }
};


  return (
    <div className="container">
      <h2>Playlists</h2>

      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Playlist name"
          value={formData.name}
          onChange={(e) => setFormData({ ...formData, name: e.target.value })}
          required
        />
        <input
          type="text"
          placeholder="Description"
          value={formData.description}
          onChange={(e) =>
            setFormData({ ...formData, description: e.target.value })
          }
        />

        <h4>Select Songs:</h4>
        {songs.map((song) => (
          <label key={song.id} style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={formData.selectedSongs.includes(song.id)}
              onChange={() => handleSongSelection(song.id)}
            />
            {song.title} ({song.album ? song.album.title : "Unknown Album"})
          </label>
        ))}

        <button type="submit">Create Playlist</button>
      </form>

      <h3>Existing Playlists:</h3>
      <ul>
        {playlists.map((pl) => (
          <li key={pl.id}>
            <strong>{pl.name}</strong> — {pl.description} (
            {pl.songs ? pl.songs.length : 0} songs)
          </li>
        ))}
      </ul>
    </div>
  );
};

export default PlaylistsPage;
