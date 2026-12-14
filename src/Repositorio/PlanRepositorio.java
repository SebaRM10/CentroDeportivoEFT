/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositorio;

import Modelo.PlanEntrenamiento;
import Modelo.PlanPersonalizado;
import Modelo.ValidacionException;
import Dao.PlanDAO;
import Dao.PlanDAOImpl;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class PlanRepositorio {
    private final PlanDAO planDAO;
    private final List<PlanEntrenamiento> listaPlanes;

    public PlanRepositorio() {
        this.planDAO = new PlanDAOImpl();
        this.listaPlanes = new ArrayList<>();
    }

    public void registrarPlan(PlanEntrenamiento plan) throws ValidacionException, SQLException {
        validarPlan(plan);
        planDAO.crear(plan);
        listaPlanes.add(plan);
    }

    public PlanEntrenamiento buscarPorId(int idPlan) throws SQLException {
        for (PlanEntrenamiento p : listaPlanes) {
            if (p.getIdPlan() == idPlan) {
                return p;
            }
        }
        return planDAO.buscarPorId(idPlan);
    }

    public List<PlanEntrenamiento> obtenerTodos() throws SQLException {
        listaPlanes.clear();
        listaPlanes.addAll(planDAO.listarTodos());
        return new ArrayList<>(listaPlanes);
    }

    public void actualizarPlan(PlanEntrenamiento plan) throws ValidacionException, SQLException {
        if (plan == null || plan.getIdPlan() <= 0) {
            throw new ValidacionException("Debe seleccionar un plan válido para actualizar.");
        }
        validarPlan(plan);
        planDAO.actualizar(plan);
        obtenerTodos();
    }

    public void eliminarPlan(int idPlan) throws ValidacionException, SQLException {
        if (idPlan <= 0) {
            throw new ValidacionException("Debe seleccionar un plan válido para eliminar.");
        }
        planDAO.eliminar(idPlan);
        listaPlanes.removeIf(p -> p.getIdPlan() == idPlan);
    }

    private void validarPlan(PlanEntrenamiento plan) throws ValidacionException {
        if (plan == null) {
            throw new ValidacionException("Los datos del plan no pueden estar vacíos.");
        }
        if (plan.getNombrePlan() == null || plan.getNombrePlan().trim().isEmpty()) {
            throw new ValidacionException("El nombre del plan es obligatorio.");
        }
        if (plan.getPrecioBase() <= 0) {
            throw new ValidacionException("El precio base debe ser mayor a 0.");
        }
        if (plan instanceof PlanPersonalizado) {
            PlanPersonalizado pp = (PlanPersonalizado) plan;
            if (pp.getSesionesEntrenador() <= 0) {
                throw new ValidacionException("Un plan personalizado debe incluir al menos 1 sesión con entrenador.");
            }
        }
    }
    
}
