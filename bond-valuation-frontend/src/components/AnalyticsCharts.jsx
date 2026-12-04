
import {
    ResponsiveContainer,
    BarChart,
    Bar,
    XAxis,
    YAxis,
    CartesianGrid,
    Tooltip,
    Legend,
    ComposedChart,
    Line
} from "recharts";

function AnalyticsCharts({ pricing, risk }) {

    const cashFlows = pricing?.cashFlowValuations ?? [];

    const cashFlowData = cashFlows.map((flow, index) => ({
        payment: `Payment ${index + 1}`,
        date: flow.paymentDate,
        presentValue: Number(flow.presentValue),
        cashFlowAmount: Number(flow.cashFlowAmount)
    }));

    const riskData = [
        {
            metric: "Macaulay Duration",
            value: Number(risk.macaulayDuration)
        },
        {
            metric: "Modified Duration",
            value: Number(risk.modifiedDuration)
        },
        {
            metric: "Convexity",
            value: Number(risk.convexity)
        }
    ];

    const currency = (value) =>
        `₹${Number(value).toLocaleString("en-IN", {
            maximumFractionDigits: 2
        })}`;

    return (
        <div className="analytics-charts">

            <div className="chart-card">
                <h3>Cash Flow Present Value</h3>
                <p>Present value contribution of each future payment</p>

                <ResponsiveContainer width="100%" height={320}>
                    <BarChart data={cashFlowData}>
                        <CartesianGrid strokeDasharray="3 3" />

                        <XAxis
                            dataKey="payment"
                            tick={{ fontSize: 11 }}
                        />

                        <YAxis
                            tickFormatter={currency}
                            width={90}
                        />

                        <Tooltip
                            formatter={(value) => currency(value)}
                            labelFormatter={(label, payload) =>
                                payload?.[0]?.payload?.date || label
                            }
                        />

                        <Legend />

                        <Bar
                            dataKey="presentValue"
                            name="Present Value"
                            fill="#315b9a"
                            radius={[5, 5, 0, 0]}
                        />
                    </BarChart>
                </ResponsiveContainer>
            </div>

            <div className="chart-card">
                <h3>Risk Metrics</h3>
                <p>Duration and convexity measurements</p>

                <ResponsiveContainer width="100%" height={320}>
                    <ComposedChart data={riskData}>
                        <CartesianGrid strokeDasharray="3 3" />

                        <XAxis
                            dataKey="metric"
                            tick={{ fontSize: 10 }}
                            interval={0}
                        />

                        <YAxis />

                        <Tooltip
                            formatter={(value) =>
                                Number(value).toFixed(4)
                            }
                        />

                        <Legend />

                        <Bar
                            dataKey="value"
                            name="Risk Metric"
                            fill="#168779"
                            radius={[5, 5, 0, 0]}
                        />

                        <Line
                            type="monotone"
                            dataKey="value"
                            name="Metric Trend"
                            stroke="#e49b37"
                            strokeWidth={2}
                        />
                    </ComposedChart>
                </ResponsiveContainer>
            </div>

        </div>
    );
}

export default AnalyticsCharts;
