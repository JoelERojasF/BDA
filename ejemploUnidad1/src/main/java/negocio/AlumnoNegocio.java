/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negocio;

import dto.EditarAlumnoDTO;
import dto.GuardarAlumnoDTO;
import entidad.Alumno;
import java.util.List;
import persistencia.IAlumnoDAO;
import persistencia.PersistenciaException;

/**
 *
 * @author le0jx
 */
public class AlumnoNegocio implements IAlumnoNegocio{

    private IAlumnoDAO alumnoDAO;

    public AlumnoNegocio(IAlumnoDAO alumnoDAO) {
        this.alumnoDAO = alumnoDAO;
    }
    

    @Override
    public Alumno guardarAlumno(GuardarAlumnoDTO registro) throws NegocioException {
        try{
            this.reglasNegocioAlumno();
            Alumno alumnoGuardado = this.alumnoDAO.guardarAlumno(registro);
            return alumnoGuardado;
        } catch(PersistenciaException ex){
        System.getLogger(AlumnoNegocio.class.getName()).log(System.Logger.Level.ALL, ex);
        throw new NegocioException(ex.getMessage());
        }
    }
    
    private void reglasNegocioAlumno(){
        //validaciones y crea una negocioException
    }

    @Override
    public Alumno editarAlumno(EditarAlumnoDTO registro) throws NegocioException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Alumno eliminarAlumno(String id) throws NegocioException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Alumno BuscarPorID(String id) throws NegocioException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Alumno> listarAlumnos(String filtro) throws NegocioException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
