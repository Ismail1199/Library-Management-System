export default function Input({

    label,

    ...props

}) {

    return (

        <div>

            {

                label &&

                <label className="block mb-2 font-medium">

                    {label}

                </label>

            }

            <input

                {...props}

                className="w-full border rounded-lg p-3 outline-none focus:ring-2 focus:ring-indigo-500"

            />

        </div>

    );

}