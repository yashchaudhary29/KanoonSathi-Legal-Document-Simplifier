import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import { getMyDocuments } from "../api";
import "./MyDocuments.css";

function MyDocuments() {
  const [docs, setDocs] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const navigate = useNavigate();

  useEffect(() => {
    const fetchDocs = async () => {
      const savedUser = localStorage.getItem("user");
      if (!savedUser) {
        alert("Pehle login karo!");
        navigate("/login");
        return;
      }

      try {
        const user = JSON.parse(savedUser);
        const data = await getMyDocuments(user.id);
        setDocs(Array.isArray(data) ? data : []);
      } catch (err) {
        console.error("Documents fetch error:", err);
        setError("Abhi koi document nahi mila ya backend connect nahi hua.");
      } finally {
        setLoading(false);
      }
    };

    fetchDocs();
  }, [navigate]);

  return (
    <div>
      <Navbar />
      <div className="my-doc-container">
        <h2>Mere Documents</h2>

        {loading && <p>Documents load ho rahe hain...</p>}
        {error && <p>{error}</p>}
        {!loading && !error && docs.length === 0 && (
          <p>
            Abhi tak koi document upload nahi hua.{" "}
            <Link to="/upload">Upload karo</Link>
          </p>
        )}

        {docs.map((d) => (
          <div key={d.id} className="doc-row">
            <span>
              {d.fileName} - {d.documentType || d.type}
            </span>
            <Link to={`/result/${d.id}`}>Dekho →</Link>
          </div>
        ))}
      </div>
    </div>
  );
}

export default MyDocuments;