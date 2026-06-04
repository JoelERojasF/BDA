/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.ejemplounidad1;
import dto.GuardarAlumnoDTO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import persistencia.AlumnoDAO;
import persistencia.PersistenciaException;


/**
 *
 * @author le0jx
 */
public class EjemploUnidad1 {

    public static void main(String[] args) throws PersistenciaException {
        String URL = "jdbc:mysql://localhost:3306/unidad1";
        String USUARIO = "root";
        String PASSWORD = "RojF#2339";
        
        System.out.println("Intentando conectar al servidor MySQL...");
        try (Connection conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD)) {
            if (conexion != null) {
                System.out.println("✅ ¡Conexión EXITOSA!");
                System.out.println("Versión de MySQL detectada: " + conexion.getMetaData().getDatabaseProductVersion());
                System.out.println("Tu entorno de desarrollo está 100% listo.");
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al conectar a la base de datos.");
            System.out.println("Motivo del error: " + e.getMessage());
        }   
        persistencia.IConexionBD conexion = new persistencia.ConexionBD();
        AlumnoDAO alumnoDAO = new AlumnoDAO(conexion);
        alumnoDAO.guardarAlumno(new GuardarAlumnoDTO());
    }
}
