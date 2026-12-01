package dao.implementaciones;

import conexion.ConexionDB;
import dao.DAOException;
import dao.SocioDAO;
import modelo.Libro;
import modelo.Socio;

import java.sql.*;

public class SocioDAOImpl implements SocioDAO {
    private static final String SQL_INSERTAR = "INSERT INTO socios VALUES (?,?,?)";
    private static final String SQL_ACTUALIZAR = "UPDATE socios SET nombre = ?, email = ? WHERE id_socio = ?";
    private static final String SQL_ELIMINAR = "DELETE FROM socios WHERE id_socio = ?";
    private static final String SQL_BUSCAR = "SELECT * FROM socios WHERE id_socio = ?";

    private final ConexionDB conexionDB;

    public SocioDAOImpl(ConexionDB conexionDB) {
        this.conexionDB = conexionDB;
    }


    @Override
    public void insertar(Socio socio) throws DAOException {
        try(Connection con = conexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(SQL_INSERTAR))
        {
            ps.setString(2,socio.getNombre());
            ps.setString(3,socio.getEmail());
            ps.setInt(1,socio.getId());

            ps.executeUpdate();
        }catch (SQLIntegrityConstraintViolationException sicve){
            throw new DAOException("Ya existe un socio con el id: " + socio.getId());
        }catch(SQLException e) {
            throw new DAOException("No se pudo insertar", e);
        }
    }

    @Override
    public void actualizar(Socio socio) throws DAOException {
        try(Connection con = conexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR))
        {
            ps.setString(1,socio.getNombre());
            ps.setString(2,socio.getEmail());
            ps.setInt(3,socio.getId());

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DAOException("No se pudo actualizar", e);
        }
    }

    @Override
    public boolean eliminar(int id) throws DAOException {
        try(Connection con = conexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR))
        {
            ps.setInt(1,id);

            return ps.executeUpdate() > 0 ;
        } catch (SQLException e) {
            throw new DAOException("No se pudo eliminar", e);
        }
    }

    @Override
    public Socio buscarPorId(int id) throws DAOException {
        try(Connection con = conexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(SQL_BUSCAR))
        {
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Socio(rs.getInt("1"), rs.getString("2"), rs.getString("3"));
            }
            return null;
        } catch (SQLException e) {
            throw new DAOException("No se pudo buscar", e);
        }
    }
}
