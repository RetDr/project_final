import { Link } from 'react-router-dom';

export default function Home() {
  return (
    <div className="container py-5">
      <div className="text-center mb-5">
        <h1 className="display-5 fw-bold text-primary">Sistema de Parqueadero UPTC</h1>
        <p className="lead text-muted">
          Registro y control de acceso vehicular para la comunidad universitaria.
        </p>
      </div>

      <div className="row g-4 justify-content-center">
        <div className="col-md-5">
          <div className="card shadow-sm h-100">
            <div className="card-body text-center p-4">
              <div className="mb-3">
                <span style={{ fontSize: '2.5rem' }}>👤</span>
              </div>
              <h5 className="card-title">Registrar Usuario</h5>
              <p className="card-text text-muted">
                Registra tus datos como miembro de la comunidad universitaria.
              </p>
              <Link to="/registro-usuario" className="btn btn-primary">
                Registrar Usuario
              </Link>
            </div>
          </div>
        </div>

        <div className="col-md-5">
          <div className="card shadow-sm h-100">
            <div className="card-body text-center p-4">
              <div className="mb-3">
                <span style={{ fontSize: '2.5rem' }}>🚗</span>
              </div>
              <h5 className="card-title">Registrar Vehículo</h5>
              <p className="card-text text-muted">
                Asocia tu vehículo a tu cuenta para agilizar el ingreso al campus.
              </p>
              <Link to="/registro-vehiculo" className="btn btn-primary">
                Registrar Vehículo
              </Link>
            </div>
          </div>
        </div>
      </div>

      <div className="text-center mt-5">
        <p className="text-muted small">
          ¿Eres portero?{' '}
          <Link to="/login">Accede aquí</Link>
        </p>
      </div>
    </div>
  );
}
