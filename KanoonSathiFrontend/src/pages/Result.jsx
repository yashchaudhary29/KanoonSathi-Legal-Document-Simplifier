import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import ResultCard from "../components/ResultCard";
import { getAnalysisByDocumentId } from "../api";
import "./Result.css";

function Result() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const fetchResult = async () => {
      try {
        const res = await getAnalysisByDocumentId(id);
        const analysis = Array.isArray(res) ? res[0] : res;

        if (!analysis) {
          setError("Is document ka analysis abhi ready nahi hai.");
          return;
        }

        const toList = (val) => {
          if (Array.isArray(val)) return val;
          if (typeof val === "string" && val.trim() !== "") return [val];
          return [];
        };

        const rawDates =
          analysis.ImportDates ||
          analysis.importDates ||
          analysis.importantDates;

        setData({
          summaryHindi:
            analysis.summaryHindi ||
            analysis.summary ||
            "Summary available nahi hai.",
          goodPoints: toList(analysis.goodPoints),
          redFlags: toList(analysis.redFlags),
          importantDates: toList(rawDates),
        });
      } catch (err) {
        console.error("Analysis fetch error:", err);
        setError("Analysis load nahi ho paya. Backend check karo.");
      } finally {
        setLoading(false);
      }
    };

    fetchResult();
  }, [id]);

  return (
    <div>
      <Navbar />
      <div className="result-container">
        <h2>Document Ka Summary (Hindi Me)</h2>

        {loading && <p>Loading...</p>}
        {error && (
          <div>
            <p>{error}</p>
            <button onClick={() => navigate("/my-documents")}>
              Mere Documents par wapas jao
            </button>
          </div>
        )}

        {!loading && !error && data && (
          <>
            <p className="summary">{data.summaryHindi}</p>
            {data.goodPoints.length > 0 && (
              <ResultCard
                title="Sahi Points"
                items={data.goodPoints}
                type="good"
              />
            )}
            {data.redFlags.length > 0 && (
              <ResultCard
                title="Red Flags"
                items={data.redFlags}
                type="danger"
              />
            )}
            {data.importantDates.length > 0 && (
              <ResultCard
                title="Important Dates"
                items={data.importantDates}
                type="date"
              />
            )}
          </>
        )}
      </div>
    </div>
  );
}

export default Result;