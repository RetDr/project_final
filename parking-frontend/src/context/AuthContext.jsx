import { createContext, useContext, useState } from 'react';

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [portero, setPortero] = useState(() => {
    const saved = localStorage.getItem('portero');
    return saved ? JSON.parse(saved) : null;
  });

  const login = (data) => {
    localStorage.setItem('token', data.token);
    localStorage.setItem('portero', JSON.stringify({ nombre: data.nombre, correo: data.correo, rol: data.rol }));
    setPortero({ nombre: data.nombre, correo: data.correo, rol: data.rol });
  };

  const logout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('portero');
    setPortero(null);
  };

  return (
    <AuthContext.Provider value={{ portero, login, logout }}>
      {children}
    </AuthContext.Provider>
  );
}

export const useAuth = () => useContext(AuthContext);
