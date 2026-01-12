package dominio;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class EdicionEvento {

  private String nombre;
  private String sigla;
  private LocalDate fechaAlta;
  private LocalDate fechaInicio;
  private LocalDate fechaFin;
  private String ciudad;
  private String pais;
  private String organizador;
  private EstadoEdicion estado;
  private String imagenUrl;
  private String videoUrl;

  private Map<String, TipoRegistro> tiposRegistro;
  private Map<String, Set<String>> registros;
  private Map<String, Patrocinio> patrocinios;

  public EdicionEvento(String nombre, String sigla, LocalDate fechaAlta, LocalDate fechaInicio, LocalDate fechaFin, String ciudad, String pais, String organizador, Map<String, TipoRegistro> tiposRegistro, String imagenUrl, String videoUrl) {
    this.nombre = nombre;
    this.sigla = sigla;
    this.fechaAlta = fechaAlta;
    this.fechaFin = fechaFin;
    this.fechaInicio = fechaInicio;
    this.ciudad = ciudad;
    this.pais = pais;
    this.organizador = organizador;
    this.estado = EstadoEdicion.INGRESADA;
    this.tiposRegistro = new HashMap<>();
    this.registros = new HashMap<>();
    this.patrocinios = new HashMap<>();
    this.imagenUrl = imagenUrl;
    this.videoUrl = videoUrl;
  }

  public String getVideoUrl() {
	    return videoUrl;
  }

  public void setVideoUrl(String videoUrl) {
	  this.videoUrl = videoUrl;
  }
	
  public String getImagenUrl() {
    return imagenUrl;
  }

  public EstadoEdicion getEstado() {
    return estado;
  }

  public void setEstado(EstadoEdicion estado) {
    this.estado = estado;
  }

  public String getNombre() {
    return nombre;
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

  public void agregarTipoRegistro(TipoRegistro tregistro) {
    tiposRegistro.put(tregistro.getNombre(), tregistro);
    registros.put(tregistro.getNombre(), new HashSet<>());
  }

  public Map<String, TipoRegistro> getTiposRegistro() {
    return tiposRegistro;
  }
  
  public Map<String, Patrocinio> getPatrocinios(){
	  return patrocinios;
  }
  
  public Map<String, Set<String>> getRegistros(){
	  return registros;
  }
  
  public void addPatrocinio(Patrocinio patrocinio) {
	  patrocinios.put(patrocinio.getInstitucion().getNombre(), patrocinio);
  }
  
  public boolean existePatrocinio(String nombreInstitucion) {
	  return patrocinios.containsKey(nombreInstitucion);
  }

  public boolean registrar(String nombreTipoRegistro, String nickname) {
    if (!tiposRegistro.containsKey(nombreTipoRegistro)) return false;
    Set<String> inscritos = registros.get(nombreTipoRegistro);
    TipoRegistro tregistro = tiposRegistro.get(nombreTipoRegistro);
    if (inscritos.contains(nickname)) return false; // ya registrado
    if (inscritos.size() >= tregistro.getCupo()) return false; // cupo lleno
    inscritos.add(nickname);
    return true;
  }

  public boolean existeTipoRegistroIgnoreCase(String nombre) {
    if (tiposRegistro == null || nombre == null) {
      return false;
    }
    for (String key: tiposRegistro.keySet()) {
      if (key.equalsIgnoreCase(nombre)) {
        return true;
      }
    }
    return false;
  }
  
  public Patrocinio encontrarPatrocinioPorCodigo(String codigo) {
	  for (Patrocinio p : patrocinios.values())
		  if (p.getCodigo().equals(codigo))
			  return p;
	  return null;
  }
}