import "./ResultCard.css";

function ResultCard({ title, items = [], type }) {
  return (
    <div className={`result-card ${type}`}>
      <h3>{title}</h3>
      {items.map((item, i) => (
        <p key={i}>{item}</p>
      ))}
    </div>
  );
}

export default ResultCard;