import { Link } from "react-router-dom";
import Navbar from "../components/Navbar";
import "./Home.css";

function Home() {
  return (
    <div>
      <Navbar />
      <div className="home-container">
        <h1>Apna Document Samjho, Aasani Se</h1>
        <p>Rent Agreement, Offer Letter, Loan Papers - Sab Simple Hindi Me</p>
        <Link to="/upload"><button className="home-btn">Apna Document Samjho</button></Link>
        <div className="cards">
          <div className="card">🏠<h3>Rent Agreement</h3></div>
          <div className="card">💼<h3>Offer Letter</h3></div>
          <div className="card">💰<h3>Loan Papers</h3></div>
        </div>
      </div>
    </div>
  );
}
export default Home;