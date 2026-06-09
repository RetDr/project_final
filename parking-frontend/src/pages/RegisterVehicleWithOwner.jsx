import { useState, useEffect, useRef, useCallback } from 'react';
import api from '../api/axios';

const emptyForm = {
  codigoInstitucional: '',
  nombreCompleto: '',
  documento: '',
  correoInstitucional: '',
  telefono: '',
  placa: '',
  marca: '',
  modelo: '',
  color: '',
  tipo: 'AUTOMOVIL',
};

export default function RegisterVehicleWithOwner() {
  const [form, setForm] = useState(emptyForm);
  const [original, setOriginal] = useState(null);
  const [usuarioId, setUsuarioId] = useState(null);
  const [busy, setBusy] = useState(false);
  const [success, setSuccess] = useState('');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const [searchingEmail, setSearchingEmail] = useState(false);
  const [confirmUpdate, setConfirmUpdate] = useState(null);
  const debounceRef = useRef(null);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  const buscarUsuario = useCallback(async (correo) => {
    if (!correo || !correo.includes('@')) {
      setOriginal(null);
      setUsuarioId(null);
      return;
    }
    setSearchingEmail(true);
    try {
      const { data } = await api.get(`/usuarios/email/${encodeURIComponent(correo)}`);
      if (data) {
        setOriginal({
          codigoInstitucional: data.codigoInstitucional || '',
          nombreCompleto: data.nombreCompleto || '',
          documento: data.documento || '',
          telefono: data.telefono || '',
        });
        setUsuarioId(data.id);
        setForm((prev) => ({
          ...prev,
          correoInstitucional: correo,
          codigoInstitucional: data.codigoInstitucional || '',
          nombreCompleto: data.nombreCompleto || '',
          documento: data.documento || '',
          telefono: data.telefono || '',
        }));
      }
    } catch {
      setOriginal(null);
      setUsuarioId(null);
    } finally {
      setSearchingEmail(false);
    }
  }, []);

  useEffect(() => {
    if (debounceRef.current) clearTimeout(debounceRef.current);
    debounceRef.current = setTimeout(() => buscarUsuario(form.correoInstitucional), 500);
    return () => { if (debounceRef.current) clearTimeout(debounceRef.current); };
  }, [form.correoInstitucional, buscarUsuario]);

  const datosCambiaron = () => {
    if (!original) return false;
    return (
      form.codigoInstitucional !== original.codigoInstitucional ||
      form.nombreCompleto !== original.nombreCompleto ||
      form.documento !== original.documento ||
      form.telefono !== original.telefono
    );
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess('');

    if (usuarioId && datosCambiaron() && !confirmUpdate) {
      setConfirmUpdate({
        campos: [],
        mensaje: 'El propietario ya existe con datos diferentes. ¿Deseas actualizarlos?',
      });
      return;
    }

    setLoading(true);
    setBusy(true);

    try {
      let idFinal = usuarioId;

      if (usuarioId && datosCambiaron()) {
        await api.put(`/usuarios/${usuarioId}`, {
          codigoInstitucional: form.codigoInstitucional || null,
          nombreCompleto: form.nombreCompleto,
          documento: form.documento,
          correoInstitucional: form.correoInstitucional,
          telefono: form.telefono,
        });
      }

      if (!usuarioId) {
        const { data: userData } = await api.post('/usuarios', {
          codigoInstitucional: form.codigoInstitucional || null,
          nombreCompleto: form.nombreCompleto,
          documento: form.documento,
          correoInstitucional: form.correoInstitucional,
          telefono: form.telefono,
        });
        idFinal = userData.id;
      }

      const { data: vehicleData } = await api.post('/vehiculos', {
        placa: form.placa.toUpperCase(),
        marca: form.marca,
        modelo: form.modelo,
        color: form.color,
        tipo: form.tipo,
        usuarioId: idFinal,
      });

      const prop = vehicleData.propietario;
      setSuccess(
        `Registro completo. Vehículo ${vehicleData.placa} asociado a ${prop?.nombreCompleto || ''} (ID: ${prop?.id}).`
      );
      setForm(emptyForm);
      setOriginal(null);
      setUsuarioId(null);
      setConfirmUpdate(null);
    } catch (err) {
      const errData = err.response?.data;
      let msg = '';
      if (errData?.erroresCampo) {
        msg = Object.values(errData.erroresCampo).join(' | ');
      } else if (errData?.error) {
        msg = errData.error + (errData.detalle ? `: ${errData.detalle}` : '');
      } else {
        msg = 'Error al realizar el registro.';
      }
      setError(msg);
    } finally {
      setLoading(false);
      setBusy(false);
    }
  };

  return (
    <div className="container py-4">
      <div className="row justify-content-center">
        <div className="col-lg-8">
          <h3 className="mb-3">Registro de Vehículo con Propietario</h3>
          <p className="text-muted mb-4">
            Ingresa el correo del propietario. Si ya está registrado, los datos se autocompletarán.
          </p>

          {success && <div className="alert alert-success">{success}</div>}
          {error && <div className="alert alert-danger">{error}</div>}

          {confirmUpdate && (
            <div className="alert alert-warning d-flex justify-content-between align-items-center">
              <span>{confirmUpdate.mensaje}</span>
              <div className="d-flex gap-2 ms-3">
                <button className="btn btn-sm btn-warning" onClick={() => { setConfirmUpdate(null); handleSubmit({ preventDefault: () => {} }); }}>
                  Sí, actualizar
                </button>
                <button className="btn btn-sm btn-secondary" onClick={() => setConfirmUpdate(null)}>
                  Cancelar
                </button>
              </div>
            </div>
          )}

          <div className="card shadow-sm mb-4">
            <div className="card-header bg-primary text-white fw-bold">
              Datos del Propietario
            </div>
            <div className="card-body p-4">
              <form onSubmit={handleSubmit}>
                <div className="mb-3">
                  <label className="form-label">Correo Institucional</label>
                  <div className="input-group">
                    <input type="email" name="correoInstitucional" className="form-control"
                      value={form.correoInstitucional} onChange={handleChange}
                      placeholder="ejemplo@uptc.edu.co" required disabled={loading || !!usuarioId} />
                    {searchingEmail && <span className="input-group-text bg-light">Buscando...</span>}
                    {usuarioId && !searchingEmail && <span className="input-group-text bg-success text-white">Registrado</span>}
                  </div>
                </div>

                <div className="row">
                  <div className="col-md-6 mb-3">
                    <label className="form-label">Código Institucional</label>
                    <input type="text" name="codigoInstitucional" className="form-control"
                      value={form.codigoInstitucional} onChange={handleChange} disabled={loading}
                      placeholder="Opcional para docentes/funcionarios" />
                  </div>
                  <div className="col-md-6 mb-3">
                    <label className="form-label">Nombre Completo</label>
                    <input type="text" name="nombreCompleto" className="form-control"
                      value={form.nombreCompleto} onChange={handleChange} required disabled={loading} />
                  </div>
                </div>
                <div className="row">
                  <div className="col-md-6 mb-3">
                    <label className="form-label">Documento de Identidad</label>
                    <input type="text" name="documento" className="form-control"
                      value={form.documento} onChange={handleChange} required disabled={loading} />
                  </div>
                  <div className="col-md-6 mb-3">
                    <label className="form-label">Teléfono</label>
                    <input type="text" name="telefono" className="form-control"
                      value={form.telefono} onChange={handleChange} disabled={loading} />
                  </div>
                </div>

                <hr className="my-4" />
                <h5 className="mb-3">Datos del Vehículo</h5>

                <div className="row">
                  <div className="col-md-6 mb-3">
                    <label className="form-label">Placa</label>
                    <input type="text" name="placa" className="form-control text-uppercase"
                      value={form.placa} onChange={handleChange} required disabled={loading}
                      placeholder="Ej: ABC123" />
                  </div>
                  <div className="col-md-6 mb-3">
                    <label className="form-label">Tipo de Vehículo</label>
                    <select name="tipo" className="form-select" value={form.tipo}
                      onChange={handleChange} disabled={loading}>
                      <option value="AUTOMOVIL">Automóvil</option>
                      <option value="MOTOCICLETA">Motocicleta</option>
                      <option value="CAMIONETA">Camioneta</option>
                      <option value="BICICLETA">Bicicleta</option>
                    </select>
                  </div>
                </div>
                <div className="row">
                  <div className="col-md-4 mb-3">
                    <label className="form-label">Marca</label>
                    <input type="text" name="marca" className="form-control"
                      value={form.marca} onChange={handleChange} disabled={loading} />
                  </div>
                  <div className="col-md-4 mb-3">
                    <label className="form-label">Modelo</label>
                    <input type="text" name="modelo" className="form-control"
                      value={form.modelo} onChange={handleChange} disabled={loading} />
                  </div>
                  <div className="col-md-4 mb-3">
                    <label className="form-label">Color</label>
                    <input type="text" name="color" className="form-control"
                      value={form.color} onChange={handleChange} disabled={loading} />
                  </div>
                </div>

                <div className="d-flex gap-2 mt-4">
                  <button type="submit" className="btn btn-primary px-4" disabled={loading || !form.correoInstitucional}>
                    {loading ? 'Registrando...' : 'Registrar Vehículo y Propietario'}
                  </button>
                  <button type="button" className="btn btn-secondary px-3"
                    onClick={() => { setForm(emptyForm); setOriginal(null); setUsuarioId(null); setConfirmUpdate(null); }}
                    disabled={loading}>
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
