package datatypes;

import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashSet;

import dominio.EstadoEdicion;

import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)

public class DTEdicionEvento {
    private String nombre;
    private String sigla;
    private LocalDate fechaAlta;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String ciudad;
    private String pais;
    private String organizador;             
    private List<DTTipoRegistro> tiposRegistro;
    private Set<DTPatrocinio> patrocinios;
    private EstadoEdicion estado;
    private String imagenUrl;
    private String videoUrl;
    
    public DTEdicionEvento() {
    	
    }

    public DTEdicionEvento(String nombre, String sigla, LocalDate fechaAlta, LocalDate fechaInicio, LocalDate fechaFin, String ciudad, String pais, String organizador, List<DTTipoRegistro> tiposRegistro, Set<DTPatrocinio> patrocinios, String imagenUrl, EstadoEdicion estado, String videoUrl) {
        this.nombre = nombre;
        this.sigla = sigla;
        this.fechaAlta = fechaAlta;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.ciudad = ciudad;
        this.pais = pais;
        this.organizador = organizador;
        this.tiposRegistro = tiposRegistro;
        this.patrocinios = patrocinios;
        this.imagenUrl = imagenUrl;
        this.estado = estado;
        this.videoUrl = videoUrl;
    }
    
    public String getVideoUrl() {
	    return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
	  this.videoUrl = videoUrl;
    }
  
    public String getNombre() {
    	return nombre;
    }
    
    public String getImagenUrl() {
    	return imagenUrl;
    }
    
    public String getSigla() {
    	return sigla;
    }
    
    public LocalDate getFechaAlta() {
    	return fechaAlta;
    }
    
    public LocalDate getFechaInicio() {
    	return fechaInicio;
    }
    
    public LocalDate getFechaFin() {
    	return fechaFin;
    }
    
    public String getCiudad() {
    	return ciudad;
    }
    
    public String getPais() {
    	return pais;
    }
    
    public String getOrganizador() { 
    	return organizador; 
    }
    
    public List<DTTipoRegistro> getTiposRegistro() { 
    	return tiposRegistro; 
    }
    
    public Set<DTPatrocinio> getPatrocinios() { 
    	return patrocinios; 
    }

    public String toString() {
        return this.getNombre();
    }
    
    public EstadoEdicion getEstado() {
        return estado;
      }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public void setOrganizador(String organizador) {
        this.organizador = organizador;
    }

    public void setTiposRegistro(List<DTTipoRegistro> tiposRegistro) {
        this.tiposRegistro = tiposRegistro;
    }

    public void setPatrocinios(Set<DTPatrocinio> patrocinios) {
        this.patrocinios = patrocinios;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public void setEstado(EstadoEdicion estado) {
        this.estado = estado;
    }

    
    public static DTEdicionEvento getNoEdicionesInstance() {
        return new DTEdicionEvento("No hay ediciones", "", null, null, null, "", "", "", null, null, "", null, "");
    }

    public static DTEdicionEvento getNullInstance() {
        return new DTEdicionEvento("Seleccione una Edición...", "", null, null, null, "", "", "", new ArrayList<>(), new HashSet<>(), "", null, "");
    }
}