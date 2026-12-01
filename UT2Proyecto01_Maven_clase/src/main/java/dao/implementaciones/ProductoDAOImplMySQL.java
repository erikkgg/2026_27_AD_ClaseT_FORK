package dao.implementaciones;

import conexion.ConexionDB;
import dao.DAOException;
import dao.ProductoDAO;
import modelo.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAOImplMySQL implements ProductoDAO {

    private static final String SQL_INSERTAR = "INSERT INTO productos VALUES(?, ?)";

    private static final String SQL_LISTAR = "SELECT id_producto, precio FROM productos";

    private static final String SQL_ACTUALIZAR = "UPDATE productos SET precio = ? WHERE id_producto = ?";

    private static final String SQL_BORRAR = "DELETE FROM productos WHERE id_producto = ?";

    private static final String SQL_BUSCAR = "SELECT id_producto, precio FROM productos WHERE id_producto = ?";

    private final ConexionDB conexionDB;

    public ProductoDAOImplMySQL(ConexionDB conexionDB) {
        this.conexionDB = conexionDB;
    }

    @Override
    public void insertar(Producto producto) throws DAOException {
        try(Connection conn = conexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(SQL_INSERTAR)
        ) {
            ps.setInt(1, producto.getReferencia());
            ps.setDouble(2, producto.getPrecio());
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DAOException("Ya existe un producto con esa referencia: " + producto.getReferencia(), e);
        } catch (SQLException e) {
            throw new DAOException("Error en la insercion de producto " + producto.getReferencia(), e);
        }
    }

    @Override
    public List<Producto> listar() throws DAOException {
        List<Producto> productos = new ArrayList<>();
        try(Connection conn = conexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(SQL_LISTAR)
        ) {
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                productos.add(new Producto(rs.getInt("id_producto"),rs.getDouble("precio")));
            }

            return productos;
        } catch (SQLException e) {
            throw new DAOException("Error en la listacion de producto ", e);
        }
    }

    @Override
    public boolean actualizar(Producto producto) throws DAOException {
        try(Connection conn = conexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(SQL_ACTUALIZAR)
        ){
            ps.setInt(2,producto.getReferencia());
            ps.setDouble(1,producto.getPrecio());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DAOException("Error en la actualizacion de producto ", e);
        }
    }

    @Override
    public boolean borrar(int id) throws DAOException{
        try(Connection conn = conexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(SQL_BORRAR)
        ){
            ps.setInt(1,id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DAOException("Error en la eliminacion de producto ", e);
        }

    }

    @Override
    public Producto buscar(int id) throws DAOException {
        try(Connection conn = conexionDB.obtenerConexion();
            PreparedStatement ps = conn.prepareStatement(SQL_BUSCAR)
        ) {
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return new Producto(rs.getInt(1), rs.getDouble(2));
            }

        } catch (SQLException e) {
            throw new DAOException("Error en la listacion de producto ", e);
        }
        return null;
    }
}
