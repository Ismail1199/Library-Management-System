import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";

import Login from "./pages/auth/Login";
import Register from "./pages/auth/Register";

import Dashboard from "./pages/dashboard/Dashboard";

import Books from "./pages/books/Books";
import BookDetails from "./pages/books/BookDetails";
import CreateBook from "./pages/books/CreateBook";

import Libraries from "./pages/libraries/Libraries";
import LibraryDetails from "./pages/libraries/LibraryDetails";
import CreateLibrary from "./pages/libraries/CreateLibrary";

import Inventory from "./pages/inventory/Inventory";

import CreateLibrarian from "./pages/users/CreateLibrarian";

import NotFound from "./pages/NotFound";

import ProtectedRoute from "./routes/ProtectedRoute";

function App() {

    return (

        <BrowserRouter>

            <Routes>

                <Route
                    path="/"
                    element={<Navigate to="/login" replace />}
                />

                <Route
                    path="/login"
                    element={<Login />}
                />

                <Route
                    path="/register"
                    element={<Register />}
                />

                <Route
                    path="/dashboard"
                    element={
                        <ProtectedRoute>
                            <Dashboard />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/books"
                    element={
                        <ProtectedRoute>
                            <Books />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/books/create"
                    element={
                        <ProtectedRoute>
                            <CreateBook />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/books/:id"
                    element={
                        <ProtectedRoute>
                            <BookDetails />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/libraries"
                    element={
                        <ProtectedRoute>
                            <Libraries />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/libraries/create"
                    element={
                        <ProtectedRoute>
                            <CreateLibrary />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/libraries/:id"
                    element={
                        <ProtectedRoute>
                            <LibraryDetails />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/inventory"
                    element={
                        <ProtectedRoute>
                            <Inventory />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="/users/create-librarian"
                    element={
                        <ProtectedRoute>
                            <CreateLibrarian />
                        </ProtectedRoute>
                    }
                />

                <Route
                    path="*"
                    element={<NotFound />}
                />

            </Routes>

        </BrowserRouter>

    );

}

export default App;