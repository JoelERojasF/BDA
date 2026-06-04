/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import dto.GuardarAlumnoDTO;
import entidad.Alumno;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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
    public Alumno guardarAlumno(GuardarAlumnoDTO registro) throws PersistenciaException {
       
        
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
    
}
