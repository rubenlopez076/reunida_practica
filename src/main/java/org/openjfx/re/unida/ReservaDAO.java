package org.openjfx.re.unida;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

    public boolean insertar(Reserva r) {
        String sql = "INSERT INTO reservaciones (fecha, hora, duracion, sala, anfitrion, empresa, servicios, requerimentos, estado"
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) RETURNING id";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getFecha());
            ps.setString(2, r.getHora());
            ps.setString(3, r.getDuracion());
            ps.setString(4, r.getSala());
            ps.setString(5, r.getAnfitrion());
            ps.setString(6, r.getEmpresa());
            ps.setString(7, r.getServicios());
            ps.setString(8, r.getRequerimientos());
            ps.setString(9, r.getEstado());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                r.setId(rs.getInt("id")); //guarda el id generado por postgreSQL en el objeto de java
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;

    }

    public List<Reserva> obtenerTodas() {
        List<Reserva> lista = new ArrayList<>();
        String sql = "SELECT * FROM reservaciones ORDER BY id ASC";
        try (Connection conn = ConexionDB.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Reserva(
                        rs.getInt("id"),
                        rs.getString("fecha"),
                        rs.getString("hora"),
                        rs.getString("duracion"),
                        rs.getString("sala"),
                        rs.getString("anfitrion"),
                        rs.getString("empresa"),
                        rs.getString("servicios"),
                        rs.getString("requerimientos"),
                        rs.getString("estado")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean actualizarEstado(int id, String nuevoEstado) {
        String sql = "UPDATE reservaciones SET estado = ? WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoEstado);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM reservaciones WHERE id = ?";
        try (Connection conn = ConexionDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}


