// src/App.jsx
import React from "react";
import { BrowserRouter, Routes, Route } from "react-router-dom";

import LandingPage from "./pages/LandingPage";
import UserApp from "./UserApp";
import AdminApp from "./AdminApp";
import { PlayerProvider } from "./context/PlayerContext";

function App() {
  return (
    <PlayerProvider>
      <BrowserRouter>
        <Routes>
          {/* Landing page as default */}
          <Route path="/" element={<LandingPage />} />

          {/* User app (all user routes are inside UserApp) */}
          <Route path="/user/*" element={<UserApp />} />

          {/* Admin app (all admin routes are inside AdminApp) */}
          <Route path="/admin/*" element={<AdminApp />} />
        </Routes>
      </BrowserRouter>
    </PlayerProvider>
  );
}

export default App;
