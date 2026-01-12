package datatypes;

import java.time.LocalDate;
import dominio.NivelDePatrocinio;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTPatrocinio {

    private String codigo;
    private String institucionNombre;
    private NivelDePatrocinio nivel;
    private float monto;
    private String tipoRegistroNombre;
    private int cantidadRegistros;
    private LocalDate fecha;
    private String fechaString;
    
    public DTPatrocinio() {
    	
    }

    public DTPatrocinio(String codigo, String institucionNombre, NivelDePatrocinio nivel, float monto, String tipoRegistroNombre, int cantidadRegistros, LocalDate fecha) {
        this.codigo = codigo;
        this.institucionNombre = institucionNombre;
        this.nivel = nivel;
        this.monto = monto;
        this.tipoRegistroNombre = tipoRegistroNombre;
        this.cantidadRegistros = cantidadRegistros;
        this.fecha = fecha;
        this.fechaString = fecha.toString();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getInstitucionNombre() {
        return institucionNombre;
    }

    public NivelDePatrocinio getNivel() {
        return nivel;
    }

    public float getMonto() {
        return monto;
    }

    public String getTipoRegistroNombre() {
        return tipoRegistroNombre;
    }

    public int getCantidadRegistros() {
        return cantidadRegistros;
    }

    public LocalDate getFecha() {
        return fecha;
    }
    
    public String getFechaString() {
    	return fechaString;
    }
    
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setInstitucionNombre(String institucionNombre) {
        this.institucionNombre = institucionNombre;
    }

    public void setNivel(NivelDePatrocinio nivel) {
        this.nivel = nivel;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    public void setTipoRegistroNombre(String tipoRegistroNombre) {
        this.tipoRegistroNombre = tipoRegistroNombre;
    }

    public void setCantidadRegistros(int cantidadRegistros) {
        this.cantidadRegistros = cantidadRegistros;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
        this.fechaString = fecha.toString();
    }

    @Override
    public String toString() {
        return codigo;
    }
    
    
    public static DTPatrocinio getNullInstance() {
    	return new DTPatrocinio("Seleccione un Patrocinio...", "", null, 0, "", 0, null);  
    }
    
    public static DTPatrocinio getNoHayInstance() {
    	return new DTPatrocinio("No hay patrocinios para la edición seleccionada.", "", null, 0, "", 0, null);
    }
}
    
