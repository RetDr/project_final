import { useState } from 'react';
import api from '../api/axios';

const emptyForm = {
  placa: '',
  marca: '',
  modelo: '',
  color: '',
  tipo: 'AUTOMOVIL',
  usuarioId: '',
};

export default function RegisterVehicle() {
  const [form, setForm] = useState(emptyForm);
  const [success, setSuccess] = useState('');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');
    setLoading(true);

    const payload = {
      ...form,
      placa: form.placa.toUpperCase(),
      usuarioId: form.usuarioId ? Number(form.usuarioId) : null,
    };

    try {
      const { data } = await api.post('/vehiculos', payload);
      setSuccess(`Vehículo registrado: ${data.placa}`);
      setForm(emptyForm);
    } catch (err) {
      const errData = err.response?.data;
      let msg = '';
      if (errData?.erroresCampo) {
        msg = Object.values(errData.erroresCampo).join(' | ');
      } else if (errData?.error) {
        msg = errData.error + (errData.detalle ? `: ${errData.detalle}` : '');
      } else {
        msg = 'Error al registrar el vehículo.';
      }
      setError(msg);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container py-5">
      <div className="row justify-content-center">
        <div className="col-md-7">
          <h3 className="mb-4">Registrar Vehículo</h3>

          {success && <div className="alert alert-success">{success}</div>}
          {error && <div className="alert alert-danger">{error}</div>}

          <div className="card shadow-sm">
            <div className="card-body p-4">
              <form onSubmit={handleSubmit}>
                <div className="mb-3">
                  <label className="form-label">Placa</label>
                  <input type="text" name="placa" className="form-control text-uppercase"
                    value={form.placa} onChange={handleChange} required />
                </div>
                <div className="row">
                  <div className="col-md-6 mb-3">
                    <label className="form-label">Marca</label>
                    <input type="text" name="marca" className="form-control"
                      value={form.marca} onChange={handleChange} />
                  </div>
                  <div className="col-md-6 mb-3">
                    <label className="form-label">Modelo</label>
                    <input type="text" name="modelo" className="form-control"
                      value={form.modelo} onChange={handleChange} />
                  </div>
                </div>
                <div className="row">
                  <div className="col-md-6 mb-3">
                    <label className="form-label">Color</label>
                    <input type="text" name="color" className="form-control"
                      value={form.color} onChange={handleChange} />
                  </div>
                  <div className="col-md-6 mb-3">
                    <label className="form-label">Tipo de Vehículo</label>
                    <select name="tipo" className="form-select" value={form.tipo} onChange={handleChange}>
                      <option value="AUTOMOVIL">Automóvil</option>
                      <option value="MOTOCICLETA">Motocicleta</option>
                      <option value="CAMIONETA">Camioneta</option>
                      <option value="BICICLETA">Bicicleta</option>
                    </select>
                  </div>
                </div>
                <div className="mb-3">
                  <label className="form-label">ID del Propietario (opcional)</label>
                  <input type="number" name="usuarioId" className="form-control"
                    value={form.usuarioId} onChange={handleChange}
                    placeholder="Dejar vacío si es invitado" />
                </div>
                <button type="submit" className="btn btn-primary" disabled={loading}>
                  {loading ? 'Registrando...' : 'Registrar Vehículo'}
                </button>
              </form>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
