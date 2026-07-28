export default function Button({

    children,

    loading,

    className = "",

    ...props

}) {

    return (

        <button

            {...props}

            disabled={loading}

            className={

                `px-6 py-3 rounded-lg transition

                bg-indigo-600

                hover:bg-indigo-700

                disabled:bg-gray-400

                text-white ${className}`

            }

        >

            {

                loading

                ?

                "Loading..."

                :

                children

            }

        </button>

    );

}