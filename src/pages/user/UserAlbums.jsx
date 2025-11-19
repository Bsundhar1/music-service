import { useState, useEffect } from "react";
import axios from "axios";

const UserAlbums = () => {
  const [albums, setAlbums] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/api/albums")
      .then(res => setAlbums(res.data))
      .catch(console.error);
  }, []);

  return (
    <div className="p-6">
      <h2 className="text-xl font-bold mb-4">Albums</h2>

      <div className="grid grid-cols-3 gap-4">
        {albums.map(album => (
          <div key={album.id} className="bg-gray-200 p-4 rounded">
            <h3 className="font-semibold">{album.title}</h3>
            <p>{album.artist?.name}</p>
          </div>
        ))}
      </div>
    </div>
  );
};

export default UserAlbums;
