// src/pages/AlbumsPage.jsx
import React, { useEffect, useState } from "react";
import axios from "axios";

const AlbumsPage = () => {
  const [albums, setAlbums] = useState([]);
  const [artists, setArtists] = useState([]);
  const [formData, setFormData] = useState({
    title: "",
    releaseYear: "",
    artistId: "",
  });

  useEffect(() => {
    fetchAlbums();
    fetchArtists();
  }, []);

  const fetchAlbums = async () => {
    try {
      const res = await axios.get("http://localhost:8080/api/albums");
      setAlbums(res.data);
    } catch (err) {
      console.error("Failed to fetch albums", err);
    }
  };

  const fetchArtists = async () => {
    try {
      const res = await axios.get("http://localhost:8080/api/artists");
      setArtists(res.data);
    } catch (err) {
      console.error("Failed to fetch artists", err);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    const artistId = parseInt(formData.artistId, 10);
    if (!artistId) {
      alert("Please select a valid artist");
      return;
    }

    // ✅ Send artistId as root property, matching backend
    const body = {
      title: formData.title,
      releaseYear: parseInt(formData.releaseYear, 10),
      artistId: artistId,
    };

    try {
      await axios.post("http://localhost:8080/api/albums", body, {
        headers: { "Content-Type": "application/json" },
      });
      setFormData({ title: "", releaseYear: "", artistId: "" });
      fetchAlbums();
    } catch (error) {
      console.error("Error creating album:", error);
      alert("Failed to add album. Check console for details.");
    }
  };

  return (
    <div className="container">
      <h2>Albums</h2>

      <form onSubmit={handleSubmit}>
        <input
          type="text"
          placeholder="Album title"
          value={formData.title}
          onChange={(e) => setFormData({ ...formData, title: e.target.value })}
          required
        />
        <input
          type="number"
          placeholder="Release year"
          value={formData.releaseYear}
          onChange={(e) =>
            setFormData({ ...formData, releaseYear: e.target.value })
          }
          required
        />
        <select
          value={formData.artistId}
          onChange={(e) =>
            setFormData({ ...formData, artistId: e.target.value })
          }
          required
        >
          <option value="">Select Artist</option>
          {artists.map((a) => (
            <option key={a.id} value={a.id}>
              {a.name}
            </option>
          ))}
        </select>
        <button type="submit">Add Album</button>
      </form>

      <ul>
        {albums.map((album) => (
          <li key={album.id}>
            {album.title} ({album.releaseYear}) —{" "}
            {album.artist ? album.artist.name : "Unknown Artist"}
          </li>
        ))}
      </ul>
    </div>
  );
};

export default AlbumsPage;
