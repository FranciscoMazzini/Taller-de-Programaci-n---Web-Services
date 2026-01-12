package datatypes;

import java.time.LocalDate;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTRegistro {
	private String nickname;
    private LocalDate fecha;
    private Float costo;
    private DTEdicionEvento edicion;
    private DTPatrocinio patrocinio;
    private String tipoRegistro;
    private Boolean asistencia;
    
    public DTRegistro() {
    	
    }
    

    public DTRegistro(String nickname, LocalDate fecha, Float costo, DTEdicionEvento edicion, DTPatrocinio patrocinio, String tipoRegistro, Boolean asistencia) {
    	this.nickname = nickname;
        this.fecha = fecha;
        this.costo = costo;
        this.edicion = edicion;
        this.patrocinio = patrocinio;
        this.tipoRegistro = tipoRegistro;
        this.asistencia = asistencia;
    }
    
    public String getNickname() {
    	return nickname;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    
    public String getTipoRegistro() {
        return tipoRegistro;
    }

    public Float getCosto() {
        return costo;
    }

    public DTEdicionEvento getEdicion() {
        return edicion;
    }
    
    public DTPatrocinio getPatrocinio() {
        return patrocinio;
    }
    
    public Boolean getAsistencia() {
    	return asistencia;
    }
    
    public void setNickname(String nickname) {
    	this.nickname = nickname;
    }
    
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setCosto(Float costo) {
        this.costo = costo;
    }

    public void setEdicion(DTEdicionEvento edicion) {
        this.edicion = edicion;
    }

    public void setPatrocinio(DTPatrocinio patrocinio) {
        this.patrocinio = patrocinio;
    }

    public void setTipoRegistro(String tipoRegistro) {
        this.tipoRegistro = tipoRegistro;
    }
    

    public String toString() {
        return edicion.getNombre();
    }
}