/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidad;

/**
 *
 * @author le0jx
 */
public class AlumnoEntidad {
    private String id;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private boolean esActivo;
    private boolean esEliminado;

    public AlumnoEntidad() {
    }

    public AlumnoEntidad(String id, String nombre, String apellidoPaterno, String apellidoMaterno, boolean esActivo, boolean esEliminado) {
        this.id = id;
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.esActivo = esActivo;
        this.esEliminado = esEliminado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public boolean isEsActivo() {
        return esActivo;
    }

    public void setEsActivo(boolean esActivo) {
        this.esActivo = esActivo;
    }

    public boolean isEsEliminado() {
        return esEliminado;
    }

    public void setEsEliminado(boolean esEliminado) {
        this.esEliminado = esEliminado;
    }

    public String getId() {
        return id;
    }
    
    
}
