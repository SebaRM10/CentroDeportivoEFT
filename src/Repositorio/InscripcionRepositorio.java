/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositorio;

import Modelo.Inscripcion;
import Modelo.ValidacionException;
import Dao.InscripcionDAO;
import Dao.InscripcionDAOImpl;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InscripcionRepositorio {
    private final InscripcionDAO inscripcionDAO;
    private final List<Inscripcion> listaInscripciones;

    public InscripcionRepositorio() {
        this.inscripcionDAO = new InscripcionDAOImpl();
        this.listaInscripciones = new ArrayList<>();
    }

    public void registrarInscripcion(Inscripcion inscripcion) throws ValidacionException, SQLException {
        validarInscripcion(inscripcion);
        inscripcionDAO.crear(inscripcion);
        listaInscripciones.add(0, inscripcion);
    }

    public Inscripcion buscarPorId(int idInscripcion) throws SQLException {
        for (Inscripcion i : listaInscripciones) {
            if (i.getIdInscripcion() == idInscripcion) {
                return i;
            }
        }
        return inscripcionDAO.buscarPorId(idInscripcion);
    }

    public List<Inscripcion> obtenerTodas() throws SQLException {
        listaInscripciones.clear();
        listaInscripciones.addAll(inscripcionDAO.listarTodas());
        return new ArrayList<>(listaInscripciones);
    }

    public List<Inscripcion> buscarPorRutSocio(String rutSocio) throws ValidacionException, SQLException {
        if (rutSocio == null || rutSocio.trim().isEmpty()) {
            throw new ValidacionException("Debe ingresar un RUT válido para filtrar.");
        }
        return inscripcionDAO.listarPorRutSocio(rutSocio.trim().toUpperCase());
    }

    public void actualizarInscripcion(Inscripcion inscripcion) throws ValidacionException, SQLException {
        if (inscripcion == null || inscripcion.getIdInscripcion() <= 0) {
            throw new ValidacionException("Debe seleccionar una inscripción válida para actualizar.");
        }
        validarInscripcion(inscripcion);
        inscripcionDAO.actualizar(inscripcion);
        obtenerTodas();
    }

    public void eliminarInscripcion(int idInscripcion) throws ValidacionException, SQLException {
        if (idInscripcion <= 0) {
            throw new ValidacionException("Debe seleccionar una inscripción válida para eliminar.");
        }
        inscripcionDAO.eliminar(idInscripcion);
        listaInscripciones.removeIf(i -> i.getIdInscripcion() == idInscripcion);
    }

    public double calcularIngresosActivos() throws SQLException {
        double total = 0.0;
        for (Inscripcion i : obtenerTodas()) {
            if ("ACTIVA".equalsIgnoreCase(i.getEstado())) {
                total += i.getMontoTotal();
            }
        }
        return total;
    }

    private void validarInscripcion(Inscripcion inscripcion) throws ValidacionException {
        if (inscripcion == null) {
            throw new ValidacionException("Los datos de la inscripción no pueden estar vacíos.");
        }
        if (inscripcion.getSocio() == null || inscripcion.getSocio().getRut() == null) {
            throw new ValidacionException("Debe seleccionar un socio válido.");
        }
        if (inscripcion.getPlan() == null || inscripcion.getPlan().getIdPlan() <= 0) {
            throw new ValidacionException("Debe seleccionar un plan de entrenamiento válido.");
        }
        if (inscripcion.getFechaInicio() == null || inscripcion.getFechaFin() == null) {
            throw new ValidacionException("Las fechas de inicio y término son obligatorias.");
        }
        if (!inscripcion.getFechaFin().isAfter(inscripcion.getFechaInicio())) {
            throw new ValidacionException("La fecha de término debe ser posterior a la fecha de inicio.");
        }
        if (inscripcion.getMontoTotal() <= 0) {
            throw new ValidacionException("El monto total debe ser mayor a 0.");
        }
    }
    
}
