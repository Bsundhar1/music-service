import React from "react";
import { Routes, Route, Navigate } from "react-router-dom";
import Navbar from "./components/Navbar";
import ArtistsPage from "./pages/ArtistPage";
import AlbumsPage from "./pages/AlbumPage";
import SongsPage from "./pages/SongPage";
import PlaylistsPage from "./pages/PlaylistPage";

function AdminApp() {
  return (
    <>
      <Navbar />
      <div style={{ padding: "20px" }}>
        <Routes>
          <Route path="/" element={<Navigate to="artists" />} />
          <Route path="artists" element={<ArtistsPage />} />
          <Route path="albums" element={<AlbumsPage />} />
          <Route path="songs" element={<SongsPage />} />
          <Route path="playlists" element={<PlaylistsPage />} />
        </Routes>
      </div>
    </>
  );
}

export default AdminApp;
