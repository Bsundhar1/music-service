import { useState, useEffect } from "react";
import axios from "axios";

const UserPlaylists = () => {
  const [playlists, setPlaylists] = useState([]);
  const [newPlaylist, setNewPlaylist] = useState("");

  const load = () => {
    axios.get("http://localhost:8080/api/playlists?userId=1")
      .then(res => setPlaylists(res.data))
      .catch(console.error);
  };

  const create = () => {
    axios.post("http://localhost:8080/api/playlists", {
      name: newPlaylist,
      userId: 1
    }).then(() => {
      setNewPlaylist("");
      load();
    });
  };

  useEffect(() => {
    load();
  }, []);

  return (
    <div className="p-6">
      <h2 className="text-xl font-bold mb-4">Your Playlists</h2>

      <input
        value={newPlaylist}
        onChange={(e) => setNewPlaylist(e.target.value)}
        placeholder="Playlist name"
        className="p-2 border"
      />
      <button
        onClick={create}
        className="ml-2 bg-green-600 text-white px-3 py-1 rounded"
      >
        Create
      </button>

      <div className="mt-4">
        {playlists.map(pl => (
          <div key={pl.id} className="p-3 bg-gray-100 mb-2 rounded">
            {pl.name}
          </div>
        ))}
      </div>
    </div>
  );
};

export default UserPlaylists;
