
import { NavLink } from "react-router-dom";
import {
    LayoutDashboard,
    Calculator,
    History,
    Landmark
} from "lucide-react";

function Sidebar() {
    return (
        <aside className="sidebar">
            <div className="sidebar-brand">
                <Landmark size={28} />
                <span>BondEngine</span>
            </div>

            <nav className="sidebar-menu">
                <NavLink to="/" end>
                    <LayoutDashboard size={19} />
                    Dashboard
                </NavLink>

                <NavLink to="/valuation">
                    <Calculator size={19} />
                    Bond Valuation
                </NavLink>

                <NavLink to="/history">
                    <History size={19} />
                    Valuation History
                </NavLink>
            </nav>

            <div className="sidebar-footer">
                Fixed Income Analytics
            </div>
        </aside>
    );
}

export default Sidebar;
