// src/pages/ArtistsPage.jsx
import React, { useEffect, useState } from "react";
import axios from "axios";

const API_URL = "http://localhost:8080/api/artists";

const ArtistsPage = () => {
  const [artists, setArtists] = useState([]);
  const [newArtist, setNewArtist] = useState({ name: "", genre: "" });

  useEffect(() => {
    fetchArtists();
  }, []);

const fetchArtists = async () => {
  try {
    const res = await axios.get("http://localhost:8080/api/artists");
    console.log("Fetched artists:", res.data); // 👈 show backend response
    setArtists(res.data);
  } catch (err) {
    console.error("Failed to fetch artists", err);
  }
};


  const createArtist = async (e) => {
    e.preventDefault();
    await axios.post(API_URL, newArtist);
    setNewArtist({ name: "", genre: "" });
    fetchArtists();
  };

  return (
    <div>
      <h2>🎤 Artists</h2>

      <form onSubmit={createArtist}>
        <input
          type="text"
          placeholder="Name"
          value={newArtist.name}
          onChange={(e) => setNewArtist({ ...newArtist, name: e.target.value })}
        />
        <input
          type="text"
          placeholder="Genre"
          value={newArtist.genre}
          onChange={(e) => setNewArtist({ ...newArtist, genre: e.target.value })}
        />
        <button type="submit">Add Artist</button>
      </form>

      <ul>
        {artists.map((artist) => (
          <li key={artist.id}>
            {artist.name} ({artist.genre})
          </li>
        ))}
      </ul>
    </div>
  );
};

export default ArtistsPage;
