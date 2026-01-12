package logica;

import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.Set;

import dominio.Asistente;
import dominio.Categoria;
import dominio.EdicionEvento;
import dominio.Evento;
import dominio.Institucion;
import dominio.Organizador;
import dominio.Registro;
import dominio.TipoRegistro;
import dominio.Usuario;
import dominio.Patrocinio;
import datatypes.DTAsistente;
import datatypes.DTCategoria;
import datatypes.DTEdicionEvento;
import datatypes.DTEvento;
import datatypes.DTInstitucion;
import datatypes.DTOrganizador;
import datatypes.DTRegistro;
import datatypes.DTTipoRegistro;
import datatypes.DTUsuario;
import datatypes.DTPatrocinio;

public class ConversorDTO {

  private ConversorDTO() {}

  public static DTInstitucion toDTO(Institucion institucion) {
    if (institucion == null)
      return null;
    return new DTInstitucion(institucion.getNombre(), institucion.getDescripcion(), institucion.getSitioWeb());
  }

  public static DTUsuario toDTO(Usuario usuario) {
    if (usuario == null)
      return null;
    if (usuario instanceof Asistente)
      return toDTO((Asistente) usuario);
    if (usuario instanceof Organizador)
      return toDTO((Organizador) usuario);
    return new DTUsuario(usuario.getNickname(), usuario.getNombre(), usuario.getEmail(), usuario.getImagenUrl(), usuario.getPassword());
  }

  public static DTAsistente toDTO(Asistente asistente) {
    if (asistente == null)
      return null;
    String nombreInstitucion = (asistente.getInstitucion() != null) ? asistente.getInstitucion() : "Ninguna";
    return new DTAsistente(asistente.getNickname(), asistente.getNombre(), asistente.getEmail(), asistente.getImagenUrl(), asistente.getPassword(), asistente.getApellido(), asistente.getFechaNac(), nombreInstitucion);
  }

  public static DTOrganizador toDTO(Organizador organizador) {
    if (organizador == null)
      return null;
    return new DTOrganizador(organizador.getNickname(), organizador.getNombre(), organizador.getEmail(), organizador.getImagenUrl(), organizador.getPassword(), organizador.getDescripcion(), organizador.getLinkWeb());
  }

  public static DTRegistro toDTO(Registro registro) {
    if (registro == null)
      return null;
    return new DTRegistro(registro.getNickname(), registro.getFecha(), registro.getCosto(), toDTO(registro.getEdicion()), toDTO(registro.getPatrocinio()), registro.getNombreTipoRegistro(), registro.getAsistencia());
  }

  public static DTEdicionEvento toDTO(EdicionEvento edicion) {
    if (edicion == null)
      return null;
  
    List<DTTipoRegistro> dtTipos = new java.util.ArrayList<>();
    Map<String, Set<String>> registrosPorTipo = edicion.getRegistros();

    for (TipoRegistro tr: edicion.getTiposRegistro().values()) {
        // 1. Obtener la cantidad de registros ocupados para este tipo
        int ocupados = 0;
        Set<String> asistentesRegistrados = registrosPorTipo.get(tr.getNombre());
        if (asistentesRegistrados != null) {
            ocupados = asistentesRegistrados.size();
        }
        
        // 2. Convertir y pasar el valor 'ocupados'
        dtTipos.add(toDTO(tr, ocupados));
    }
    
    dtTipos.sort(Comparator.comparing(DTTipoRegistro::getCosto)); // Ordeno de menor a mayor los precios para mostrarlos en dicho orden mas tarde.
    Set<DTPatrocinio> dtPatrocinios = new java.util.HashSet<>();
    for (Patrocinio pt: edicion.getPatrocinios().values())
      dtPatrocinios.add(toDTO(pt));
      
    return new DTEdicionEvento(edicion.getNombre(), edicion.getSigla(), edicion.getFechaAlta(), edicion.getFechaInicio(), edicion.getFechaFin(), edicion.getCiudad(), edicion.getPais(), edicion.getOrganizador(), dtTipos, dtPatrocinios, edicion.getImagenUrl(), edicion.getEstado(), edicion.getVideoUrl());
  }

  public static DTTipoRegistro toDTO(TipoRegistro tipoRegistro, int registrosOcupados) {
    if (tipoRegistro == null)
      return null;
    return new DTTipoRegistro(tipoRegistro.getNombre(), tipoRegistro.getDescripcion(), tipoRegistro.getCosto(), tipoRegistro.getCupo(), registrosOcupados);
  }

  public static DTEvento toDTO(Evento evento) {
    if (evento == null)
      return null;

    List<DTCategoria> dtCategorias = new java.util.ArrayList<>();
    for (Categoria cat: evento.getCategorias())
      dtCategorias.add(toDTO(cat));
    return new DTEvento(evento.getNombre(), evento.getSigla(), evento.getDescripcion(), evento.getFecha(), evento.getImagenUrl(), dtCategorias, evento.getFinalizado());
  }

  public static DTCategoria toDTO(Categoria categoria) {
    if (categoria == null)
      return null;
    return new DTCategoria(categoria.getNombre());
  }
  
  public static DTPatrocinio toDTO(Patrocinio patrocinio) {
	    if (patrocinio == null)
	      return null;
	    return new DTPatrocinio(
	    	patrocinio.getCodigo(),
	        patrocinio.getInstitucion().getNombre(),
	        patrocinio.getNivel(),
	        patrocinio.getMonto(),
	        patrocinio.getTipoRegistro().getNombre(),
	        patrocinio.getCantidadReg(),
	        patrocinio.getFecha()
	    );
	  }
}