import { useState } from 'react';
import api from '../api/axios';

const emptyForm = {
  codigoInstitucional: '',
  nombreCompleto: '',
  documento: '',
  correoInstitucional: '',
  telefono: '',
};

export default function RegisterUser() {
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
    try {
      const payload = { ...form, codigoInstitucional: form.codigoInstitucional || null };
      const { data } = await api.post('/usuarios', payload);
      setSuccess(`Usuario registrado exitosamente. ID: ${data.id}`);
      setForm(emptyForm);
    } catch (err) {
      const errData = err.response?.data;
      let msg = '';
      if (errData?.erroresCampo) {
        msg = Object.values(errData.erroresCampo).join(' | ');
      } else if (errData?.error) {
        msg = errData.error;
      } else {
        msg = 'Error al registrar el usuario.';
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
          <h3 className="mb-4">Registrar Usuario</h3>

          {success && <div className="alert alert-success">{success}</div>}
          {error && <div className="alert alert-danger">{error}</div>}

          <div className="card shadow-sm">
            <div className="card-body p-4">
              <form onSubmit={handleSubmit}>
                <div className="mb-3">
                  <label className="form-label">Código Institucional</label>
                  <input type="text" name="codigoInstitucional" className="form-control"
                    value={form.codigoInstitucional} onChange={handleChange}
                    placeholder="Opcional para docentes/funcionarios" />
                </div>
                <div className="mb-3">
                  <label className="form-label">Nombre Completo</label>
                  <input type="text" name="nombreCompleto" className="form-control"
                    value={form.nombreCompleto} onChange={handleChange} required />
                </div>
                <div className="mb-3">
                  <label className="form-label">Documento de Identidad</label>
                  <input type="text" name="documento" className="form-control"
                    value={form.documento} onChange={handleChange} required />
                </div>
                <div className="mb-3">
                  <label className="form-label">Correo Institucional</label>
                  <input type="email" name="correoInstitucional" className="form-control"
                    value={form.correoInstitucional} onChange={handleChange} required />
                </div>
                <div className="mb-3">
                  <label className="form-label">Teléfono</label>
                  <input type="text" name="telefono" className="form-control"
                    value={form.telefono} onChange={handleChange} />
                </div>
                <div className="d-flex gap-2">
                  <button type="submit" className="btn btn-primary" disabled={loading}>
                    {loading ? 'Guardando...' : 'Guardar'}
                  </button>
                  <button type="button" className="btn btn-secondary" onClick={() => setForm(emptyForm)}>
                    Limpiar
                  </button>
                </div>
              </form>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
