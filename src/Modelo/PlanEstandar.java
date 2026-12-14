/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author lucas
 */
public class PlanEstandar extends PlanEntrenamiento {
    public PlanEstandar(int idPlan, String nombrePlan, double precioBase, boolean accesoPiscina) {
        super(idPlan, nombrePlan, precioBase, accesoPiscina);
    }

    @Override
    public String getTipoPlan() {
        return "ESTANDAR";
    }

    @Override
    public double calcularMensualidadFinal() {
        double recargoPiscina = isAccesoPiscina() ? 5000.0 : 0.0;
        return getPrecioBase() + recargoPiscina;
    }
    
}
