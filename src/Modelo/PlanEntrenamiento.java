/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author lucas
 */
public abstract class PlanEntrenamiento implements Calculable {
    private int idPlan;
    private String nombrePlan;
    private double precioBase;
    private boolean accesoPiscina;

    public PlanEntrenamiento(int idPlan, String nombrePlan, double precioBase, boolean accesoPiscina) {
        this.idPlan = idPlan;
        this.nombrePlan = nombrePlan;
        this.precioBase = precioBase;
        this.accesoPiscina = accesoPiscina;
    }

    public abstract String getTipoPlan();

    @Override
    public double calcularMensualidadFinal(double porcentajeDescuento) {
        double total = calcularMensualidadFinal();
        if (porcentajeDescuento > 0 && porcentajeDescuento <= 100) {
            total = total - (total * (porcentajeDescuento / 100.0));
        }
        return total;
    }

    public int getIdPlan() { return idPlan; }
    public void setIdPlan(int idPlan) { this.idPlan = idPlan; }

    public String getNombrePlan() { return nombrePlan; }
    public void setNombrePlan(String nombrePlan) { this.nombrePlan = nombrePlan; }

    public double getPrecioBase() { return precioBase; }
    public void setPrecioBase(double precioBase) { this.precioBase = precioBase; }

    public boolean isAccesoPiscina() { return accesoPiscina; }
    public void setAccesoPiscina(boolean accesoPiscina) { this.accesoPiscina = accesoPiscina; }

    @Override
    public String toString() {
        return nombrePlan + " ($" + (int) calcularMensualidadFinal() + ")";
    }
    
}
