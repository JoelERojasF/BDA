/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negocio;

import dto.EditarAlumnoDTO;
import dto.GuardarAlumnoDTO;
import entidad.AlumnoEntidad;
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
    public AlumnoEntidad guardarAlumno(GuardarAlumnoDTO registro) throws NegocioException {
        try{
            this.reglasNegocioAlumno();
            AlumnoEntidad alumnoGuardado = this.alumnoDAO.guardarAlumno(registro);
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
    public AlumnoEntidad editarAlumno(EditarAlumnoDTO registro) throws NegocioException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public AlumnoEntidad eliminarAlumno(String id) throws NegocioException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public AlumnoEntidad BuscarPorID(String id) throws NegocioException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<AlumnoEntidad> listarAlumnos(String filtro) throws NegocioException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
