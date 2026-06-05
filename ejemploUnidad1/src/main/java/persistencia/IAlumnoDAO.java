/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package persistencia;

import dto.EditarAlumnoDTO;
import dto.GuardarAlumnoDTO;
import entidad.Alumno;
import java.util.List;

/**
 *
 * @author le0jx
 */
public interface IAlumnoDAO {
    Alumno guardarAlumno(GuardarAlumnoDTO registro) throws PersistenciaException;
    Alumno editarAlumno(EditarAlumnoDTO registro) throws PersistenciaException;
    Alumno eliminarAlumno(String id) throws PersistenciaException;
    Alumno BuscarPorID(String id) throws PersistenciaException;
    List<Alumno> listarAlumnos(String filtro) throws PersistenciaException;
}
