package datatypes;

import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTItemBusqueda {
    private String nombre;
    private String descripcion;
    private String imagenUrl;
    private String link;
    private List<DTCategoria> categorias;
    private String tipo;
    private String fecha;

    public DTItemBusqueda() {
    }

    public DTItemBusqueda(String nombre, String descripcion, String imagenUrl, String link, List<DTCategoria> categorias, String tipo,String fecha) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.imagenUrl = imagenUrl;
        this.link = link;
        this.categorias = categorias;
        this.tipo = tipo;
        this.fecha = fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public List<DTCategoria> getCategorias() {
        return categorias;
    }

    public void setCategorias(List<DTCategoria> categorias) {
        this.categorias = categorias;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}