import React, { createContext, useState, useContext } from "react";
import AudioPlayer from "../components/AudioPlayer";

const PlayerContext = createContext();

export const usePlayer = () => useContext(PlayerContext);

export const PlayerProvider = ({ children }) => {
  const [currentSong, setCurrentSong] = useState(null);

  const getAudioSrc = () => {
    if (!currentSong) return null;

    // ✅ Use the exact file name saved in backend (e.g., Often.flac or Animals.mp3)
    if (currentSong.filePath) {
      return `http://localhost:8080/api/audio/stream/${currentSong.filePath}`;
    }

    // fallback if filePath missing (assume mp3)
    return `http://localhost:8080/api/audio/stream/${currentSong.title}.mp3`;
  };

  return (
    <PlayerContext.Provider value={{ currentSong, setCurrentSong }}>
      {children}

      {currentSong && (
        <div className="fixed bottom-0 left-0 right-0 bg-gray-800 p-4 border-t border-gray-700">
          <AudioPlayer
            src={getAudioSrc()}
            title={currentSong.title}
          />
        </div>
      )}
    </PlayerContext.Provider>
  );
};
