/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package negocio;

import dto.EditarAlumnoDTO;
import dto.GuardarAlumnoDTO;
import entidad.Alumno;
import java.util.List;
import persistencia.PersistenciaException;

/**
 *
 * @author le0jx
 */
public interface IAlumnoNegocio {
    Alumno guardarAlumno(GuardarAlumnoDTO registro) throws NegocioException;
    Alumno editarAlumno(EditarAlumnoDTO registro) throws NegocioException;
    Alumno eliminarAlumno(String id) throws NegocioException;
    Alumno BuscarPorID(String id) throws NegocioException;
    List<Alumno> listarAlumnos(String filtro) throws NegocioException;
}
