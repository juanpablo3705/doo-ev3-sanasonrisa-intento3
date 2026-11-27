package cl.duoc.clinica.repositorio;

import cl.duoc.clinica.conexion.ConexionSQL;
import cl.duoc.clinica.modelo.Ortodoncia;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class OrtodonciaRepository {

    public ObservableList<Ortodoncia> obtenerTodos() throws SQLException {
        ObservableList<Ortodoncia> listaOrtodoncias = FXCollections.observableArrayList();
        String sql = "SELECT id, descripcion, sesiones, duracion, tipo_brackets, plan_dental_previo, financiamiento_activo FROM ortodoncia";
        try (Connection conexion = ConexionSQL.obtenerConexion();
             Statement sentencia = conexion.createStatement();
             ResultSet resultado = sentencia.executeQuery(sql);
        ) {
            while (resultado.next()) {
                Ortodoncia ortodoncia = new Ortodoncia(
                        resultado.getString("descripcion"),
                        resultado.getInt("sesiones"),
                        resultado.getInt("duracion"),
                        resultado.getString("tipo_brackets"),
                        resultado.getBoolean("plan_dental_previo"),
                        resultado.getBoolean("financiamiento_activo")
                        );
                ortodoncia.setId(resultado.getInt("id"));
                listaOrtodoncias.add(ortodoncia);
            }
        }
        return listaOrtodoncias;
    }

    public void agregar(Ortodoncia ortodoncia) throws SQLException {
        String sql = "INSERT INTO ortodoncia (descripcion, sesiones, duracion, tipo_brackets, plan_dental_previo, financiamiento_activo) " + "VALUES (?,?,?,?,?,?)";
        try (Connection conexion = ConexionSQL.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        ) {
            sentencia.setString(1, ortodoncia.getDescripcion());
            sentencia.setInt(2, ortodoncia.getSesiones());
            sentencia.setInt(3, ortodoncia.getDuracion());
            sentencia.setString(4, ortodoncia.getTipoBrackets());
            sentencia.setBoolean(5, ortodoncia.isPlanDentalPrevio());
            sentencia.setBoolean(6, ortodoncia.tieneFinanciamientoActivo());
            sentencia.executeUpdate();
            try (ResultSet claves = sentencia.getGeneratedKeys()) {
                if (claves.next()) {
                    ortodoncia.setId(claves.getInt(1));
                }
            }
        }
    }

    public void actualizar(Ortodoncia ortodoncia) throws SQLException {
        String sql = "UPDATE ortodoncia SET descripcion=?, sesiones =?, duracion=?, tipo_brackets=?, plan_dental_previo=?, financiamiento_activo=? WHERE id=?";
        try (Connection conexion = ConexionSQL.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
        ) {
            sentencia.setString(1, ortodoncia.getDescripcion());
            sentencia.setInt(2, ortodoncia.getSesiones());
            sentencia.setInt(3, ortodoncia.getDuracion());
            sentencia.setString(4, ortodoncia.getTipoBrackets());
            sentencia.setBoolean(5, ortodoncia.isPlanDentalPrevio());
            sentencia.setBoolean(6, ortodoncia.tieneFinanciamientoActivo());
            sentencia.setInt(7, ortodoncia.getId());
            sentencia.executeUpdate();
        }
    }

    public void eliminar (int id) throws SQLException {
        String sql = "DELETE FROM ortodoncia WHERE id=?";
        try (Connection conexion = ConexionSQL.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
        ) {
            sentencia.setInt(1, id);
            sentencia.executeUpdate();
        }
    }
}