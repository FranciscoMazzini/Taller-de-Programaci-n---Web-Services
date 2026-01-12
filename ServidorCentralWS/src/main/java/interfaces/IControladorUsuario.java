package interfaces;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import datatypes.DTInstitucion;
import datatypes.DTRegistro;
import datatypes.DTUsuario;
import excepciones.ExcepcionGeneral;

import dominio.Institucion;

public interface IControladorUsuario {

  public void altaAsistente(String nickname, String nombre, String email, String password, String imagenUrl, String apellido, LocalDate fecha, String nombreInstitucion) throws ExcepcionGeneral;
  public abstract void altaOrganizador(String nickname, String nombre, String email, String password, String imagenUrl, String linkWeb, String descripcion) throws ExcepcionGeneral;
  public DTUsuario iniciarSesion(String login, String password) throws ExcepcionGeneral;
  public DTUsuario iniciarSesionMovil(String login, String password) throws ExcepcionGeneral;
  public void altaInstitucion(String nombre, String descripcion, String sitioWeb) throws ExcepcionGeneral;

  public Set<DTInstitucion> listarInstituciones();
  public List<DTInstitucion> getInstitucionesDT();

  public abstract void modificarNombre(String nickname, String nombre);
  public abstract void modificarApellido(String nickname, String apellido);
  public abstract void modificarFechaNac(String nickname, LocalDate fechaNac);
  public abstract void modificarDescripcion(String nickname, String descripcion);
  public abstract void modificarLinkWeb(String nickname, String linkWeb);

  public abstract DTUsuario consultarUsuario(String nickname);
  public abstract void agregarInstitucionAsistente(String nickname, Institucion institucion);

  public abstract List<DTRegistro> getRegistrosAsistente(String nickname);
  public abstract DTRegistro consultarRegistro(String nickname, String nombreEdicion);

  public abstract Set<DTUsuario> listarUsuarios();
  public abstract Set<DTUsuario> listarAsistentes();

  public abstract Set<DTUsuario> listarOrganizadores();
  public abstract void modificarPassword(String nickname, String passwordActual, String passwordNueva, String passwordConfirmar) throws ExcepcionGeneral;
  public abstract void modificarImagen(String nickname, String imagen);

  public boolean existeNickname(String nickname);
  public boolean existeEmail(String email);
  
  public void seguirUsuario(String seguidorNickname, String seguidoNickname) throws ExcepcionGeneral;                   
  public void dejarDeSeguirUsuario(String seguidorNickname, String seguidoNickname) throws ExcepcionGeneral;                                                  
  public boolean usuarioSigueAUsuario(String  seguidorNickname, String seguidoNickname);                         
  public Set<DTUsuario> getSeguidoresDe(String nickname);                                                         
  public Set<DTUsuario> getSeguidosPor(String nickname);       

}