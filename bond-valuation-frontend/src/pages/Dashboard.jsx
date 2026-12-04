
import { useEffect, useState } from "react";
import {
    IndianRupee,
    Percent,
    Activity,
    TrendingUp
} from "lucide-react";

import MetricCard from "../components/MetricCard";
import { getValuationHistory } from "../services/api";

function Dashboard() {
    const [valuation, setValuation] = useState(null);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    useEffect(() => {
        async function loadDashboard() {
            try {
                const history = await getValuationHistory();

                if (history.length > 0) {
                    setValuation(history[0]);
                }
            } catch (err) {
                setError(
                    err.response?.data?.message ||
                    "Unable to connect to the valuation server."
                );
            } finally {
                setLoading(false);
            }
        }

        loadDashboard();
    }, []);

    if (loading) {
        return <div className="page-content">Loading dashboard...</div>;
    }

    if (error) {
        return <div className="page-content error-message">{error}</div>;
    }

    if (!valuation) {
        return (
            <div className="page-content">
                <h2>Welcome to Bond Valuation Engine</h2>
                <p>No valuation records found. Start by calculating a bond valuation.</p>
            </div>
        );
    }

    const formatCurrency = (value) =>
        `₹${Number(value).toLocaleString("en-IN", {
            minimumFractionDigits: 2,
            maximumFractionDigits: 2
        })}`;

    return (
        <div className="page-content">
            <div className="page-heading">
                <div>
                    <h1>Dashboard</h1>
                    <p>Overview of your latest bond valuation</p>
                </div>
            </div>

            <div className="bond-summary">
                <div>
                    <span>Latest Bond</span>
                    <h2>{valuation.isin}</h2>
                    <p>Bond ID: {valuation.bondId}</p>
                </div>

                <div>
                    <span>Valuation Date</span>
                    <h3>{valuation.valuationDate}</h3>
                </div>
            </div>

            <div className="metrics-grid">
                <MetricCard
                    title="Clean Price"
                    value={formatCurrency(valuation.cleanPrice)}
                    subtitle="Price excluding accrued interest"
                    icon={IndianRupee}
                />

                <MetricCard
                    title="Market Yield"
                    value={`${valuation.marketYield}%`}
                    subtitle="Latest market yield"
                    icon={Percent}
                />

                <MetricCard
                    title="Modified Duration"
                    value={Number(valuation.modifiedDuration).toFixed(4)}
                    subtitle="Price sensitivity measure"
                    icon={Activity}
                />

                <MetricCard
                    title="Convexity"
                    value={Number(valuation.convexity).toFixed(4)}
                    subtitle="Price-yield curvature"
                    icon={TrendingUp}
                />
            </div>

            <div className="dashboard-details">
                <h2>Latest Valuation Details</h2>

                <div className="details-grid">
                    <p>Dirty Price: <strong>{formatCurrency(valuation.dirtyPrice)}</strong></p>
                    <p>Accrued Interest: <strong>{formatCurrency(valuation.accruedInterest)}</strong></p>
                    <p>Macaulay Duration: <strong>{Number(valuation.macaulayDuration).toFixed(4)}</strong></p>
                    <p>DV01: <strong>{formatCurrency(valuation.dv01)}</strong></p>
                    <p>Estimated Demand: <strong>{Number(valuation.estimatedDemand).toFixed(2)}</strong></p>
                    <p>Demand Change: <strong>{valuation.demandChangePercentage}%</strong></p>
                    <p>Coupon Frequency: <strong>{valuation.couponFrequency || "Not applicable"}</strong></p>
                    <p>Day Count: <strong>{valuation.dayCountConvention}</strong></p>
                </div>
            </div>
        </div>
    );
}

export default Dashboard;
