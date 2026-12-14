/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import java.sql.SQLException;
import java.util.List;
import Modelo.PlanEntrenamiento;


public interface PlanDAO {
    void crear(PlanEntrenamiento plan) throws SQLException;
    PlanEntrenamiento buscarPorId(int idPlan) throws SQLException;
    List<PlanEntrenamiento> listarTodos() throws SQLException;
    void actualizar(PlanEntrenamiento plan) throws SQLException;
    void eliminar(int idPlan) throws SQLException;
    
}
