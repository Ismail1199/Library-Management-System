export default function TextArea({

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

            <textarea

                {...props}

                className="w-full border rounded-lg p-3 outline-none focus:ring-2 focus:ring-indigo-500"

            />

        </div>

    );

}