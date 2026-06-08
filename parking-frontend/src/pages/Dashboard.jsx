import { useState, useEffect, useCallback } from 'react';
import api from '../api/axios';

export default function Dashboard() {
  const [ocupacion, setOcupacion] = useState(null);
  const [recientes, setRecientes] = useState([]);
  const [loading, setLoading] = useState(true);

  const fetchData = useCallback(async () => {
    try {
      const [ocRes, recRes] = await Promise.all([
        api.get('/movimientos/ocupacion'),
        api.get('/movimientos/recientes'),
      ]);
      setOcupacion(ocRes.data);
      setRecientes(recRes.data);
    } catch {
      // silent
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    fetchData();
    const interval = setInterval(fetchData, 30000);
    return () => clearInterval(interval);
  }, [fetchData]);

  if (loading) return <div className="container py-5 text-center">Cargando...</div>;

  const porcentaje = ocupacion
    ? Math.round((ocupacion.espaciosOcupados / ocupacion.capacidadTotal) * 100)
    : 0;

  return (
    <div className="container py-5">
      <h3 className="mb-4">Dashboard</h3>

      {ocupacion && (
        <div className="row g-4 mb-5">
          <div className="col-md-4">
            <div className="card text-center border-primary">
              <div className="card-body">
                <h6 className="card-subtitle text-muted mb-2">Capacidad Total</h6>
                <h2 className="card-title text-primary">{ocupacion.capacidadTotal}</h2>
              </div>
            </div>
          </div>
          <div className="col-md-4">
            <div className="card text-center border-danger">
              <div className="card-body">
                <h6 className="card-subtitle text-muted mb-2">Ocupados</h6>
                <h2 className="card-title text-danger">{ocupacion.espaciosOcupados}</h2>
              </div>
            </div>
          </div>
          <div className="col-md-4">
            <div className="card text-center border-success">
              <div className="card-body">
                <h6 className="card-subtitle text-muted mb-2">Disponibles</h6>
                <h2 className="card-title text-success">{ocupacion.espaciosDisponibles}</h2>
              </div>
            </div>
          </div>

          <div className="col-12">
            <div className="card">
              <div className="card-body">
                <div className="d-flex justify-content-between mb-1">
                  <small>Ocupación actual</small>
                  <small>{porcentaje}%</small>
                </div>
                <div className="progress" style={{ height: '20px' }}>
                  <div
                    className={`progress-bar ${porcentaje > 90 ? 'bg-danger' : porcentaje > 70 ? 'bg-warning' : 'bg-success'}`}
                    style={{ width: `${porcentaje}%` }}
                  />
                </div>
              </div>
            </div>
          </div>
        </div>
      )}

      <h5 className="mb-3">Últimos ingresos</h5>
      <div className="table-responsive">
        <table className="table table-striped table-sm">
          <thead>
            <tr>
              <th>Placa</th>
              <th>Ingreso</th>
              <th>Salida</th>
              <th>Estado</th>
              <th>Portero</th>
            </tr>
          </thead>
          <tbody>
            {recientes.map((m) => (
              <tr key={m.id}>
                <td><strong>{m.placaVehiculo}</strong></td>
                <td>{new Date(m.fechaHoraIngreso).toLocaleString('es-CO')}</td>
                <td>{m.fechaHoraSalida ? new Date(m.fechaHoraSalida).toLocaleString('es-CO') : '—'}</td>
                <td>
                  <span className={`badge ${m.estado === 'ACTIVO' ? 'bg-success' : 'bg-secondary'}`}>
                    {m.estado}
                  </span>
                </td>
                <td>{m.nombrePortero}</td>
              </tr>
            ))}
            {recientes.length === 0 && (
              <tr><td colSpan={5} className="text-center text-muted">Sin movimientos</td></tr>
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}
