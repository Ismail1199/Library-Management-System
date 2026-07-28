import { Library, MapPin, Phone, Eye } from "lucide-react";
import { Link } from "react-router-dom";

export default function LibraryCard({ library }) {

    return (

        <div className="bg-white rounded-xl shadow hover:shadow-lg transition border p-6">

            <div className="flex items-center gap-3 mb-5">

                <Library
                    className="text-indigo-600"
                    size={32}
                />

                <div>

                    <h2 className="text-xl font-bold">

                        {library.name}

                    </h2>

                    <div className="flex items-center gap-2 text-gray-500">

                        <MapPin size={16}/>

                        {library.address}

                    </div>

                </div>

            </div>

            <div className="flex items-center gap-2 text-gray-600 mb-5">

                <Phone size={16}/>

                {library.phone}

            </div>

            <Link

                to={`/libraries/${library.id}`}

                className="inline-flex items-center gap-2 bg-indigo-600 text-white px-4 py-2 rounded-lg hover:bg-indigo-700"

            >

                <Eye size={18}/>

                View Details

            </Link>

        </div>

    );

}