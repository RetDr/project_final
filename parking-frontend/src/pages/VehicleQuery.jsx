import { useState } from 'react';
import api from '../api/axios';

export default function VehicleQuery() {
  const [placa, setPlaca] = useState('');
  const [vehiculo, setVehiculo] = useState(null);
  const [historial, setHistorial] = useState([]);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const handleSearch = async (e) => {
    e.preventDefault();
    if (!placa.trim()) return;
    setError('');
    setVehiculo(null);
    setHistorial([]);
    setLoading(true);
    try {
      const placaNorm = placa.trim().toUpperCase();
      const [vRes, hRes] = await Promise.all([
        api.get(`/vehiculos/${placaNorm}`),
        api.get(`/movimientos/historial/${placaNorm}`),
      ]);
      setVehiculo(vRes.data);
      setHistorial(hRes.data);
    } catch (err) {
      console.error('Error consultando vehículo:', err.response?.data, err);
      setError(err.response?.data?.detalle || err.response?.data?.error || 'Vehículo no encontrado.');
    } finally {
      setLoading(false);
    }
  };

  const estadoActual = historial.find((m) => m.estado === 'ACTIVO');

  return (
    <div className="container py-5">
      <h3 className="mb-4">Consulta de Vehículo</h3>

      <form onSubmit={handleSearch} className="mb-4">
        <div className="input-group input-group-lg">
          <input
            type="text"
            className="form-control text-uppercase"
            value={placa}
            onChange={(e) => setPlaca(e.target.value.toUpperCase())}
            placeholder="Ingresa la placa"
          />
          <button type="submit" className="btn btn-primary" disabled={loading}>
            {loading ? 'Buscando...' : 'Buscar'}
          </button>
        </div>
      </form>

      {error && <div className="alert alert-danger">{error}</div>}

      {vehiculo && (
        <div className="row g-4">
          <div className="col-md-6">
            <div className="card shadow-sm">
              <div className="card-header bg-primary text-white">
                Datos del Vehículo
              </div>
              <div className="card-body">
                <p><strong>Placa:</strong> {vehiculo.placa}</p>
                <p><strong>Tipo:</strong> {vehiculo.tipo}</p>
                <p><strong>Marca:</strong> {vehiculo.marca || '—'}</p>
                <p><strong>Modelo:</strong> {vehiculo.modelo || '—'}</p>
                <p><strong>Color:</strong> {vehiculo.color || '—'}</p>
                <p>
                  <strong>Estado:</strong>{' '}
                  {estadoActual ? (
                    <span className="badge bg-success">Dentro del campus</span>
                  ) : (
                    <span className="badge bg-secondary">Fuera del campus</span>
                  )}
                </p>
                {estadoActual && (
                  <p><strong>Ingresó:</strong> {new Date(estadoActual.fechaHoraIngreso).toLocaleString('es-CO')}</p>
                )}
              </div>
            </div>
          </div>

          {vehiculo.propietario ? (
            <div className="col-md-6">
              <div className="card shadow-sm">
                <div className="card-header bg-secondary text-white">
                  Propietario
                </div>
                <div className="card-body">
                  <p><strong>Nombre:</strong> {vehiculo.propietario.nombreCompleto}</p>
                  <p><strong>Código:</strong> {vehiculo.propietario.codigoInstitucional}</p>
                  <p><strong>Documento:</strong> {vehiculo.propietario.documento}</p>
                  <p><strong>Correo:</strong> {vehiculo.propietario.correoInstitucional}</p>
                  <p><strong>Teléfono:</strong> {vehiculo.propietario.telefono || '—'}</p>
                </div>
              </div>
            </div>
          ) : (
            <div className="col-md-6">
              <div className="card shadow-sm border-warning">
                <div className="card-body text-center text-warning py-4">
                  <strong>Vehículo Invitado</strong>
                  <p className="text-muted mb-0">No tiene propietario registrado.</p>
                </div>
              </div>
            </div>
          )}

          <div className="col-12">
            <h5>Historial de Movimientos</h5>
            <div className="table-responsive">
              <table className="table table-sm table-striped">
                <thead>
                  <tr>
                    <th>Ingreso</th>
                    <th>Salida</th>
                    <th>Estado</th>
                    <th>Portero</th>
                  </tr>
                </thead>
                <tbody>
                  {historial.map((m) => (
                    <tr key={m.id}>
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
                  {historial.length === 0 && (
                    <tr><td colSpan={4} className="text-center text-muted">Sin historial</td></tr>
                  )}
                </tbody>
              </table>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
