
import { useEffect, useState } from "react";
import { getValuationHistory } from "../services/api";
import { RefreshCw } from "lucide-react";

function ValuationHistory() {

    const [history, setHistory] = useState([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState("");

    const loadHistory = async () => {
        try {
            setLoading(true);
            setError("");

            const data = await getValuationHistory();
            setHistory(data);

        } catch (err) {
            setError(
                err.response?.data?.message ||
                "Unable to fetch valuation history."
            );
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        loadHistory();
    }, []);

    const currency = (value) =>
        `₹${Number(value).toLocaleString("en-IN", {
            minimumFractionDigits: 2,
            maximumFractionDigits: 2
        })}`;

    return (
        <div className="page-content">

            <div className="page-heading">
                <div>
                    <h1>Valuation History</h1>
                    <p>View previously calculated bond valuations</p>
                </div>

                <button className="refresh-button" onClick={loadHistory}>
                    <RefreshCw size={17} />
                    Refresh
                </button>
            </div>

            {loading ? (
                <p>Loading valuation history...</p>
            ) : error ? (
                <p className="error-message">{error}</p>
            ) : history.length === 0 ? (
                <p>No valuation records found.</p>
            ) : (
                <div className="history-table-wrapper">
                    <table className="history-table">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Bond ID</th>
                                <th>ISIN</th>
                                <th>Valuation Date</th>
                                <th>Market Yield</th>
                                <th>Clean Price</th>
                                <th>Dirty Price</th>
                                <th>Modified Duration</th>
                                <th>DV01</th>
                            </tr>
                        </thead>

                        <tbody>
                            {history.map((item) => (
                                <tr key={item.valuationId}>
                                    <td>{item.valuationId}</td>
                                    <td>{item.bondId}</td>
                                    <td>{item.isin}</td>
                                    <td>{item.valuationDate}</td>
                                    <td>{item.marketYield}%</td>
                                    <td>{currency(item.cleanPrice)}</td>
                                    <td>{currency(item.dirtyPrice)}</td>
                                    <td>{Number(item.modifiedDuration).toFixed(4)}</td>
                                    <td>{currency(item.dv01)}</td>
                                </tr>
                            ))}
                        </tbody>
                    </table>
                </div>
            )}

        </div>
    );
}

export default ValuationHistory;
