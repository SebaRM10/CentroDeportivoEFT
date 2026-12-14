/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import java.sql.SQLException;
import java.util.List;
import Modelo.Socio;

public interface SocioDAO {
    void crear(Socio socio) throws SQLException;
    Socio buscarPorRut(String rut) throws SQLException;
    List<Socio> listarTodos() throws SQLException;
    void actualizar(Socio socio) throws SQLException;
    void eliminar(String rut) throws SQLException;
    
}
