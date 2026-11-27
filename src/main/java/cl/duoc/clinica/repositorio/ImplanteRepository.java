package cl.duoc.clinica.repositorio;


import cl.duoc.clinica.conexion.ConexionSQL;
import cl.duoc.clinica.modelo.Implante;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class ImplanteRepository {

    public ObservableList<Implante> obtenerTodos() throws SQLException {
        ObservableList<Implante> listaImplantes = FXCollections.observableArrayList();
        String sql = "SELECT id, descripcion, sesiones, duracion, corona_porcelana FROM implante";
        try (Connection conexion = ConexionSQL.obtenerConexion();
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql);
             ) {
            while (resultado.next()) {
                Implante implante = new Implante(
                        resultado.getString("descripcion"),
                        resultado.getInt("sesiones"),
                        resultado.getInt("duracion"),
                        resultado.getBoolean("corona_porcelana")
                );
                implante.setId(resultado.getInt("id"));
                listaImplantes.add(implante);
            }
        }
        return listaImplantes;
    }

    public void agregar(Implante implante) throws SQLException {
        String sql = "INSERT INTO implante (descripcion, sesiones, duracion, corona_porcelana) " + "VALUES (?,?,?,?)";
        try (Connection conexion = ConexionSQL.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
             ) {
            sentencia.setString(1, implante.getDescripcion());
            sentencia.setInt(2, implante.getSesiones());
            sentencia.setInt(3, implante.getDuracion());
            sentencia.setBoolean(4, implante.isCoronaPorcelana());
            sentencia.executeUpdate();
            try (ResultSet claves = sentencia.getGeneratedKeys()) {
                if (claves.next()) {
                    implante.setId(claves.getInt(1));
                }
            }
        }
    }

    public void actualizar(Implante implante) throws SQLException {
        String sql = "UPDATE implante SET descripcion=?, sesiones =?, duracion=?, corona_porcelana=? WHERE id=?";
        try (Connection conexion = ConexionSQL.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ) {
            sentencia.setString(1, implante.getDescripcion());
            sentencia.setInt(2, implante.getSesiones());
            sentencia.setInt(3, implante.getDuracion());
            sentencia.setBoolean(4, implante.isCoronaPorcelana());
            sentencia.setInt(5, implante.getId());
            sentencia.executeUpdate();
        }
    }

    public void eliminar (int id) throws SQLException {
        String sql = "DELETE FROM implante WHERE id=?";
        try (Connection conexion = ConexionSQL.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ) {
            sentencia.setInt(1, id);
            sentencia.executeUpdate();
        }
    }
}