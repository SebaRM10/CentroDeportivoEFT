/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Modelo.Socio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SocioDAOImpl implements SocioDAO {
    @Override
    public void crear(Socio socio) throws SQLException {
        String sql = "INSERT INTO socio (rut, nombre, apellido, telefono, correo) VALUES (?, ?, ?, ?, ?)";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, socio.getRut());
            ps.setString(2, socio.getNombre());
            ps.setString(3, socio.getApellido());
            ps.setString(4, socio.getTelefono());
            ps.setString(5, socio.getCorreo());
            ps.executeUpdate();
        }
    }

    @Override
    public Socio buscarPorRut(String rut) throws SQLException {
        String sql = "SELECT rut, nombre, apellido, telefono, correo FROM socio WHERE rut = ?";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearSocio(rs);
                }
            }
        }
        return null;
    }

    @Override
    public List<Socio> listarTodos() throws SQLException {
        List<Socio> lista = new ArrayList<>();
        String sql = "SELECT rut, nombre, apellido, telefono, correo FROM socio ORDER BY apellido, nombre";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearSocio(rs));
            }
        }
        return lista;
    }

    @Override
    public void actualizar(Socio socio) throws SQLException {
        String sql = "UPDATE socio SET nombre = ?, apellido = ?, telefono = ?, correo = ? WHERE rut = ?";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, socio.getNombre());
            ps.setString(2, socio.getApellido());
            ps.setString(3, socio.getTelefono());
            ps.setString(4, socio.getCorreo());
            ps.setString(5, socio.getRut());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String rut) throws SQLException {
        String sql = "DELETE FROM socio WHERE rut = ?";
        Connection conn = ConexionDB.getInstancia().getConnection();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rut);
            ps.executeUpdate();
        }
    }

    private Socio mapearSocio(ResultSet rs) throws SQLException {
        return new Socio(
            rs.getString("rut"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getString("telefono"),
            rs.getString("correo")
        );
    }
    
}
