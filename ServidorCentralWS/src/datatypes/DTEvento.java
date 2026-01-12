package datatypes;

import java.time.LocalDate;
import java.util.List;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTEvento {
    private String nombre;
    private String sigla;
    private String descripcion;
    private LocalDate fecha;
    private String imagenUrl;
    private List<DTCategoria> categorias;
    
    public DTEvento() {
    	
    }

    public DTEvento(String nombre, String sigla, String descripcion, LocalDate fecha, String imagenUrl, List<DTCategoria> categorias) {
        this.nombre = nombre;
        this.sigla = sigla;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.imagenUrl = imagenUrl;
        this.categorias = categorias;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public String getNombre() {
    	return nombre;
    }
    
    public String getSigla() {
    	return sigla;
    }
    
    public String getDescripcion() {
    	return descripcion;
    }
    
    public LocalDate getFecha() {
    	return fecha;
    }
    
    public List<DTCategoria> getCategorias() {
    	return categorias;
    }
    
    public void setImagenUrl(String url) {
        imagenUrl = url;
    }

    public void setNombre(String name) {
    	nombre = name;
    }
    
    public void setSigla(String sigl) {
    	sigla = sigl;
    }
    
    public void setDescripcion(String desc) {
    	descripcion = desc;
    }
    
    public void setFecha(LocalDate date) {
    	fecha = date;
    }
    
    public void setCategorias(List<DTCategoria> lista) {
    	categorias = lista;
    }

    public String toString() {
        return this.getNombre(); 
    }
   
    public static DTEvento getNullInstance() {
        return new DTEvento("Seleccione un Evento...", "", "", null, null, new java.util.ArrayList<>());
    }
    
    public static DTEvento getNoHayEv() {
    	return new DTEvento("No hay eventos disponibles.", "", "", null, null, new java.util.ArrayList<>());
    }
}


