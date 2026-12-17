import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import UploadBox from "../components/UploadBox";
import { uploadDocument, createAnalysis } from "../api";
import "./Upload.css";

function Upload() {
  const [file, setFile] = useState(null);
  const [type, setType] = useState("RENT");
  const navigate = useNavigate();

  useEffect(() => {
    const user = localStorage.getItem("user");
    if (!user) {
      alert("Pehle login karo!");
      navigate("/login");
    }
  }, [navigate]);

  const handleUpload = async () => {
    if (!file) {
      alert("Pehle PDF select karo!");
      return;
    }

    try {
      const user = JSON.parse(localStorage.getItem("user"));
      const doc = await uploadDocument(file, type, user.id);
      console.log("Document saved:", doc);

      // Document save hone ke turant baad uska analysis save karo
      await createAnalysis(doc.id, type);

      navigate(`/result/${doc.id}`);
    } catch (error) {
      console.error("Upload/Analyse error:", error);
      alert("Backend error aaya! Console (F12) aur Spring Boot logs check karo.");
    }
  };

  return (
    <div>
      <Navbar />
      <UploadBox
        file={file}
        setFile={setFile}
        type={type}
        setType={setType}
        onUpload={handleUpload}
      />
    </div>
  );
}

export default Upload;