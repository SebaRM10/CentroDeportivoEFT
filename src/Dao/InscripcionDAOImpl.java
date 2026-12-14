/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Modelo.Inscripcion;
import Modelo.PlanEntrenamiento;
import Modelo.PlanEstandar;
import Modelo.PlanPersonalizado;
import Modelo.Socio;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class InscripcionDAOImpl implements InscripcionDAO {
    private static final String SELECT_BASE =
            "SELECT i.id_inscripcion, i.fecha_inicio, i.fecha_fin, i.monto_total, i.estado, " +
            "s.rut, s.nombre, s.apellido, s.telefono, s.correo, " +
            "p.id_plan, p.nombre_plan, p.tipo_plan, p.precio_base, p.acceso_piscina, p.sesiones_entrenador " +
            "FROM inscripcion i " +
            "INNER JOIN socio s ON i.rut_socio = s.rut " +
            "INNER JOIN plan p ON i.id_plan = p.id_plan ";

    @Override
    public void crear(Inscripcion inscripcion) throws SQLException {
        String sql = "INSERT INTO inscripcion (fecha_inicio, fecha_fin, monto_total, estado, rut_socio, id_plan) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDate(1, Date.valueOf(inscripcion.getFechaInicio()));
            ps.setDate(2, Date.valueOf(inscripcion.getFechaFin()));
            ps.setDouble(3, inscripcion.getMontoTotal());
            ps.setString(4, inscripcion.getEstado());
            ps.setString(5, inscripcion.getSocio().getRut());
            ps.setInt(6, inscripcion.getPlan().getIdPlan());

            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    inscripcion.setIdInscripcion(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public Inscripcion buscarPorId(int idInscripcion) throws SQLException {
        String sql = SELECT_BASE + "WHERE i.id_inscripcion = ?";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idInscripcion);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearInscripcion(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Inscripcion> listarTodas() throws SQLException {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY i.id_inscripcion DESC";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearInscripcion(rs));
            }
        }
        return lista;
    }

    @Override
    public List<Inscripcion> listarPorRutSocio(String rutSocio) throws SQLException {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE s.rut = ? ORDER BY i.id_inscripcion DESC";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rutSocio);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearInscripcion(rs));
                }
            }
        }
        return lista;
    }

    @Override
    public void actualizar(Inscripcion inscripcion) throws SQLException {
        String sql = "UPDATE inscripcion SET fecha_inicio = ?, fecha_fin = ?, monto_total = ?, estado = ?, rut_socio = ?, id_plan = ? WHERE id_inscripcion = ?";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(inscripcion.getFechaInicio()));
            ps.setDate(2, Date.valueOf(inscripcion.getFechaFin()));
            ps.setDouble(3, inscripcion.getMontoTotal());
            ps.setString(4, inscripcion.getEstado());
            ps.setString(5, inscripcion.getSocio().getRut());
            ps.setInt(6, inscripcion.getPlan().getIdPlan());
            ps.setInt(7, inscripcion.getIdInscripcion());

            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int idInscripcion) throws SQLException {
        String sql = "DELETE FROM inscripcion WHERE id_inscripcion = ?";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idInscripcion);
            ps.executeUpdate();
        }
    }

    private Inscripcion mapearInscripcion(ResultSet rs) throws SQLException {
        Socio socio = new Socio(
            rs.getString("rut"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getString("telefono"),
            rs.getString("correo")
        );

        int idPlan = rs.getInt("id_plan");
        String nombrePlan = rs.getString("nombre_plan");
        String tipoPlan = rs.getString("tipo_plan");
        double precioBase = rs.getDouble("precio_base");
        boolean piscina = rs.getBoolean("acceso_piscina");
        int sesiones = rs.getInt("sesiones_entrenador");

        PlanEntrenamiento plan = "PERSONALIZADO".equalsIgnoreCase(tipoPlan)
                ? new PlanPersonalizado(idPlan, nombrePlan, precioBase, piscina, sesiones)
                : new PlanEstandar(idPlan, nombrePlan, precioBase, piscina);

        return new Inscripcion(
            rs.getInt("id_inscripcion"),
            rs.getDate("fecha_inicio").toLocalDate(),
            rs.getDate("fecha_fin").toLocalDate(),
            rs.getDouble("monto_total"),
            rs.getString("estado"),
            socio,
            plan
        );
    }
    
}
