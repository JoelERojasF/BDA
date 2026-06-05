/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package persistencia;

import dto.EditarAlumnoDTO;
import dto.GuardarAlumnoDTO;
import entidad.AlumnoEntidad;
import java.util.List;

/**
 *
 * @author le0jx
 */
public interface IAlumnoDAO {
    AlumnoEntidad guardarAlumno(GuardarAlumnoDTO registro) throws PersistenciaException;
    AlumnoEntidad editarAlumno(EditarAlumnoDTO registro) throws PersistenciaException;
    AlumnoEntidad eliminarAlumno(String id) throws PersistenciaException;
    AlumnoEntidad BuscarPorID(String id) throws PersistenciaException;
    List<AlumnoEntidad> listarAlumnos(String filtro) throws PersistenciaException;
}
