package datatypes;

import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)

public class DTAsistente extends DTUsuario {
    private String apellido;
    private LocalDate fechaNac;
    private String institucion;
    
    public DTAsistente() {
    	
    }

    public DTAsistente(String nickname, String nombre, String email, String imagenUrl, String password, String apellido, LocalDate fechaNac, String institucion) {
        super(nickname, nombre, email, imagenUrl, password);
        this.apellido = apellido;
        this.fechaNac = fechaNac;
        this.institucion = institucion;
    }

    public String getApellido() {
    	return apellido;
    }
    
    public LocalDate getFechaNac() {
    	return fechaNac;
    }
    
    public String getInstitucion() {
    	return institucion;
    }
    public void setApellido(String apellido) {
    	this.apellido = apellido;
    }
    
    public void setFechaNac(LocalDate fecha) {
    	fechaNac = fecha;
    }
    
    public void setInstitucion(String inst) {
    	institucion = inst;
    }
    @Override
    public String toString() {
        return this.getNickname();
    }
}