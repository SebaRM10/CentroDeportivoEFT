/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.PlanEntrenamiento;
import Modelo.PlanEstandar;
import Modelo.PlanPersonalizado;
import Modelo.ValidacionException;
import java.sql.SQLException;
import java.util.List;
import Repositorio.PlanRepositorio;


public class PlanControlador {
    private final PlanRepositorio planRepositorio;

    public PlanControlador() {
        this.planRepositorio = new PlanRepositorio();
    }

    public void guardarPlan(String nombrePlan, String tipoPlan, double precioBase, boolean accesoPiscina, int sesionesEntrenador)
            throws ValidacionException, SQLException {
        PlanEntrenamiento plan = construirPlan(0, nombrePlan, tipoPlan, precioBase, accesoPiscina, sesionesEntrenador);
        planRepositorio.registrarPlan(plan);
    }

    public PlanEntrenamiento buscarPlan(int idPlan) throws SQLException {
        return planRepositorio.buscarPorId(idPlan);
    }

    public List<PlanEntrenamiento> listarPlanes() throws SQLException {
        return planRepositorio.obtenerTodos();
    }

    public void actualizarPlan(int idPlan, String nombrePlan, String tipoPlan, double precioBase, boolean accesoPiscina, int sesionesEntrenador)
            throws ValidacionException, SQLException {
        PlanEntrenamiento plan = construirPlan(idPlan, nombrePlan, tipoPlan, precioBase, accesoPiscina, sesionesEntrenador);
        planRepositorio.actualizarPlan(plan);
    }

    public void eliminarPlan(int idPlan) throws ValidacionException, SQLException {
        planRepositorio.eliminarPlan(idPlan);
    }

    private PlanEntrenamiento construirPlan(int idPlan, String nombrePlan, String tipoPlan, double precioBase, boolean accesoPiscina, int sesionesEntrenador) {
        if ("PERSONALIZADO".equalsIgnoreCase(tipoPlan)) {
            return new PlanPersonalizado(idPlan, nombrePlan, precioBase, accesoPiscina, sesionesEntrenador);
        }
        return new PlanEstandar(idPlan, nombrePlan, precioBase, accesoPiscina);
    }
    
}
