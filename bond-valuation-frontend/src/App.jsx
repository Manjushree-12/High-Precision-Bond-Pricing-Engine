
import { BrowserRouter, Routes, Route } from "react-router-dom";

import Navbar from "./components/Navbar";
import Sidebar from "./components/Sidebar";

import Dashboard from "./pages/Dashboard";
import BondValuation from "./pages/BondValuation";
import ValuationHistory from "./pages/ValuationHistory";
import ValuationResults from "./pages/ValuationResults";
import "./App.css";

function AppLayout() {
    return (
        <div className="app-layout">
            <Sidebar />

            <div className="main-section">
                <Navbar />

                <Routes>
                    <Route path="/" element={<Dashboard />} />
                    <Route path="/valuation" element={<BondValuation />} />
                    <Route path="/history" element={<ValuationHistory />} />
                    <Route path="/valuation-results" element={<ValuationResults />} />
                </Routes>
            </div>
        </div>
    );
}

function App() {
    return (
        <BrowserRouter>
            <AppLayout />
        </BrowserRouter>
    );
}

export default App;
