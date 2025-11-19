import React from "react";
import { useNavigate } from "react-router-dom";

function LandingPage() {
  const navigate = useNavigate();

  return (
    <div style={{ textAlign: "center", marginTop: "100px" }}>
      <h1>Welcome to Music App</h1>
      <button 
        onClick={() => navigate("/admin")}
        style={{ padding: "10px 20px", margin: "20px" }}
      >
        Go to Admin Panel
      </button>

      <button
        onClick={() => navigate("/user")}
        style={{ padding: "10px 20px", margin: "20px" }}
      >
        Go to User Panel
      </button>
    </div>
  );
}

export default LandingPage;
