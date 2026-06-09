import { Link } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function Home() {
  const { portero } = useAuth();

  return (
    <div className="container py-5">
      <div className="text-center mb-5">
        <h1 className="display-5 fw-bold text-primary">Sistema de Parqueadero UPTC</h1>
        <p className="lead text-muted">
          Registro y control de acceso vehicular para la comunidad universitaria.
        </p>
      </div>

      {portero ? (
        <div className="row g-4 justify-content-center">
          <div className="col-md-4">
            <div className="card shadow-sm h-100">
              <div className="card-body text-center p-4">
                <h5 className="card-title">Dashboard</h5>
                <p className="card-text text-muted">Resumen de ocupación y movimientos recientes.</p>
                <Link to="/dashboard" className="btn btn-primary">Ir al Dashboard</Link>
              </div>
            </div>
          </div>
          {portero.rol === 'ADMIN' && (
            <div className="col-md-4">
              <div className="card shadow-sm h-100">
                <div className="card-body text-center p-4">
                  <h5 className="card-title">Registrar</h5>
                  <p className="card-text text-muted">Registrar vehículos y propietarios en la plataforma.</p>
                  <Link to="/registro-completo" className="btn btn-primary">Ir a Registrar</Link>
                </div>
              </div>
            </div>
          )}
          <div className="col-md-4">
            <div className="card shadow-sm h-100">
              <div className="card-body text-center p-4">
                <h5 className="card-title">Control de Acceso</h5>
                <p className="card-text text-muted">Registrar ingreso y salida de vehículos.</p>
                <Link to="/acceso" className="btn btn-primary">Control de Acceso</Link>
              </div>
            </div>
          </div>
          <div className="col-md-4">
            <div className="card shadow-sm h-100">
              <div className="card-body text-center p-4">
                <h5 className="card-title">Consulta</h5>
                <p className="card-text text-muted">Consultar información de vehículos.</p>
                <Link to="/consulta" className="btn btn-primary">Consultar</Link>
              </div>
            </div>
          </div>
        </div>
      ) : (
        <div className="text-center">
          <p className="fs-5 mb-4">Inicia sesión para acceder al sistema.</p>
          <Link to="/login" className="btn btn-primary btn-lg px-5">Iniciar sesión</Link>
        </div>
      )}
    </div>
  );
}
