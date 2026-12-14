/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author lucas
 */
public class PlanPersonalizado extends PlanEntrenamiento {
    private int sesionesEntrenador;

    public PlanPersonalizado(int idPlan, String nombrePlan, double precioBase, boolean accesoPiscina, int sesionesEntrenador) {
        super(idPlan, nombrePlan, precioBase, accesoPiscina);
        this.sesionesEntrenador = sesionesEntrenador;
    }

    public int getSesionesEntrenador() { return sesionesEntrenador; }
    public void setSesionesEntrenador(int sesionesEntrenador) { this.sesionesEntrenador = sesionesEntrenador; }

    @Override
    public String getTipoPlan() {
        return "PERSONALIZADO";
    }

    @Override
    public double calcularMensualidadFinal() {
        return getPrecioBase() + (sesionesEntrenador * 3000.0);
    }
    
}
