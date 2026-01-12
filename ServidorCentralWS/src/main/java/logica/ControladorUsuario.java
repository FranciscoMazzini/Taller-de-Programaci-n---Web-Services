package logica;

import java.time.LocalDate;

import datatypes.DTRegistro;
import datatypes.DTInstitucion;
import datatypes.DTUsuario;
import dominio.Usuario;
import dominio.Asistente;
import dominio.Institucion;
import interfaces.IControladorUsuario;
import dominio.Organizador;
import dominio.Registro;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import excepciones.ExcepcionGeneral;
import excepciones.ExcepcionGeneral.TipoError;

public class ControladorUsuario implements IControladorUsuario {
  private final ManejadorUsuarios manejadorUsuarios;
  private final ManejadorInstituciones manejadorInstituciones;

  public ControladorUsuario() {
    this.manejadorUsuarios = ManejadorUsuarios.getInstance();
    this.manejadorInstituciones = ManejadorInstituciones.getInstance();
  }

  private void validarDatosUsuario(String nickname, String nombre, String email) throws ExcepcionGeneral {
        if (nickname == null || nickname.isEmpty() || nombre == null || nombre.isEmpty() || email == null || email.isEmpty())
            throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "Nickname, nombre y email no pueden ser vacíos");
        validarFormatoEmail(email);
    }

    private void validarFormatoEmail(String email) throws ExcepcionGeneral {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        if (email != null && !email.matches(emailRegex))
            throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "El formato del correo electrónico no es válido.");
    }

  public boolean existeNickname(String nickname) {
    return manejadorUsuarios.existeNickname(nickname);
  }

  public boolean existeEmail(String email) {
    return manejadorUsuarios.existeEmail(email);
  }

  public void altaAsistente(String nickname, String nombre, String email, String password, String imagenUrl, String apellido, LocalDate fecha, String nombreInstitucion) throws ExcepcionGeneral {
    validarDatosUsuario(nickname, nombre, email);
    if (apellido == null || apellido.isEmpty())
        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "El apellido no puede ser vacío");

    checkUsuarioExistente(nickname, email);

    Institucion institucion = null;
    if (nombreInstitucion != null && !nombreInstitucion.isEmpty() && !nombreInstitucion.equals("Ninguna")) {
      institucion = manejadorInstituciones.findInstitucion(nombreInstitucion);
      if (institucion == null)
        throw new ExcepcionGeneral(TipoError.INSTITUCION_NO_EXISTE);
    }

    Asistente nuevo = new Asistente(nickname, nombre, email, password, imagenUrl, apellido, fecha);
    if (institucion != null)
      nuevo.setInstitucion(institucion);

    manejadorUsuarios.addUsuario(nuevo);
  }

  public void altaOrganizador(String nickname, String nombre, String email, String password, String imagenUrl, String linkWeb, String descripcion) throws ExcepcionGeneral {
    validarDatosUsuario(nickname, nombre, email);
    if (descripcion == null || descripcion.isEmpty())
        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "La descripción no puede ser vacía");

    checkUsuarioExistente(nickname, email);
      
    Organizador nuevo = new Organizador(nickname, nombre, email, password, imagenUrl, descripcion, linkWeb);
    manejadorUsuarios.addUsuario(nuevo);
  }

  public void altaInstitucion(String nombre, String descripcion, String sitioWeb) throws ExcepcionGeneral {
    if (nombre == null || nombre.isEmpty() || descripcion == null || descripcion.isEmpty() || sitioWeb == null || sitioWeb.isEmpty())
        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "Nombre, descripción y sitio web no pueden ser vacíos");

    if (manejadorInstituciones.existeInstitucion(nombre))
      throw new ExcepcionGeneral(TipoError.INSTITUCION_EXISTENTE);

    Institucion nueva = new Institucion(nombre, descripcion, sitioWeb);
    manejadorInstituciones.addInstitucion(nueva);
  }

  public void modificarNombre(String nickname, String nombre) {
    Usuario usuario = manejadorUsuarios.devolverUsuario(nickname);
    if (usuario != null) {
        usuario.setNombre(nombre);
    }
  }
  
  public void modificarApellido(String nickname, String apellido) {
    Asistente asistente = manejadorUsuarios.devolverAsistente(nickname);
    if (asistente != null) {
        asistente.setApellido(apellido);
    }
  }
  
  public void modificarFechaNac(String nickname, LocalDate fechaNac) {
    Asistente asistente = manejadorUsuarios.devolverAsistente(nickname);
    if (asistente != null) {
        asistente.setFechaNac(fechaNac);
    }
  }
  
  public void modificarDescripcion(String nickname, String descripcion) {
    Organizador organizador = manejadorUsuarios.devolverOrganizador(nickname);
    if (organizador != null) {
        organizador.setDescripcion(descripcion);
    }
  }
  
  public void modificarLinkWeb(String nickname, String linkWeb) {
    Organizador organizador = manejadorUsuarios.devolverOrganizador(nickname);
    if (organizador != null) {
        organizador.setLinkWeb(linkWeb);
    }
  }

  public Set<DTInstitucion> listarInstituciones() {
    Set<DTInstitucion> dtInstituciones = new HashSet<>();
    for (Institucion institucion : manejadorInstituciones.getInstituciones().values())
        dtInstituciones.add(ConversorDTO.toDTO(institucion));
    return dtInstituciones;
  }

  public List<DTInstitucion> getInstitucionesDT() {
    List<DTInstitucion> dtInstituciones = new ArrayList<>();
    dtInstituciones.add(DTInstitucion.getNullInstance());
    dtInstituciones.addAll(listarInstituciones());
    return dtInstituciones;
  }

  public void agregarInstitucionAsistente(String nickname, Institucion institucion) {
	  Asistente asistente = manejadorUsuarios.devolverAsistente(nickname);
	    if (asistente != null) {
	    	asistente.setInstitucion(institucion);
	    }
  }

  public DTUsuario consultarUsuario(String nickname) {
    Usuario usuario = manejadorUsuarios.findUsuario(nickname);
    if (usuario == null)
        return null;
    return ConversorDTO.toDTO(usuario);
  }

  public List<DTRegistro> getRegistrosAsistente(String nickname) {
    Asistente asistente = manejadorUsuarios.devolverAsistente(nickname);
    if (asistente == null)
        return new ArrayList<>();

    List<DTRegistro> registrosDT = new ArrayList<>();
    for (Registro registro : asistente.getRegistros())
        registrosDT.add(ConversorDTO.toDTO(registro));
    return registrosDT;
  }


  public DTRegistro consultarRegistro(String nickname, String nombreEdicion) {
	  return null;
  }
  
  public Set<DTUsuario> listarUsuarios() {
	    Set<DTUsuario> dtUsuarios = new HashSet<>();
	    for (Usuario usuario : manejadorUsuarios.getUsuarios().values())
	        dtUsuarios.add(ConversorDTO.toDTO(usuario));
	    return dtUsuarios;
	  }

  public Set<DTUsuario> listarAsistentes() {
    Set<DTUsuario> dtAsistentes = new HashSet<>();
    for (Asistente asistente : manejadorUsuarios.getAsistentes().values())
        dtAsistentes.add(ConversorDTO.toDTO(asistente));
    return dtAsistentes;
  }
  
  public Set<DTUsuario> listarOrganizadores() {
    Set<DTUsuario> dtOrganizadores = new HashSet<>();
    for (Organizador organizador : manejadorUsuarios.getOrganizadores().values())
        dtOrganizadores.add(ConversorDTO.toDTO(organizador));
    return dtOrganizadores;
  }
  
  public DTUsuario iniciarSesion(String login, String password) throws ExcepcionGeneral {
    Usuario usuario = manejadorUsuarios.findUsuario(login); 
    if (usuario == null)
        usuario = manejadorUsuarios.buscarUsuarioPorEmail(login);

    if (usuario != null && usuario.getPassword().equals(password))
        return ConversorDTO.toDTO(usuario);
    else
        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "Usuario o contraseña incorrectos.");
  }
  
  public DTUsuario iniciarSesionMovil(String login, String password) throws ExcepcionGeneral {
	    Usuario usuario = manejadorUsuarios.findUsuario(login); 
	    if (usuario == null)
	        usuario = manejadorUsuarios.buscarUsuarioPorEmail(login);

	    if (usuario != null && usuario.getPassword().equals(password) && usuario instanceof Asistente)
	        return ConversorDTO.toDTO(usuario);
	    
	    else if (usuario == null || !usuario.getPassword().equals(password))
	        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "Usuario o contraseña incorrectos.");
	    
	    else throw new ExcepcionGeneral(TipoError.TIPO_USUARIO_INCORRECTO, "Ingreso exclusivo para asistentes.");
	  }
  
  private void checkUsuarioExistente(String nickname, String email) throws ExcepcionGeneral {
    if (manejadorUsuarios.existeNickname(nickname))
      throw new ExcepcionGeneral(TipoError.NICKNAME_EXISTENTE);
    if (manejadorUsuarios.existeEmail(email))
      throw new ExcepcionGeneral(TipoError.EMAIL_EXISTENTE);
  }
  
  public void modificarPassword(String nickname, String passwordActual, String passwordNueva, String passwordConfirmar) throws ExcepcionGeneral {
	    Usuario usuario = manejadorUsuarios.devolverUsuario(nickname);
	    if (usuario == null) throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "Usuario no encontrado");

	    if (!usuario.getPassword().equals(passwordActual))
	        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "Contraseña actual incorrecta, no se pudo cambiar la contraseña");

	    if (!passwordNueva.equals(passwordConfirmar))
	        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "Las contraseñas nuevas no coinciden, no se pudo cambiar la contraseña");

	    usuario.setPassword(passwordNueva);
	}
  
  public void modificarImagen(String nickname, String imagen) {
	    Usuario usuario = manejadorUsuarios.devolverUsuario(nickname);
	    if (usuario != null) {
	        usuario.setImagenUrl(imagen);
	    }
	  }
                                
  
  public void seguirUsuario(String seguidorNickname, String seguidoNickname) throws ExcepcionGeneral {                                                
	    Usuario seguidor = manejadorUsuarios.findUsuario(seguidorNickname);                  
	    Usuario seguido = manejadorUsuarios.findUsuario(seguidoNickname);  

	    if (seguidor == null || seguido == null) {          
	        throw new ExcepcionGeneral(TipoError.USUARIO_NO_EXISTE);  
	    }

	    seguidor.addSeguido(seguido);                 
	    seguido.addSeguidor(seguidor);                              
	} 

	public void dejarDeSeguirUsuario(String seguidorNickname, String seguidoNickname) throws ExcepcionGeneral {                                                
	    Usuario seguidor = manejadorUsuarios.findUsuario(seguidorNickname);        
	    Usuario seguido = manejadorUsuarios.findUsuario(seguidoNickname);                   
	    
	    if (seguidor == null || seguido == null) { 
	        throw new ExcepcionGeneral(TipoError.USUARIO_NO_EXISTE);  
	    } 
	    
	    seguidor.removeSeguido(seguido);    
	    seguido.removeSeguidor(seguidor); 
	}       
  
  public boolean usuarioSigueAUsuario(String seguidorNickname, String seguidoNickname) {                       
	  Usuario seguidor =  manejadorUsuarios.findUsuario(seguidorNickname); 
	  return seguidor != null && seguidor.sigueA(seguidoNickname);     
  }
  
  public Set<DTUsuario> getSeguidoresDe(String nicknameSeguido) {                                                       
	    Usuario usuario = manejadorUsuarios.findUsuario(nicknameSeguido);   
	    if (usuario == null) {
	        return new HashSet<>();
	    }

	    return usuario.getSeguidores().values()
	                  .stream()
	                  .map(ConversorDTO::toDTO)
	                  .collect(Collectors.toSet());
	}

	public Set<DTUsuario> getSeguidosPor(String nicknameSeguidor) {          
	    Usuario usuario = manejadorUsuarios.findUsuario(nicknameSeguidor);   
	    if (usuario == null) {
	        return new HashSet<>();
	    }

	    return usuario.getSeguidos().values()
	                  .stream()
	                  .map(ConversorDTO::toDTO)
	                  .collect(Collectors.toSet());
	}}