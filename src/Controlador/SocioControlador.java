/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Socio;
import Modelo.ValidacionException;
import java.sql.SQLException;
import java.util.List;
import Repositorio.SocioRepositorio;


public class SocioControlador {
    private final SocioRepositorio socioRepositorio;

    public SocioControlador() {
        this.socioRepositorio = new SocioRepositorio();
    }

    public void guardarSocio(String rut, String nombre, String apellido, String telefono, String correo)
            throws ValidacionException, SQLException {
        Socio socio = new Socio(rut, nombre, apellido, telefono, correo);
        socioRepositorio.registrarSocio(socio);
    }

    public Socio buscarSocio(String rut) throws SQLException {
        return socioRepositorio.buscarPorRut(rut);
    }

    public List<Socio> listarSocios() throws SQLException {
        return socioRepositorio.obtenerTodos();
    }

    public void actualizarSocio(String rut, String nombre, String apellido, String telefono, String correo)
            throws ValidacionException, SQLException {
        Socio socio = new Socio(rut, nombre, apellido, telefono, correo);
        socioRepositorio.actualizarSocio(socio);
    }

    public void eliminarSocio(String rut) throws ValidacionException, SQLException {
        socioRepositorio.eliminarSocio(rut);
    }
    
}
