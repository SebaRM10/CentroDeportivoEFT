/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.Inscripcion;
import Modelo.PlanEntrenamiento;
import Modelo.Socio;
import Modelo.ValidacionException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import Repositorio.InscripcionRepositorio;


public class InscripcionControlador {
    private final InscripcionRepositorio inscripcionRepositorio;

    public InscripcionControlador() {
        this.inscripcionRepositorio = new InscripcionRepositorio();
    }

    public void registrarInscripcion(Socio socio, PlanEntrenamiento plan, String fechaInicioStr, String fechaFinStr, String estado)
            throws ValidacionException, SQLException {
        if (plan == null) {
            throw new ValidacionException("Debe seleccionar un plan de entrenamiento válido.");
        }
        LocalDate fechaInicio = parsearFecha(fechaInicioStr, "fecha de inicio");
        LocalDate fechaFin = parsearFecha(fechaFinStr, "fecha de término");
        double montoTotal = plan.calcularMensualidadFinal();

        Inscripcion inscripcion = new Inscripcion(0, fechaInicio, fechaFin, montoTotal, estado, socio, plan);
        inscripcionRepositorio.registrarInscripcion(inscripcion);
    }

    public List<Inscripcion> listarInscripciones() throws SQLException {
        return inscripcionRepositorio.obtenerTodas();
    }

    public List<Inscripcion> filtrarPorRutSocio(String rutSocio) throws ValidacionException, SQLException {
        return inscripcionRepositorio.buscarPorRutSocio(rutSocio);
    }

    public void actualizarInscripcion(int idInscripcion, Socio socio, PlanEntrenamiento plan, String fechaInicioStr, String fechaFinStr, String estado)
            throws ValidacionException, SQLException {
        if (plan == null) {
            throw new ValidacionException("Debe seleccionar un plan de entrenamiento válido.");
        }
        LocalDate fechaInicio = parsearFecha(fechaInicioStr, "fecha de inicio");
        LocalDate fechaFin = parsearFecha(fechaFinStr, "fecha de término");
        double montoTotal = plan.calcularMensualidadFinal();

        Inscripcion inscripcion = new Inscripcion(idInscripcion, fechaInicio, fechaFin, montoTotal, estado, socio, plan);
        inscripcionRepositorio.actualizarInscripcion(inscripcion);
    }

    public void eliminarInscripcion(int idInscripcion) throws ValidacionException, SQLException {
        inscripcionRepositorio.eliminarInscripcion(idInscripcion);
    }

    public double obtenerTotalIngresosActivos() throws SQLException {
        return inscripcionRepositorio.calcularIngresosActivos();
    }

    private LocalDate parsearFecha(String fechaStr, String nombreCampo) throws ValidacionException {
        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            throw new ValidacionException("La " + nombreCampo + " es obligatoria (formato AAAA-MM-DD).");
        }
        try {
            return LocalDate.parse(fechaStr.trim());
        } catch (DateTimeParseException e) {
            throw new ValidacionException("Formato inválido en " + nombreCampo + ". Use AAAA-MM-DD (ej. 2026-12-15).");
        }
    }
    
}
