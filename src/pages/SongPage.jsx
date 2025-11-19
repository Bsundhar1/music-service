import React, { useEffect, useState } from "react";
import axios from "axios";
import { usePlayer } from "../context/PlayerContext";

const SongsPage = () => {
  const [songs, setSongs] = useState([]);
  const [albums, setAlbums] = useState([]);
  const [formData, setFormData] = useState({
    title: "",
    duration: "",
    genre: "",
    albumId: "",
  });

  const { setCurrentSong } = usePlayer(); // ✅ use global player

  useEffect(() => {
    fetchSongs();
    fetchAlbums();
  }, []);

  const fetchSongs = async () => {
    try {
      const res = await axios.get("http://localhost:8080/api/songs");
      setSongs(res.data);
    } catch (err) {
      console.error("Failed to fetch songs", err);
    }
  };

  const fetchAlbums = async () => {
    try {
      const res = await axios.get("http://localhost:8080/api/albums");
      setAlbums(res.data);
    } catch (err) {
      console.error("Failed to fetch albums", err);
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    const albumId = parseInt(formData.albumId, 10);
    if (!albumId) {
      alert("Please select a valid album");
      return;
    }

    const body = {
      title: formData.title,
      duration: parseInt(formData.duration, 10),
      genre: formData.genre,
      albumId: albumId,
    };

    try {
      await axios.post("http://localhost:8080/api/songs", body, {
        headers: { "Content-Type": "application/json" },
      });
      setFormData({ title: "", duration: "", genre: "", albumId: "" });
      fetchSongs();
    } catch (error) {
      console.error("Error creating song:", error);
      alert("Failed to add song.");
    }
  };

  return (
    <div className="min-h-screen bg-gray-900 text-white p-8">
      <h2 className="text-3xl font-bold mb-6">🎵 Songs</h2>

      {/* Add Song Form */}
      <form
        onSubmit={handleSubmit}
        className="flex flex-col md:flex-row gap-4 mb-10"
      >
        <input
          type="text"
          placeholder="Song title"
          className="p-2 rounded bg-gray-800 text-white"
          value={formData.title}
          onChange={(e) => setFormData({ ...formData, title: e.target.value })}
          required
        />
        <input
          type="number"
          placeholder="Duration (seconds)"
          className="p-2 rounded bg-gray-800 text-white"
          value={formData.duration}
          onChange={(e) =>
            setFormData({ ...formData, duration: e.target.value })
          }
          required
        />
        <input
          type="text"
          placeholder="Genre"
          className="p-2 rounded bg-gray-800 text-white"
          value={formData.genre}
          onChange={(e) => setFormData({ ...formData, genre: e.target.value })}
          required
        />
        <select
          className="p-2 rounded bg-gray-800 text-white"
          value={formData.albumId}
          onChange={(e) => setFormData({ ...formData, albumId: e.target.value })}
          required
        >
          <option value="">Select Album</option>
          {albums.map((a) => (
            <option key={a.id} value={a.id}>
              {a.title}
            </option>
          ))}
        </select>
        <button
          type="submit"
          className="bg-blue-500 hover:bg-blue-600 text-white px-4 py-2 rounded"
        >
          ➕ Add Song
        </button>
      </form>

      {/* Song list */}
      <ul className="space-y-4">
        {songs.map((song) => (
          <li
            key={song.id}
            className="bg-gray-800 p-4 rounded-lg flex justify-between items-center"
          >
            <div>
              <p className="font-semibold">{song.title}</p>
              <p className="text-sm text-gray-400">
                {song.genre} • {song.duration}s •{" "}
                {song.album ? song.album.title : "Unknown Album"}
              </p>
            </div>
            <button
              onClick={() => setCurrentSong(song)}
              className="bg-green-500 hover:bg-green-600 text-white px-4 py-2 rounded-lg"
            >
              ▶ Play
            </button>
          </li>
        ))}
      </ul>
    </div>
  );
};

export default SongsPage;
