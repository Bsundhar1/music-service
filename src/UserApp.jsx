import React from "react";
import { Routes, Route, Navigate } from "react-router-dom";

import UserNavbar from "./components/UserNavbar";
import UserHome from "./pages/user/UserHome";
import UserArtists from "./pages/user/UserArtists";
import UserAlbums from "./pages/user/UserAlbums";
import UserSongs from "./pages/user/UserSongs";
import UserPlaylists from "./pages/user/UserPlaylists";

function UserApp() {
return (
<> <UserNavbar />
<div style={{ padding: "20px" }}> <Routes>
<Route path="/" element={<Navigate to="home" />} />
<Route path="home" element={<UserHome />} />
<Route path="artists" element={<UserArtists />} />
<Route path="albums" element={<UserAlbums />} />
<Route path="songs" element={<UserSongs />} />
<Route path="playlists" element={<UserPlaylists />} /> </Routes> </div>
</>
);
}

export default UserApp;
