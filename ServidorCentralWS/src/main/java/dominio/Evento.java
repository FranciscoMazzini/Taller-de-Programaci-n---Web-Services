package dominio;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.time.LocalDate;

public class Evento {
  private List<Categoria> categorias;
  private String nombre;
  private String sigla;
  private String descripcion;
  private LocalDate fecha;
  private Map<String, EdicionEvento> ediciones;
  private String imagenUrl;
  private Boolean finalizado;

  public Evento(String nombre, String sigla, String descripcion, LocalDate fecha, List<Categoria> categorias, String imagenUrl) {
    this.nombre = nombre;
    this.sigla = sigla;
    this.descripcion = descripcion;
    this.fecha = fecha;
    this.ediciones = new HashMap<>();
    this.categorias = categorias;
    this.imagenUrl = imagenUrl;
    this.finalizado = false;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public void setSigla(String sigla) {
    this.sigla = sigla;
  }

  public void setDescripcion(String descripcion) {
    this.descripcion = descripcion;
  }

  public void setFecha(LocalDate fecha) {
    this.fecha = fecha;
  }

  public String getImagenUrl() {
    return this.imagenUrl;
  }

  public String getNombre() {
    return this.nombre;
  }

  public String getSigla() {
    return this.sigla;
  }

  public String getDescripcion() {
    return this.descripcion;
  }

  public LocalDate getFecha() {
    return this.fecha;
  }

  public List<Categoria> getCategorias() {
    return categorias;
  }

  public Map<String, EdicionEvento> getEdiciones() {
    return ediciones;
  }
  
  public Boolean getFinalizado() {
	  return finalizado;
  }

  public void setCategorias(List<Categoria> categorias) {
    this.categorias = categorias;
  }
  
  public void setFinalizado(Boolean finalizado) {
	  this.finalizado = finalizado;
  }

  public void agregarEdicion(EdicionEvento edicion) {
    ediciones.put(edicion.getNombre(), edicion);
  }

  public void crearEdicion(String nombreEdicion, String sigla, LocalDate fechaAlta, LocalDate fechaInicio, LocalDate fechaFin, String ciudad, String pais, String nicknameOrganizador, Map<String, TipoRegistro> tiposRegistroSeleccionados, String imagenUrl, String videoUrl) {
    EdicionEvento nueva = new EdicionEvento(nombreEdicion, sigla, fechaAlta, fechaInicio, fechaFin, ciudad, pais, nicknameOrganizador, tiposRegistroSeleccionados, imagenUrl, videoUrl);
    this.agregarEdicion(nueva);
  }

  public EdicionEvento findEdicion(String nombreEdicion) {
    if (ediciones == null || nombreEdicion == null)
      return null;
    return ediciones.get(nombreEdicion);
  }
}