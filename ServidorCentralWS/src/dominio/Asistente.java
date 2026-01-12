package dominio;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**CLase Asistente.
 * */
public class Asistente extends Usuario{
  private String apellido;
  private LocalDate fechaNac;
  private Institucion institucion;
  private Set<Registro> registros;
	
  /**Creadora de Asistente.
 * */
  public Asistente(String nickname, String nombre, String email, String password, String imagenUrl, String apellido, LocalDate fechaNacimiento) {
   super(nickname, nombre, email, password, imagenUrl);
    this.apellido = apellido;
    this.fechaNac = fechaNacimiento;
    this.registros = new HashSet<Registro>();
  }
	
  public String getApellido() {
    return this.apellido;
  }
	
  public LocalDate getFechaNac() {
    return this.fechaNac;
  }
	
  public void setApellido(String apellido) {
    this.apellido = apellido;
  }
	
  public void setFechaNac(LocalDate fecha) {
    this.fechaNac = fecha;
  }
	
  public void setInstitucion(Institucion inst) {
    this.institucion = inst; 
  }
  
  /**Getter de Institución.
   * */
  public String getInstitucion() {
    if (institucion == null) {
      return null;
    }
    return institucion.getNombre(); 
  }

  public Set<Registro> getRegistros() {
    return this.registros;
  }

  /**Agregar registro.
   * */
  public void addRegistro(Registro registro) {
    this.registros.add(registro);
  }
	
  public String getTipoUsuario() {
    return "Asistente";
  }
}