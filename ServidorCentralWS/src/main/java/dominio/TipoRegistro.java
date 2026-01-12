package dominio;

public class TipoRegistro {

  private String nombre;
  private String descripcion;
  private Float costo;
  private Integer cupo;

  public TipoRegistro(String nombre, String descripcion, Float costo, Integer cupo) {
    this.nombre = nombre;
    this.descripcion = descripcion;
    this.costo = costo;
    this.cupo = cupo;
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

  public Float getCosto() {
    return costo;
  }

  public void setCosto(Float costo) {
    this.costo = costo;
  }

  public Integer getCupo() {
    return cupo;
  }

  public void setCupo(Integer cupo) {
    this.cupo = cupo;
  }
}