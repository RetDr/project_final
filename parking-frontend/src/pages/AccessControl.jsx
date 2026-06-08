import { useState } from 'react';
import api from '../api/axios';

export default function AccessControl() {
  const [placa, setPlaca] = useState('');
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const [action, setAction] = useState('');

  const handleAction = async (tipo) => {
    if (!placa.trim()) return;
    setResult(null);
    setError('');
    setLoading(true);
    setAction(tipo);
    try {
      const endpoint = tipo === 'ingreso' ? '/movimientos/ingreso' : '/movimientos/salida';
      const { data } = await api.post(endpoint, { placa: placa.trim().toUpperCase() });
      setResult(data);
      setPlaca('');
    } catch (err) {
      setError(err.response?.data?.error || `Error al registrar ${tipo}.`);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container py-5">
      <div className="row justify-content-center">
        <div className="col-md-6">
          <h3 className="mb-4">Control de Acceso</h3>

          <div className="card shadow-sm mb-4">
            <div className="card-body p-4">
              <div className="mb-3">
                <label className="form-label fw-bold">Placa del Vehículo</label>
                <input
                  type="text"
                  className="form-control form-control-lg text-uppercase"
                  value={placa}
                  onChange={(e) => setPlaca(e.target.value.toUpperCase())}
                  placeholder="Ej: ABC123"
                  onKeyDown={(e) => e.key === 'Enter' && handleAction('ingreso')}
                  disabled={loading}
                />
              </div>
              <div className="d-grid gap-2">
                <button
                  className="btn btn-success btn-lg"
                  onClick={() => handleAction('ingreso')}
                  disabled={loading || !placa.trim()}
                >
                  {loading && action === 'ingreso' ? 'Registrando...' : 'Registrar Ingreso'}
                </button>
                <button
                  className="btn btn-danger btn-lg"
                  onClick={() => handleAction('salida')}
                  disabled={loading || !placa.trim()}
                >
                  {loading && action === 'salida' ? 'Registrando...' : 'Registrar Salida'}
                </button>
              </div>
            </div>
          </div>

          {result && (
            <div className="alert alert-success">
              <strong>{result.mensaje}</strong>
              <hr />
              <p className="mb-1">Placa: <strong>{result.placa}</strong></p>
              {result.vehiculo?.propietario && (
                <p className="mb-1">Propietario: {result.vehiculo.propietario.nombreCompleto}</p>
              )}
              {result.esInvitado && (
                <span className="badge bg-warning text-dark">Vehículo invitado — registrado automáticamente</span>
              )}
            </div>
          )}

          {error && (
            <div className="alert alert-danger">{error}</div>
          )}
        </div>
      </div>
    </div>
  );
}
