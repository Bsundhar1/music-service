import { Link } from "react-router-dom";

const UserNavbar = () => {
return ( <div className="flex gap-6 p-4 bg-black text-white"> <Link to="/user/home">Home</Link> <Link to="/user/artists">Artists</Link> <Link to="/user/albums">Albums</Link> <Link to="/user/songs">Songs</Link> <Link to="/user/playlists">Playlists</Link> </div>
);
};

export default UserNavbar;
