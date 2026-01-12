package datatypes;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTInstitucion {
    private String nombre;
    private String descripcion;
    private String sitioWeb;
    
    public DTInstitucion() {
    	
    }
    
    public DTInstitucion(String nombre, String descripcion, String sitioWeb) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.sitioWeb = sitioWeb;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public String getSitioWeb() {
        return sitioWeb;
    }
    
    public String toString() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setSitioWeb(String sitioWeb) {
        this.sitioWeb = sitioWeb;
    }


    public static DTInstitucion getNullInstance() {
        return new DTInstitucion("Ninguna", "", "");
    }
    
    public static DTInstitucion getSeleccioneInstance() {
    	return new DTInstitucion("Seleccione una Institución...", "", "");
    }
}