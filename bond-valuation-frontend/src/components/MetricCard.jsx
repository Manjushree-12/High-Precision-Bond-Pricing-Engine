
function MetricCard({ title, value, subtitle, icon: Icon }) {
    return (
        <div className="metric-card">
            <div className="metric-card-header">
                <span>{title}</span>
                {Icon && <Icon size={21} />}
            </div>

            <h2>{value}</h2>

            {subtitle && (
                <p>{subtitle}</p>
            )}
        </div>
    );
}

export default MetricCard;
