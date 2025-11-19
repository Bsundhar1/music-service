import { useState, useEffect } from "react";
import axios from "axios";
import { usePlayer } from "../../context/PlayerContext";

const UserSongs = () => {
  const [songs, setSongs] = useState([]);
  const { setCurrentSong } = usePlayer();

  useEffect(() => {
    axios.get("http://localhost:8080/api/songs")
      .then(res => setSongs(res.data))
      .catch(console.error);
  }, []);

  return (
    <div className="p-6">
      <h2 className="text-xl font-bold mb-4">Songs</h2>

      {songs.map(song => (
        <div key={song.id} className="flex justify-between bg-gray-100 p-3 mb-2 rounded">
          <div>
            <h4>{song.title}</h4>
            <small>{song.genre}</small>
          </div>

          <button
            onClick={() => setCurrentSong(song)}
            className="bg-blue-600 text-white px-3 py-1 rounded"
          >
            Play
          </button>
        </div>
      ))}
    </div>
  );
};

export default UserSongs;
