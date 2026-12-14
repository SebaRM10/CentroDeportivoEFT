/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Modelo.PlanEntrenamiento;
import Modelo.PlanEstandar;
import Modelo.PlanPersonalizado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class PlanDAOImpl implements PlanDAO {
    @Override
    public void crear(PlanEntrenamiento plan) throws SQLException {
        String sql = "INSERT INTO plan (nombre_plan, tipo_plan, precio_base, acceso_piscina, sesiones_entrenador) VALUES (?, ?, ?, ?, ?)";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, plan.getNombrePlan());
            ps.setString(2, plan.getTipoPlan());
            ps.setDouble(3, plan.getPrecioBase());
            ps.setBoolean(4, plan.isAccesoPiscina());

            int sesiones = (plan instanceof PlanPersonalizado)
                    ? ((PlanPersonalizado) plan).getSesionesEntrenador()
                    : 0;
            ps.setInt(5, sesiones);

            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    plan.setIdPlan(rs.getInt(1));
                }
            }
        }
    }

    @Override
    public PlanEntrenamiento buscarPorId(int idPlan) throws SQLException {
        String sql = "SELECT id_plan, nombre_plan, tipo_plan, precio_base, acceso_piscina, sesiones_entrenador FROM plan WHERE id_plan = ?";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPlan);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearPlan(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<PlanEntrenamiento> listarTodos() throws SQLException {
        List<PlanEntrenamiento> lista = new ArrayList<>();
        String sql = "SELECT id_plan, nombre_plan, tipo_plan, precio_base, acceso_piscina, sesiones_entrenador FROM plan ORDER BY id_plan";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearPlan(rs));
            }
        }
        return lista;
    }

    @Override
    public void actualizar(PlanEntrenamiento plan) throws SQLException {
        String sql = "UPDATE plan SET nombre_plan = ?, tipo_plan = ?, precio_base = ?, acceso_piscina = ?, sesiones_entrenador = ? WHERE id_plan = ?";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, plan.getNombrePlan());
            ps.setString(2, plan.getTipoPlan());
            ps.setDouble(3, plan.getPrecioBase());
            ps.setBoolean(4, plan.isAccesoPiscina());

            int sesiones = (plan instanceof PlanPersonalizado)
                    ? ((PlanPersonalizado) plan).getSesionesEntrenador()
                    : 0;
            ps.setInt(5, sesiones);
            ps.setInt(6, plan.getIdPlan());

            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int idPlan) throws SQLException {
        String sql = "DELETE FROM plan WHERE id_plan = ?";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPlan);
            ps.executeUpdate();
        }
    }

    private PlanEntrenamiento mapearPlan(ResultSet rs) throws SQLException {
        int id = rs.getInt("id_plan");
        String nombre = rs.getString("nombre_plan");
        String tipo = rs.getString("tipo_plan");
        double precioBase = rs.getDouble("precio_base");
        boolean piscina = rs.getBoolean("acceso_piscina");
        int sesiones = rs.getInt("sesiones_entrenador");

        if ("PERSONALIZADO".equalsIgnoreCase(tipo)) {
            return new PlanPersonalizado(id, nombre, precioBase, piscina, sesiones);
        } else {
            return new PlanEstandar(id, nombre, precioBase, piscina);
        }
    }
    
}
