/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Dao;

import java.sql.SQLException;
import java.util.List;
import Modelo.Inscripcion;


public interface InscripcionDAO {
    void crear(Inscripcion inscripcion) throws SQLException;
    Inscripcion buscarPorId(int idInscripcion) throws SQLException;
    List<Inscripcion> listarTodas() throws SQLException;
    List<Inscripcion> listarPorRutSocio(String rutSocio) throws SQLException;
    void actualizar(Inscripcion inscripcion) throws SQLException;
    void eliminar(int idInscripcion) throws SQLException;
    
}
