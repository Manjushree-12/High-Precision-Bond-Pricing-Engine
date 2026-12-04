
import { useNavigate } from "react-router-dom";
import {
    IndianRupee,
    Activity,
    TrendingUp,
    ArrowLeft
} from "lucide-react";

import AnalyticsCharts from "../components/AnalyticsCharts";

function ValuationResults() {

    const navigate = useNavigate();

    // Retrieve the latest valuation result
    const savedResult = sessionStorage.getItem("valuationResult");
    const result = savedResult ? JSON.parse(savedResult) : null;

    const currency = (value) =>
        `₹${Number(value ?? 0).toLocaleString("en-IN", {
            minimumFractionDigits: 2,
            maximumFractionDigits: 2
        })}`;

    if (!result) {
        return (
            <div className="page-content">
                <h1>No Valuation Results Found</h1>
                <p>Please calculate a bond valuation first.</p>

                <button onClick={() => navigate("/valuation")}>
                    Back to Valuation
                </button>
            </div>
        );
    }

    const cashFlows = result.pricing.cashFlowValuations ?? [];

    return (
        <div className="page-content">

            <div className="page-heading results-heading">
                <div>
                    <h1>Valuation Results</h1>
                    <p>
                        {result.isin} · Bond ID {result.bondId}
                    </p>
                </div>

                <button
                    className="back-button"
                    onClick={() => navigate("/valuation")}
                >
                    <ArrowLeft size={18} />
                    Back to Inputs
                </button>
            </div>

            {/* Pricing Analytics */}
            <div className="result-section">
                <h3>
                    <IndianRupee size={19} />
                    Pricing Analytics
                </h3>

                <div className="result-grid">
                    <p>Clean Price
                        <strong>{currency(result.pricing.cleanPrice)}</strong>
                    </p>

                    <p>Dirty Price
                        <strong>{currency(result.pricing.dirtyPrice)}</strong>
                    </p>

                    <p>Accrued Interest
                        <strong>{currency(result.pricing.accruedInterest)}</strong>
                    </p>

                    <p>Market Yield
                        <strong>{result.pricing.marketYield}%</strong>
                    </p>
                </div>
            </div>

            {/* Risk Analytics */}
            <div className="result-section">
                <h3>
                    <Activity size={19} />
                    Risk Analytics
                </h3>

                <div className="result-grid">
                    <p>Macaulay Duration
                        <strong>
                            {Number(result.risk.macaulayDuration).toFixed(4)}
                        </strong>
                    </p>

                    <p>Modified Duration
                        <strong>
                            {Number(result.risk.modifiedDuration).toFixed(4)}
                        </strong>
                    </p>

                    <p>Convexity
                        <strong>
                            {Number(result.risk.convexity).toFixed(4)}
                        </strong>
                    </p>

                    <p>DV01
                        <strong>{currency(result.risk.dv01)}</strong>
                    </p>
                </div>
            </div>

            {/* Demand Analytics */}
            <div className="result-section">
                <h3>
                    <TrendingUp size={19} />
                    Demand Analytics
                </h3>

                <div className="result-grid">
                    <p>Base Demand
                        <strong>{result.demand.baseDemand}</strong>
                    </p>

                    <p>Estimated Demand
                        <strong>
                            {Number(result.demand.estimatedDemand).toFixed(2)}
                        </strong>
                    </p>

                    <p>Price Change
                        <strong>
                            {result.demand.priceChangePercentage}%
                        </strong>
                    </p>

                    <p>Demand Change
                        <strong>
                            {result.demand.demandChangePercentage}%
                        </strong>
                    </p>
                </div>
            </div>

            {/* Cash Flow Breakdown */}
            <div className="cashflow-section">
                <div className="section-heading">
                    <div>
                        <h3>Cash Flow Breakdown</h3>
                        <p>
                            Discounted future payments used in bond valuation
                        </p>
                    </div>

                    <span className="cashflow-count">
                        {cashFlows.length} Payments
                    </span>
                </div>

                <div className="table-container">
                    <table className="cashflow-table">
                        <thead>
                            <tr>
                                <th>Payment Date</th>
                                <th>Cash Flow Amount</th>
                                <th>Year Fraction</th>
                                <th>Discount Factor</th>
                                <th>Present Value</th>
                            </tr>
                        </thead>

                        <tbody>
                            {cashFlows.map((flow, index) => (
                                <tr key={index}>
                                    <td>{flow.paymentDate}</td>
                                    <td>{currency(flow.cashFlowAmount)}</td>
                                    <td>
                                        {Number(flow.yearFraction).toFixed(6)}
                                    </td>
                                    <td>
                                        {Number(flow.discountFactor).toFixed(8)}
                                    </td>
                                    <td>{currency(flow.presentValue)}</td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </div>
            </div>

            {/* Charts */}
            <AnalyticsCharts
                pricing={result.pricing}
                risk={result.risk}
            />

            <p className="result-timestamp">
                Calculated at:{" "}
                {new Date(result.calculatedAt).toLocaleString()}
            </p>

        </div>
    );
}

export default ValuationResults;
