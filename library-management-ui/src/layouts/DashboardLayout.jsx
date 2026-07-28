import Sidebar from "../components/layout/Sidebar";
import Navbar from "../components/layout/Navbar";

export default function DashboardLayout({ children }) {

    return (

        <div className="bg-gray-100 min-h-screen">

            <Sidebar />

            <div className="ml-72 min-h-screen">

                <Navbar />

                <main className="pt-24 px-8 pb-8">

                    {children}

                </main>

            </div>

        </div>

    );

}