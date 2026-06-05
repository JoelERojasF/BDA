/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package negocio;

import dto.EditarAlumnoDTO;
import dto.GuardarAlumnoDTO;
import entidad.AlumnoEntidad;
import java.util.List;
import persistencia.PersistenciaException;

/**
 *
 * @author le0jx
 */
public interface IAlumnoNegocio {
    AlumnoEntidad guardarAlumno(GuardarAlumnoDTO registro) throws NegocioException;
    AlumnoEntidad editarAlumno(EditarAlumnoDTO registro) throws NegocioException;
    AlumnoEntidad eliminarAlumno(String id) throws NegocioException;
    AlumnoEntidad BuscarPorID(String id) throws NegocioException;
    List<AlumnoEntidad> listarAlumnos(String filtro) throws NegocioException;
}
