import { BrowserRouter, Routes, Route } from 'react-router-dom';
import { AuthProvider } from './context/AuthContext';
import NavBar from './components/NavBar';
import ProtectedRoute from './components/ProtectedRoute';
import Home from './pages/Home';
import Login from './pages/Login';
import RegisterUser from './pages/RegisterUser';
import RegisterVehicle from './pages/RegisterVehicle';
import Dashboard from './pages/Dashboard';
import AccessControl from './pages/AccessControl';
import VehicleQuery from './pages/VehicleQuery';

export default function App() {
  return (
    <AuthProvider>
      <BrowserRouter>
        <NavBar />
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/login" element={<Login />} />
          <Route path="/registro-usuario" element={<RegisterUser />} />
          <Route path="/registro-vehiculo" element={<RegisterVehicle />} />
          <Route path="/dashboard" element={<ProtectedRoute><Dashboard /></ProtectedRoute>} />
          <Route path="/acceso" element={<ProtectedRoute><AccessControl /></ProtectedRoute>} />
          <Route path="/consulta" element={<ProtectedRoute><VehicleQuery /></ProtectedRoute>} />
        </Routes>
      </BrowserRouter>
    </AuthProvider>
  );
}
