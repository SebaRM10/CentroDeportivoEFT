/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.time.LocalDate;


public class Inscripcion {
    private int idInscripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double montoTotal;
    private String estado;
    private Socio socio;
    private PlanEntrenamiento plan;

    public Inscripcion(int idInscripcion, LocalDate fechaInicio, LocalDate fechaFin, double montoTotal, String estado, Socio socio, PlanEntrenamiento plan) {
        this.idInscripcion = idInscripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.montoTotal = montoTotal;
        this.estado = estado;
        this.socio = socio;
        this.plan = plan;
    }

    public int getIdInscripcion() { return idInscripcion; }
    public void setIdInscripcion(int idInscripcion) { this.idInscripcion = idInscripcion; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public double getMontoTotal() { return montoTotal; }
    public void setMontoTotal(double montoTotal) { this.montoTotal = montoTotal; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Socio getSocio() { return socio; }
    public void setSocio(Socio socio) { this.socio = socio; }

    public PlanEntrenamiento getPlan() { return plan; }
    public void setPlan(PlanEntrenamiento plan) { this.plan = plan; }
    
}
