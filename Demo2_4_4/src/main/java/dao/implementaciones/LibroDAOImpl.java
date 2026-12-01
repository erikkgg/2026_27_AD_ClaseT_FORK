package dao.implementaciones;

import conexion.ConexionDB;
import dao.DAOException;
import dao.LibroDAO;
import modelo.Libro;

import java.sql.*;

public class LibroDAOImpl implements LibroDAO {

    private static final String SQL_INSERTAR = "INSERT INTO libros VALUES (?,?,?)";
    private static final String SQL_ACTUALIZAR = "UPDATE libros SET anio = ?, titulo = ? WHERE isbn = ?";
    private static final String SQL_ELIMINAR = "DELETE FROM libros WHERE isbn = ?";
    private static final String SQL_BUSCAR = "SELECT * FROM libros WHERE isbn = ?";

    private final ConexionDB conexionDB;

    public LibroDAOImpl(ConexionDB conexionDB) {
        this.conexionDB = conexionDB;
    }

    @Override
    public void insertar(Libro libro) throws DAOException {
        try(Connection con = conexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(SQL_INSERTAR))
        {
            ps.setString(1,libro.getIsbn());
            ps.setString(2,libro.getTitulo());
            ps.setInt(3,libro.getAnio());

            ps.executeUpdate();
        }catch (SQLIntegrityConstraintViolationException sicve){
            throw new DAOException("Ya existe un libro con el ISBN: " + libro.getIsbn());
        }catch(SQLException e) {
            throw new DAOException("No se pudo insertar", e);
        }
    }

    @Override
    public void actualizar(Libro libro) throws DAOException {
        try(Connection con = conexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR))
        {
            ps.setString(3,libro.getIsbn());
            ps.setString(2,libro.getTitulo());
            ps.setInt(1,libro.getAnio());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DAOException("No se pudo actualizar", e);
        }
    }

    @Override
    public boolean eliminar(String isbn) throws DAOException {
        try(Connection con = conexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR))
        {
            ps.setString(1,isbn);

            return ps.executeUpdate() > 0 ;
        } catch (SQLException e) {
            throw new DAOException("No se pudo eliminar", e);
        }
    }

    @Override
    public Libro buscarPorIsbn(String isbn) throws DAOException {

        try(Connection con = conexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(SQL_BUSCAR))
        {
            ps.setString(1,isbn);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Libro(rs.getString("isbn"), rs.getInt("anio"), rs.getString("titulo"));
            }
            return null;
        } catch (SQLException e) {
            throw new DAOException("No se pudo buscar", e);
        }

    }
}
