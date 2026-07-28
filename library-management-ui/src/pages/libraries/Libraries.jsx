import { useEffect, useState } from "react";

import DashboardLayout from "../../layouts/DashboardLayout";
import LibraryCard from "../../components/libraries/LibraryCard";

import libraryService from "../../services/libraryService";

export default function Libraries() {

    const [libraries, setLibraries] = useState([]);

    const [filtered, setFiltered] = useState([]);

    const [search, setSearch] = useState("");

    const [loading, setLoading] = useState(true);

    useEffect(() => {

        loadLibraries();

    }, []);

    const loadLibraries = async () => {

        try {

            const data = await libraryService.getAllLibraries();

            setLibraries(data);

            setFiltered(data);

        }

        catch(error){

            console.error(error);

        }

        finally{

            setLoading(false);

        }

    };

    useEffect(() => {

        setFiltered(

            libraries.filter(library =>

                library.name
                    .toLowerCase()
                    .includes(search.toLowerCase())

            )

        );

    }, [search, libraries]);

    return (

        <DashboardLayout>

            <div className="flex justify-between items-center mb-8">

                <div>

                    <h1 className="text-4xl font-bold">

                        Libraries

                    </h1>

                    <p className="text-gray-500">

                        Browse all registered libraries

                    </p>

                </div>

                <input

                    type="text"

                    placeholder="Search library..."

                    value={search}

                    onChange={(e)=>setSearch(e.target.value)}

                    className="border rounded-lg px-4 py-2 w-72"

                />

            </div>

            {

                loading

                ?

                <p>Loading...</p>

                :

                <div className="grid lg:grid-cols-3 md:grid-cols-2 gap-6">

                    {

                        filtered.map(library => (

                            <LibraryCard

                                key={library.id}

                                library={library}

                            />

                        ))

                    }

                </div>

            }

        </DashboardLayout>

    );

}