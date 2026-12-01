package dao;


import modelo.Socio;

public interface SocioDAO {
    void insertar(Socio socio) throws DAOException;

    void actualizar(Socio socio) throws DAOException;

    boolean eliminar(int id) throws DAOException;

    Socio buscarPorId(int id) throws DAOException;
}
