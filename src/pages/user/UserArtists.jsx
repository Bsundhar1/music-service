import { useState, useEffect } from "react";
import axios from "axios";

const UserArtists = () => {
  const [artists, setArtists] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/api/artists")
      .then(res => setArtists(res.data))
      .catch(console.error);
  }, []);

  return (
    <div className="p-6">
      <h2 className="text-xl font-bold mb-4">Artists</h2>

      <div className="grid grid-cols-3 gap-4">
        {artists.map(artist => (
          <div key={artist.id} className="bg-gray-200 p-4 rounded">
            <h3 className="font-semibold">{artist.name}</h3>
            <p>{artist.genre}</p>
          </div>
        ))}
      </div>
    </div>
  );
};

export default UserArtists;
