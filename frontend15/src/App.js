import React, { useState } from "react";
import axios from "axios";

function App() {
  const [file, setFile] = useState(null);
  const [msg, setMsg] = useState("");

  const handleChange = (e) => {
    setFile(e.target.files[0]);
  };

  const upload = async () => {
    const formData = new FormData();
    formData.append("file", file);

    try {
      const res = await axios.post("http://localhost:8085/file/upload", formData);
      setMsg(res.data);
    } catch {
      setMsg("Upload Failed");
    }
  };

  return (
    <div style={{ textAlign: "center", marginTop: "100px" }}>
      <h1>File Upload</h1>
      <input type="file" onChange={handleChange} />
      <br /><br />
      <button onClick={upload}>Upload</button>
      <p>{msg}</p>
    </div>
  );
}

export default App;