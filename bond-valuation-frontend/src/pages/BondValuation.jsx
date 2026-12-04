
import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { calculateValuation } from "../services/api";
import { Calculator, ArrowRight } from "lucide-react";

function BondValuation() {

    const navigate = useNavigate();

    const [form, setForm] = useState({
        bondId: "5",
        valuationDate: "2026-12-04",
        settlementDate: "2026-12-04",
        dayCountConvention: "ACT_ACT_ICMA",
        baseDemand: "1000",
        newPrice: "9700",
        priceElasticity: "-2"
    });

    const [loading, setLoading] = useState(false);
    const [error, setError] = useState("");

    const handleChange = (e) => {
        setForm({
            ...form,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        setLoading(true);
        setError("");

        try {
            const data = {
                ...form,
                bondId: Number(form.bondId),
                baseDemand: Number(form.baseDemand),
                newPrice: Number(form.newPrice),
                priceElasticity: Number(form.priceElasticity)
            };

            const response = await calculateValuation(data);

            // Save valuation result
            sessionStorage.setItem(
                "valuationResult",
                JSON.stringify(response)
            );

            // Navigate to separate results page
            navigate("/valuation-results");

        } catch (err) {
            setError(
                err.response?.data?.message ||
                "Valuation failed. Please check your inputs and backend services."
            );
        } finally {
            setLoading(false);
        }
    };

    return (
        <div className="page-content">

            <div className="page-heading">
                <div>
                    <h1>Bond Valuation</h1>
                    <p>
                        Calculate bond prices, risk metrics and demand estimates
                    </p>
                </div>
            </div>

            <div className="valuation-form-page">

                <div className="valuation-form-card">

                    <h2>
                        <Calculator size={21} />
                        Valuation Inputs
                    </h2>

                    <form onSubmit={handleSubmit}>

                        <label>Bond ID</label>
                        <input
                            type="number"
                            name="bondId"
                            value={form.bondId}
                            onChange={handleChange}
                            min="1"
                            required
                        />

                        <label>Valuation Date</label>
                        <input
                            type="date"
                            name="valuationDate"
                            value={form.valuationDate}
                            onChange={handleChange}
                            required
                        />

                        <label>Settlement Date</label>
                        <input
                            type="date"
                            name="settlementDate"
                            value={form.settlementDate}
                            onChange={handleChange}
                            required
                        />

                        <label>Day Count Convention</label>
                        <select
                            name="dayCountConvention"
                            value={form.dayCountConvention}
                            onChange={handleChange}
                        >
                            <option value="ACT_ACT_ISDA">ACT/ACT ISDA</option>
                            <option value="ACT_ACT_ICMA">ACT/ACT ICMA</option>
                            <option value="ACT_360">ACT/360</option>
                            <option value="ACT_365_FIXED">ACT/365 Fixed</option>
                            <option value="ACT_365L">ACT/365L</option>
                            <option value="THIRTY_360_US">30/360 US</option>
                            <option value="THIRTY_E_360">30E/360</option>
                            <option value="THIRTY_E_360_ISDA">30E/360 ISDA</option>
                        </select>

                        <div className="form-divider">
                            Demand Scenario
                        </div>

                        <label>Base Demand</label>
                        <input
                            type="number"
                            name="baseDemand"
                            value={form.baseDemand}
                            onChange={handleChange}
                            min="0.000001"
                            step="any"
                            required
                        />

                        <label>New Price (₹)</label>
                        <input
                            type="number"
                            name="newPrice"
                            value={form.newPrice}
                            onChange={handleChange}
                            min="0.000001"
                            step="any"
                            required
                        />

                        <label>Price Elasticity</label>
                        <input
                            type="number"
                            name="priceElasticity"
                            value={form.priceElasticity}
                            onChange={handleChange}
                            min="-10"
                            max="0"
                            step="any"
                        />

                        <button type="submit" disabled={loading}>
                            {loading ? (
                                "Calculating..."
                            ) : (
                                <>
                                    Calculate Valuation
                                    <ArrowRight size={18} />
                                </>
                            )}
                        </button>

                    </form>

                    {error && (
                        <p className="error-message">{error}</p>
                    )}

                </div>

                <p className="form-note">
                    Your valuation will include pricing, risk,
                    demand analytics and detailed cash-flow analysis.
                </p>

            </div>

        </div>
    );
}

export default BondValuation;
