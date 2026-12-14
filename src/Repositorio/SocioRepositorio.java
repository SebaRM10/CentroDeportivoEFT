/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositorio;

import Modelo.Socio;
import Modelo.ValidacionException;
import Dao.SocioDAO;
import Dao.SocioDAOImpl;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class SocioRepositorio {
    private final SocioDAO socioDAO;
    private final Map<String, Socio> cacheSocios;

    public SocioRepositorio() {
        this.socioDAO = new SocioDAOImpl();
        this.cacheSocios = new HashMap<>();
    }

    public void registrarSocio(Socio socio) throws ValidacionException, SQLException {
        validarSocio(socio);
        String rutNormalizado = socio.getRut().trim().toUpperCase();
        socio.setRut(rutNormalizado);

        if (buscarPorRut(rutNormalizado) != null) {
            throw new ValidacionException("Ya existe un socio registrado con el RUT: " + rutNormalizado);
        }

        socioDAO.crear(socio);
        cacheSocios.put(rutNormalizado, socio);
    }

    public Socio buscarPorRut(String rut) throws SQLException {
        if (rut == null || rut.trim().isEmpty()) {
            return null;
        }
        String rutNormalizado = rut.trim().toUpperCase();
        if (cacheSocios.containsKey(rutNormalizado)) {
            return cacheSocios.get(rutNormalizado);
        }
        Socio socio = socioDAO.buscarPorRut(rutNormalizado);
        if (socio != null) {
            cacheSocios.put(rutNormalizado, socio);
        }
        return socio;
    }

    public List<Socio> obtenerTodos() throws SQLException {
        List<Socio> lista = socioDAO.listarTodos();
        cacheSocios.clear();
        for (Socio s : lista) {
            cacheSocios.put(s.getRut(), s);
        }
        return new ArrayList<>(lista);
    }

    public void actualizarSocio(Socio socio) throws ValidacionException, SQLException {
        validarSocio(socio);
        String rutNormalizado = socio.getRut().trim().toUpperCase();
        socio.setRut(rutNormalizado);

        if (buscarPorRut(rutNormalizado) == null) {
            throw new ValidacionException("No se encontró el socio con RUT: " + rutNormalizado);
        }

        socioDAO.actualizar(socio);
        cacheSocios.put(rutNormalizado, socio);
    }

    public void eliminarSocio(String rut) throws ValidacionException, SQLException {
        if (rut == null || rut.trim().isEmpty()) {
            throw new ValidacionException("Debe ingresar un RUT válido para eliminar.");
        }
        String rutNormalizado = rut.trim().toUpperCase();
        socioDAO.eliminar(rutNormalizado);
        cacheSocios.remove(rutNormalizado);
    }

    private void validarSocio(Socio socio) throws ValidacionException {
        if (socio == null) {
            throw new ValidacionException("Los datos del socio no pueden estar vacíos.");
        }
        if (socio.getRut() == null || socio.getRut().trim().isEmpty()) {
            throw new ValidacionException("El RUT del socio es obligatorio.");
        }
        if (socio.getNombre() == null || socio.getNombre().trim().isEmpty()) {
            throw new ValidacionException("El nombre del socio es obligatorio.");
        }
        if (socio.getApellido() == null || socio.getApellido().trim().isEmpty()) {
            throw new ValidacionException("El apellido del socio es obligatorio.");
        }
    }
    
}
