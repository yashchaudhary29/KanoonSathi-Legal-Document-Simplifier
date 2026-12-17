import "./UploadBox.css";

function UploadBox({ file, setFile, type, setType, onUpload }) {
  return (
    <div className="upload-box">
      <h2>PDF Upload Karo</h2>
      <input type="file" accept=".pdf" onChange={(e) => setFile(e.target.files[0])} />
      {file && <p>Selected: {file.name}</p>}

      <label>Document Type Chuno:</label>
      <select value={type} onChange={(e) => setType(e.target.value)}>
        <option value="RENT">Rent Agreement</option>
        <option value="JOB">Offer Letter</option>
        <option value="LOAN">Loan Papers</option>
      </select>

      <button onClick={onUpload}>Analyse Karo</button>
    </div>
  );
}
export default UploadBox;