package datatypes;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTTipoRegistro {

    private String nombre;
    private String descripcion;
    private Float costo;
    private Integer cupo;
    private Integer registrosOcupados;
    
    public DTTipoRegistro() {
    	
    }

    public DTTipoRegistro(String nombre, String descripcion, Float costo, Integer cupo, Integer registrosOcupados) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.costo = costo;
        this.cupo = cupo;
        this.registrosOcupados = registrosOcupados;
    }

    public String getNombre() {
    	return nombre;
    }
    
    public String getDescripcion() {
    	return descripcion;
    }
    
    public Float getCosto() {
    	return costo;
    }
    
    public Integer getCupo() {
    	return cupo;
    }
    
    public String toString() {
        return this.getNombre(); 
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCosto(Float costo) {
        this.costo = costo;
    }

    public void setCupo(Integer cupo) {
        this.cupo = cupo;
    }
    
    public Integer getRegistrosOcupados() {
        return registrosOcupados;
    }

    public void setRegistrosOcupados(Integer registrosOcupados) {
        this.registrosOcupados = registrosOcupados;
    }


    public static DTTipoRegistro getNullInstance() {
        return new DTTipoRegistro("Seleccione un Tipo de Registro...", "", 0.0f, 0, 0);
    }
}
