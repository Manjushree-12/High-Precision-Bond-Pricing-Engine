
import { Bell, UserCircle } from "lucide-react";

function Navbar() {
    return (
        <header className="navbar">
            <div className="navbar-title">
                Bond Valuation Engine
            </div>

            <div className="navbar-actions">
                <Bell size={20} />
                <div className="profile">
                    <UserCircle size={24} />
                    <span>Analyst</span>
                </div>
            </div>
        </header>
    );
}

export default Navbar;
