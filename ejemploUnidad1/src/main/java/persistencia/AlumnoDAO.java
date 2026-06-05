/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import dto.EditarAlumnoDTO;
import dto.GuardarAlumnoDTO;
import entidad.AlumnoEntidad;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author le0jx
 */
public class AlumnoDAO implements IAlumnoDAO {
    
    private IConexionBD conexion;

    public AlumnoDAO(IConexionBD conexion) {
        this.conexion = conexion;
    }

    @Override
    public AlumnoEntidad guardarAlumno(GuardarAlumnoDTO registro) throws PersistenciaException {
       
        
        try (Connection conexion = this.conexion.crearConexion()) {
                String sentenciaSQL = """
                                       INSERT INTO alumnos (nombre, apellidoPaterno, apellidoMaterno) VALUES (?,?,?);
                                     """;

                PreparedStatement statement = conexion.prepareStatement(sentenciaSQL);

                statement.setString(1, "jose");
                statement.setString(2, "perez");
                statement.setString(3, "lopez");

                statement.executeUpdate();
                System.out.println("alumno registrado");
                return null;
            
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar a la base de datos.");
            System.out.println("Motivo del error: " + e.getMessage());
            throw new PersistenciaException(e.getMessage());
        }
    }

    @Override
    public AlumnoEntidad editarAlumno(EditarAlumnoDTO registro) throws PersistenciaException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public AlumnoEntidad BuscarPorID(String id) throws PersistenciaException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public AlumnoEntidad eliminarAlumno(String id) throws PersistenciaException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<AlumnoEntidad> listarAlumnos(String parametro) throws PersistenciaException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
