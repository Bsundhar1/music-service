import React, { useRef, useState } from "react";

const AudioPlayer = ({ src, title }) => {
  const audioRef = useRef(null);
  const [isPlaying, setIsPlaying] = useState(false);
  const [progress, setProgress] = useState(0);

  const togglePlay = () => {
    const audio = audioRef.current;
    if (isPlaying) {
      audio.pause();
    } else {
      audio.play();
    }
    setIsPlaying(!isPlaying);
  };

  const handleTimeUpdate = () => {
    const audio = audioRef.current;
    if (audio.duration) {
      setProgress((audio.currentTime / audio.duration) * 100);
    }
  };

  const handleSeek = (e) => {
    const audio = audioRef.current;
    const newTime = (e.target.value / 100) * audio.duration;
    audio.currentTime = newTime;
    setProgress(e.target.value);
  };

  return (
    <div
      style={{
        position: "fixed",
        bottom: 0,
        left: 0,
        width: "100%",
        backgroundColor: "#1f1f1f",
        color: "white",
        display: "flex",
        flexDirection: "column",
        alignItems: "center",
        padding: "10px 0",
        boxShadow: "0 -2px 10px rgba(0,0,0,0.4)",
        zIndex: 1000,
      }}
    >
      <audio
        ref={audioRef}
        src={src}
        onTimeUpdate={handleTimeUpdate}
        onEnded={() => setIsPlaying(false)}
      />
      <h4 style={{ margin: 4 }}>{title}</h4>
      <input
        type="range"
        min="0"
        max="100"
        value={progress}
        onChange={handleSeek}
        style={{ width: "80%", margin: "5px 0" }}
      />
      <button
        onClick={togglePlay}
        style={{
          background: "#09ffe6ff",
          border: "none",
          borderRadius: "20px",
          padding: "5px 15px",
          color: "white",
          cursor: "pointer",
          fontWeight: "bold",
        }}
      >
        {isPlaying ? "Pause" : "Play"}
      </button>
    </div>
  );
};

export default AudioPlayer;
