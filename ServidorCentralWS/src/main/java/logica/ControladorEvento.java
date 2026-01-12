package logica;

import datatypes.DTEdicionEvento;
import datatypes.DTEvento;
import datatypes.DTPatrocinio;
import datatypes.DTTipoRegistro;
import datatypes.DTRegistro;
import dominio.Asistente;
import dominio.Categoria;
import dominio.EdicionEvento;
import dominio.EstadoEdicion;
import dominio.Evento;
import dominio.Institucion;
import dominio.NivelDePatrocinio;
import dominio.Patrocinio;
import dominio.Registro;
import dominio.TipoRegistro;
import excepciones.ExcepcionGeneral;
import excepciones.ExcepcionGeneral.TipoError;
import interfaces.IControladorEvento;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class ControladorEvento implements IControladorEvento {
	private ManejadorEventos manejadorEventos = ManejadorEventos.getInstance();
	private ManejadorCategorias manejadorCategorias = ManejadorCategorias.getInstance();
	private ManejadorUsuarios manejadorUsuarios = ManejadorUsuarios.getInstance();

	public ControladorEvento() {

	}

	public void altaEvento(String nombre, String sigla, String descripcion, LocalDate fechaAlta, String imagenUrl,
			List<String> categorias) throws ExcepcionGeneral { // falta hacer cambio a conjunto de categorias
		Evento evento = manejadorEventos.findEvento(nombre);
		if (evento != null)
			throw new ExcepcionGeneral(TipoError.EVENTO_REPETIDO, "El evento " + nombre + " ya esta registrado");
		List<Categoria> res = new ArrayList<>();
		for (String nombre2 : categorias)
			res.add(manejadorCategorias.findCategoria(nombre2));

		Evento nuevo = new Evento(nombre, sigla, descripcion, fechaAlta, res, imagenUrl);
		manejadorEventos.addEvento(nuevo);
	}

	public void altaCategoria(String nombre) {
		Categoria nueva = new Categoria(nombre);
		manejadorCategorias.addCategoria(nueva);
	}

	public List<String> listarCategorias() {
		return manejadorCategorias.listarCategorias();
	}

	public void altaEdicionEvento(String nombreEvento, String nombreEdicion, String sigla, LocalDate fechaAlta,
			LocalDate fechaInicio, LocalDate fechaFin, String ciudad, String pais, String nicknameOrganizador,
			Map<String, TipoRegistro> tiposRegistroSeleccionados, String imagenUrl, String videoUrl) throws ExcepcionGeneral {
		if (nombreEvento == null || nombreEvento.isEmpty() || nombreEdicion.isEmpty() || sigla.isEmpty()
				|| ciudad.isEmpty() || pais.isEmpty())
			throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS);
		Evento evento = manejadorEventos.findEvento(nombreEvento);

		if (nicknameOrganizador == null || nicknameOrganizador.isEmpty()
				|| nicknameOrganizador.equals("No hay organizadores")) {
			throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "Debe seleccionar un organizador");
		}

		if (evento == null)
			throw new ExcepcionGeneral(TipoError.EVENTO_NO_EXISTE, "El evento " + nombreEvento + " no es válido");

		if (fechaAlta == null || fechaInicio == null || fechaFin == null) {
			throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "Las fechas no pueden ser nulas");
		}

		LocalDate fechaAltaEvento = evento.getFecha();
		if (fechaAlta.isBefore(fechaAltaEvento)) {
			throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS,
					"La fecha de alta de la edición no puede ser anterior a la fecha de alta del evento");
		}

		if (fechaAlta.isAfter(fechaInicio)) {
			throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS,
					"La fecha de alta debe ser anterior o igual a la fecha de inicio");
		}
		if (fechaInicio.isAfter(fechaFin)) {
			throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS,
					"La fecha de inicio debe ser anterior o igual a la fecha de fin");
		}

		for (Evento e : manejadorEventos.getEventos().values())
			if (e.findEdicion(nombreEdicion) != null)
				throw new ExcepcionGeneral(TipoError.EDICION_REPETIDA,
						"La edición " + nombreEdicion + " ya existe en otro evento");
		
	    if (videoUrl != null && !videoUrl.isEmpty()) {
	        if (videoUrl.contains("watch?v=")) {
	            videoUrl = videoUrl.replace("watch?v=", "embed/");
	        } else if (videoUrl.contains("youtu.be/")) {
	            videoUrl = videoUrl.replace("youtu.be/", "www.youtube.com/embed/");
	        }
	    }

	    evento.crearEdicion(nombreEdicion, sigla, fechaAlta, fechaInicio, fechaFin, ciudad, pais,
	            nicknameOrganizador, tiposRegistroSeleccionados, imagenUrl, videoUrl);
	}

	public void altaTipoDeRegistro(String nombreEvento, String nombreEdicion, String nombreTipo, String descripcion,
			Float costo, Integer cupo) throws ExcepcionGeneral {

		if (nombreEvento == null || nombreEvento.isBlank() || nombreEdicion == null || nombreEdicion.isBlank()
				|| nombreTipo == null || nombreTipo.isBlank()) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS,
					"Evento, edición y nombre del tipo son obligatorios.");
		}
		if (costo == null || costo < 0) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS,
					"El costo debe ser un número mayor o igual a 0.");
		}
		if (cupo == null || cupo <= 0) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS, "El cupo debe ser mayor a 0.");
		}

		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.EVENTO_NO_EXISTE,
					"El evento '" + nombreEvento + "' no existe.");
		}

		EdicionEvento edicion = evento.findEdicion(nombreEdicion);
		if (edicion == null) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS,
					"La edición '" + nombreEdicion + "' no existe en el evento '" + nombreEvento + "'.");
		}
		
		LocalDate fechaHoy = LocalDate.now();
		if ((edicion.getFechaFin()).isBefore(fechaHoy)) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS,
					"La edición '" + nombreEdicion + "' del evento '" + nombreEvento + "' ya finalizó");
		}

		if (edicion.existeTipoRegistroIgnoreCase(nombreTipo)) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.TIPO_REGISTRO_REPETIDO,
					"Ya existe un tipo de registro con el nombre '" + nombreTipo + "' en la edición '" + nombreEdicion
							+ "'.");
		}


		String nombreTipoLimpio = nombreTipo.trim();
		String descripcionSegura = (descripcion == null) ? "" : descripcion;

		TipoRegistro nuevoTipo = new TipoRegistro(nombreTipoLimpio, descripcionSegura, costo, cupo);
		edicion.agregarTipoRegistro(nuevoTipo);
	}
	
	public void altaTipoDeRegistroCarga(String nombreEvento, String nombreEdicion, String nombreTipo, String descripcion,
			Float costo, Integer cupo) throws ExcepcionGeneral {

		if (nombreEvento == null || nombreEvento.isBlank() || nombreEdicion == null || nombreEdicion.isBlank()
				|| nombreTipo == null || nombreTipo.isBlank()) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS,
					"Evento, edición y nombre del tipo son obligatorios.");
		}
		if (costo == null || costo < 0) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS,
					"El costo debe ser un número mayor o igual a 0.");
		}
		if (cupo == null || cupo <= 0) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS, "El cupo debe ser mayor a 0.");
		}

		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.EVENTO_NO_EXISTE,
					"El evento '" + nombreEvento + "' no existe.");
		}

		EdicionEvento edicion = evento.findEdicion(nombreEdicion);
		if (edicion == null) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS,
					"La edición '" + nombreEdicion + "' no existe en el evento '" + nombreEvento + "'.");
		}

		if (edicion.existeTipoRegistroIgnoreCase(nombreTipo)) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.TIPO_REGISTRO_REPETIDO,
					"Ya existe un tipo de registro con el nombre '" + nombreTipo + "' en la edición '" + nombreEdicion
							+ "'.");
		}


		String nombreTipoLimpio = nombreTipo.trim();
		String descripcionSegura = (descripcion == null) ? "" : descripcion;

		TipoRegistro nuevoTipo = new TipoRegistro(nombreTipoLimpio, descripcionSegura, costo, cupo);
		edicion.agregarTipoRegistro(nuevoTipo);
	}
	
	public DTEvento consultarEvento(String nombreEvento) throws ExcepcionGeneral {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null)
			throw new ExcepcionGeneral(TipoError.EVENTO_NO_EXISTE, "El evento " + nombreEvento + " no existe");
		return ConversorDTO.toDTO(evento);

	}

	public DTEdicionEvento consultarEdicionEvento(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral {
		Evento evento = manejadorEventos.findEvento(nombreEvento);

		if (evento == null)
			throw new ExcepcionGeneral(TipoError.EVENTO_NO_EXISTE, "El evento " + nombreEvento + " no existe");

		EdicionEvento edicion = evento.findEdicion(nombreEdicion);

		if (edicion == null)
			throw new ExcepcionGeneral(TipoError.EVENTO_NO_EXISTE,
					"La edición " + nombreEdicion + " no existe en el evento " + nombreEvento);

		return ConversorDTO.toDTO(edicion);
	}

	public Set<DTEvento> listarEventos() throws ExcepcionGeneral{
		Map<String, Evento> eventos = manejadorEventos.getEventos();
		Set<DTEvento> dtEventos = new HashSet<>();
		if (eventos == null || eventos.isEmpty()) {
	        throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS, 
	            "No hay eventos registrados en el sistema.");
	    }

		Iterator<Evento> iterator = eventos.values().iterator();
		while (iterator.hasNext()) {
			Evento evento = iterator.next();
			if (!evento.getFinalizado()) {
				dtEventos.add(ConversorDTO.toDTO(evento));
			}
		}
		return dtEventos;
	}

	public Set<DTEdicionEvento> listarEdiciones(String nombreEvento) {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null || evento.getEdiciones() == null)
			return new HashSet<>();

		Set<DTEdicionEvento> dtEdiciones = new HashSet<>();
		Iterator<EdicionEvento> iterator = evento.getEdiciones().values().iterator();
		while (iterator.hasNext()) {
			EdicionEvento edicion = iterator.next();
			if (edicion.getEstado() == EstadoEdicion.CONFIRMADA)
				dtEdiciones.add(ConversorDTO.toDTO(edicion));
		}
		return dtEdiciones;
	}
	
	public Set<DTEdicionEvento> listarEdiciones2(String nombreEvento) {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null || evento.getEdiciones() == null)
			return new HashSet<>();

		Set<DTEdicionEvento> dtEdiciones = new HashSet<>();
		Iterator<EdicionEvento> iterator = evento.getEdiciones().values().iterator();
		while (iterator.hasNext()) {
			EdicionEvento edicion = iterator.next();
			if (edicion.getEstado() != EstadoEdicion.RECHAZADA)
				dtEdiciones.add(ConversorDTO.toDTO(edicion));
		}
		return dtEdiciones;
	}
	
	public Set<DTEdicionEvento> listarEdiciones3(String nombreEvento) {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null || evento.getEdiciones() == null)
			return new HashSet<>();

		Set<DTEdicionEvento> dtEdiciones = new HashSet<>();
		Iterator<EdicionEvento> iterator = evento.getEdiciones().values().iterator();
		while (iterator.hasNext()) {
			EdicionEvento edicion = iterator.next();
			if ((edicion.getEstado() != EstadoEdicion.RECHAZADA) && !(edicion.getFechaFin().isBefore(LocalDate.now()) ))
				dtEdiciones.add(ConversorDTO.toDTO(edicion));
		}
		return dtEdiciones;
	}

	public Set<DTTipoRegistro> listarTiposRegistro(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral {
	    
		Evento evento = manejadorEventos.findEvento(nombreEvento);
	    if (evento == null) {
	        throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.EVENTO_NO_EXISTE,
	                "El evento '" + nombreEvento + "' no existe en el sistema.");
	    }
	    
	    EdicionEvento edicion = evento.findEdicion(nombreEdicion);
	    if (edicion == null) {
	        throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.EDICION_NO_EXISTE,
	                "La edición '" + nombreEdicion + "' no existe para el evento '" + nombreEvento + "'.");
	    }
	    
	    Map<String, TipoRegistro> tipos = edicion.getTiposRegistro();
	    Map<String, Set<String>> registrosPorTipo = edicion.getRegistros(); 
	    
	    Set<DTTipoRegistro> dtTipos = new HashSet<>();

	    Iterator<TipoRegistro> iterator = tipos.values().iterator();
	    while (iterator.hasNext()) {
	        TipoRegistro tipo = iterator.next();
	        
	        int ocupados = 0;
	        Set<String> asistentes = registrosPorTipo.get(tipo.getNombre());
	        if (asistentes != null) {
	            ocupados = asistentes.size();
	        }
	        dtTipos.add(ConversorDTO.toDTO(tipo, ocupados)); 
	    }
	    
	    return dtTipos;
	}

	public boolean registrarAsistente(String nickname, String nombreEvento, String nombreEdicion,
		String nombreTipoRegistro, String codigoPatrocinio) {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null) return false;

		EdicionEvento edicion = evento.findEdicion(nombreEdicion);
		if (edicion == null) return false;

		TipoRegistro tipoRegistro = edicion.getTiposRegistro().get(nombreTipoRegistro);
		if (tipoRegistro == null) return false;

		Asistente asistente = manejadorUsuarios.devolverAsistente(nickname);
		if (asistente == null) return false;

		float costo = tipoRegistro.getCosto();
		Patrocinio patrocinio = null;

		if (codigoPatrocinio != null && !codigoPatrocinio.isEmpty()) {
			patrocinio = edicion.encontrarPatrocinioPorCodigo(codigoPatrocinio);
			DTPatrocinio dtoPatrocinio = ConversorDTO.toDTO(patrocinio);
			if (patrocinio == null || patrocinio.getTipoRegistro() != tipoRegistro || patrocinio.getCantidadReg() <= 0 || !dtoPatrocinio.getInstitucionNombre().equals(asistente.getInstitucion()))
				return false;
			costo = 0;
		}

		boolean exito = edicion.registrar(nombreTipoRegistro, nickname);

		if (exito) {
			if (patrocinio != null)
				patrocinio.canjearRegistro();
			Registro nuevoRegistro = new Registro(nickname, LocalDate.now(), costo, edicion, patrocinio, nombreTipoRegistro);
			asistente.addRegistro(nuevoRegistro);
		}

		return exito;
	}


	public void registrarAsistenteCarga(String nickname, String nombreEvento, String nombreEdicion, String nombreTipoRegistro, LocalDate fechareg, String codigoPatrocinio) {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		EdicionEvento edicion = evento.findEdicion(nombreEdicion);

		if (edicion == null) {
			System.out.println("Error: La edición " + nombreEdicion + " no existe en el evento " + nombreEvento);
			return;
		}

		TipoRegistro tipoRegistro = edicion.getTiposRegistro().get(nombreTipoRegistro);
		if (tipoRegistro == null) {
			System.out.println("Error: El tipo de registro " + nombreTipoRegistro + " no existe en la edición " + nombreEdicion);
			return;
		}

		float costo = tipoRegistro.getCosto();
		Patrocinio patrocinio = null;

		if (codigoPatrocinio != null) {
			patrocinio = edicion.encontrarPatrocinioPorCodigo(codigoPatrocinio);
			if (patrocinio != null && patrocinio.getCantidadReg() > 0) {
				costo = 0;
				patrocinio.canjearRegistro();
			}
		}

		boolean exito = edicion.registrar(nombreTipoRegistro, nickname);

		if (exito) {
			Asistente asistente = manejadorUsuarios.devolverAsistente(nickname);
			if (asistente != null) {
				Registro nuevoRegistro = new Registro(nickname, fechareg, costo, edicion, patrocinio, nombreTipoRegistro);
				asistente.addRegistro(nuevoRegistro);
			} else
				System.out.println("Error: El asistente " + nickname + " no existe.");
		} else
			System.out.println("Error: No se pudo registrar al asistente " + nickname + " en la edición " + nombreEdicion);
	}

	public void altaPatrocinio(String nombreEvento, String nombreEdicion, String nombreInstitucion,
			NivelDePatrocinio nivel, float aporteEconomico, String nombreTipoRegistro, int cantRegistros,
			String codPatrocinio) throws ExcepcionGeneral {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		EdicionEvento edicion = evento.findEdicion(nombreEdicion);
		if (edicion.existePatrocinio(nombreInstitucion)) {
			throw new ExcepcionGeneral(TipoError.PATROCINIO_REPETIDO,
					"La institución " + nombreInstitucion + " ya patrocina esta edición.");
		}
		
		LocalDate fechaHoy = LocalDate.now();
		if ((edicion.getFechaFin()).isBefore(fechaHoy)) {
			throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS,
					"La edición '" + nombreEdicion + "' del evento '" + nombreEvento + "' ya finalizó");
		}
		
		ManejadorInstituciones manejadorInstitucion = ManejadorInstituciones.getInstance();
		Institucion institucion = manejadorInstitucion.findInstitucion(nombreInstitucion);
		TipoRegistro tipoRegistro = edicion.getTiposRegistro().get(nombreTipoRegistro);
		if ((tipoRegistro.getCosto() * cantRegistros) > (aporteEconomico * 0.20)) {
			throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS,
					"El costo de los registros gratuitos supera el 20% del aporte económico.");
		}

		Patrocinio nuevoPatrocinio = new Patrocinio(LocalDate.now(), aporteEconomico, cantRegistros, codPatrocinio,
				nivel, institucion, tipoRegistro);
		edicion.addPatrocinio(nuevoPatrocinio);
	}

	public void altaPatrocinioCarga(String nombreEvento, String nombreEdicion, String nombreInstitucion,
			NivelDePatrocinio nivel, float aporteEconomico, String nombreTipoRegistro, int cantRegistros,
			String codPatrocinio, LocalDate fecha) throws ExcepcionGeneral {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		EdicionEvento edicion = evento.findEdicion(nombreEdicion);
		if (edicion.existePatrocinio(nombreInstitucion)) {
			throw new ExcepcionGeneral(TipoError.PATROCINIO_REPETIDO,
					"La institución " + nombreInstitucion + " ya patrocina esta edición.");
		}
		ManejadorInstituciones manejadorInstitucion = ManejadorInstituciones.getInstance();
		Institucion institucion = manejadorInstitucion.findInstitucion(nombreInstitucion);
		TipoRegistro tipoRegistro = edicion.getTiposRegistro().get(nombreTipoRegistro);
		if ((tipoRegistro.getCosto() * cantRegistros) > (aporteEconomico * 0.20)) {
			throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS,
					"El costo de los registros gratuitos supera el 20% del aporte económico.");
		}

		Patrocinio nuevoPatrocinio = new Patrocinio(fecha, aporteEconomico, cantRegistros, codPatrocinio, nivel,
				institucion, tipoRegistro);
		edicion.addPatrocinio(nuevoPatrocinio);
	}

	@Override
	public Set<DTPatrocinio> listarPatrocinios(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null) {
			throw new ExcepcionGeneral(TipoError.EVENTO_NO_EXISTE, "El evento " + nombreEvento + " no existe.");
		}

		EdicionEvento edicion = evento.findEdicion(nombreEdicion);
		if (edicion == null) {
			throw new ExcepcionGeneral(TipoError.EDICION_NO_EXISTE, "La edición " + nombreEdicion + " no existe.");
		}

		Set<DTPatrocinio> dtPatrocinios = new HashSet<>();
		for (Patrocinio p : edicion.getPatrocinios().values()) {
			dtPatrocinios.add(ConversorDTO.toDTO(p));
		}
		return dtPatrocinios;
	}

	public Set<DTEdicionEvento> listarEdicionesOrganizador(String nickname) {
		Set<DTEdicionEvento> res = new HashSet<>();
		Map<String, Evento> eventos = manejadorEventos.getEventos();
		Map<String, EdicionEvento> edicionesev = new HashMap<>();
		for (Evento ev : eventos.values()) {
			edicionesev = ev.getEdiciones();
			for (EdicionEvento ede : edicionesev.values()) {
				if (ede.getOrganizador().equals(nickname)) {
					res.add(ConversorDTO.toDTO(ede));
				}
			}
		}

		return res;
	}
	
	public Set<DTEdicionEvento> listarEdicionesOrganizador2(String nickname) {
		Set<DTEdicionEvento> res = new HashSet<>();
		Map<String, Evento> eventos = manejadorEventos.getEventos();
		Map<String, EdicionEvento> edicionesev = new HashMap<>();
		for (Evento ev : eventos.values()) {
			edicionesev = ev.getEdiciones();
			for (EdicionEvento ede : edicionesev.values()) {
				if (ede.getOrganizador().equals(nickname) && (ede.getEstado() != EstadoEdicion.RECHAZADA)) {
					res.add(ConversorDTO.toDTO(ede));
				}
			}
		}

		return res;
	}

	public String obtenerEventoDeEdicion(String nombreEdicion) {
		for (Evento ev : manejadorEventos.getEventos().values())
			if (ev.getEdiciones().containsKey(nombreEdicion))
				return ev.getNombre();
		return null;
	}

	public List<DTEvento> listarEventosPorCategoria(String nombreCategoria) {
		List<DTEvento> eventosFiltrados = new ArrayList<>();
		Map<String, Evento> todosLosEventos = manejadorEventos.getEventos();
		for (Evento evento : todosLosEventos.values()) {
			if (!evento.getFinalizado()) {
				List<Categoria> categoriasDelEvento = evento.getCategorias();
				for (Categoria cat : categoriasDelEvento)
					if (cat.getNombre().equals(nombreCategoria)) {
						eventosFiltrados.add(ConversorDTO.toDTO(evento));
						break;
					}
			}
		}
		return eventosFiltrados;
	}

	public Set<DTEdicionEvento> listarEdicionesIngresadas(String nombreEvento) throws ExcepcionGeneral {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null) {
	        throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.EVENTO_NO_EXISTE,
	                "El evento '" + nombreEvento + "' no existe en el sistema.");
	    }
		if (evento == null || evento.getEdiciones() == null)
			return new HashSet<>();

		Set<DTEdicionEvento> dtEdiciones = new HashSet<>();
		Iterator<EdicionEvento> iterator = evento.getEdiciones().values().iterator();
		EstadoEdicion estado = EstadoEdicion.INGRESADA;
		while (iterator.hasNext()) {
			EdicionEvento edicion = iterator.next();
			if (edicion.getEstado() == estado) {
				dtEdiciones.add(ConversorDTO.toDTO(edicion));
			}
		}
		return dtEdiciones;
	}

	public void cambiarEstadoConfirmada(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null) {
	        throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.EVENTO_NO_EXISTE,
	                "El evento '" + nombreEvento + "' no existe en el sistema.");
	    }
		if (evento != null && evento.getEdiciones() != null) {
			EdicionEvento edicion = evento.findEdicion(nombreEdicion);
			if (edicion != null) {
				edicion.setEstado(EstadoEdicion.CONFIRMADA);
			}
		}
	}

	public void cambiarEstadoRechazada(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral{
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null) {
	        throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.EVENTO_NO_EXISTE,
	                "El evento '" + nombreEvento + "' no existe en el sistema.");
	    }
		if (evento != null && evento.getEdiciones() != null) {
			EdicionEvento edicion = evento.findEdicion(nombreEdicion);
			if (edicion != null) {
				edicion.setEstado(EstadoEdicion.RECHAZADA);
			}
		}
	}
	
	public DTEdicionEvento obtenerEdicion(String nombreEvento, String nombreEdicion) {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		EdicionEvento edicion = evento.findEdicion(nombreEdicion);
		DTEdicionEvento ediciondto = ConversorDTO.toDTO(edicion);
		return ediciondto;
	}
	
	public Set<DTEdicionEvento> listarEdicionesOrganizadorEvento(String nombreEvento, String nicknameOrganizador) throws ExcepcionGeneral {
	    ManejadorEventos manejadorEventos = ManejadorEventos.getInstance();
	    Evento evento = manejadorEventos.findEvento(nombreEvento);
	    if (evento == null) {
	    	throw new ExcepcionGeneral(TipoError.EVENTO_NO_EXISTE, "El evento " + nombreEvento + " no existe.");
	    }

	    Map<String, EdicionEvento> ediciones = evento.getEdiciones();
	    Set<DTEdicionEvento> resultado = new HashSet<>();

	    for (EdicionEvento edicion : ediciones.values()) {
	        if (edicion.getOrganizador().equals(nicknameOrganizador)) {
	            resultado.add(ConversorDTO.toDTO(edicion));
	        }
	    }
	    return resultado;
	}
	
	public Set<DTEdicionEvento> listarEdicionesOrganizadorEvento2(String nombreEvento, String nicknameOrganizador) throws ExcepcionGeneral {
	    ManejadorEventos manejadorEventos = ManejadorEventos.getInstance();
	    Evento evento = manejadorEventos.findEvento(nombreEvento);
	    if (evento == null) {
	    	throw new ExcepcionGeneral(TipoError.EVENTO_NO_EXISTE, "El evento " + nombreEvento + " no existe.");
	    }

	    Map<String, EdicionEvento> ediciones = evento.getEdiciones();
	    Set<DTEdicionEvento> resultado = new HashSet<>();

	    for (EdicionEvento edicion : ediciones.values()) {
	        if (edicion.getOrganizador().equals(nicknameOrganizador) && (edicion.getEstado() != EstadoEdicion.RECHAZADA)) {
	            resultado.add(ConversorDTO.toDTO(edicion));
	        }
	    }
	    return resultado;
	}
	
	public Map<String, DTRegistro> obtenerRegistrosPorAsistente(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral {
	    Evento evento = manejadorEventos.findEvento(nombreEvento);
	    if (evento == null)
	        throw new ExcepcionGeneral(TipoError.EVENTO_NO_EXISTE, "El evento " + nombreEvento + " no existe.");
	    
	    EdicionEvento edicion = evento.findEdicion(nombreEdicion);
	    if (edicion == null)
	        throw new ExcepcionGeneral(TipoError.EDICION_NO_EXISTE, "La edición " + nombreEdicion + " no existe.");

	    Map<String, DTRegistro> mapa = new HashMap<>();
	    Map<String, Set<String>> registrosEdicion = edicion.getRegistros();

	    for (Set<String> asistentes : registrosEdicion.values()) {
	        for (String nickname : asistentes) {
	            Asistente asistente = manejadorUsuarios.devolverAsistente(nickname);
	            if (asistente != null) {
	                for (Registro r : asistente.getRegistros()) {
	                    if (r.getEdicion().getNombre().equals(nombreEdicion)) {
	                        mapa.put(nickname, ConversorDTO.toDTO(r));
	                    }
	                }
	            }
	        }
	    }
	    return mapa;
	}
	
	public void finalizarEvento(String evento) throws ExcepcionGeneral {
		Evento eventoFinalizar = manejadorEventos.findEvento(evento);
		if (eventoFinalizar == null) {
			throw new ExcepcionGeneral(TipoError.EVENTO_NO_EXISTE, "El evento " + evento + " no existe.");
		} else {
			eventoFinalizar.setFinalizado(true);
		}
		
	}
	
	public Set<DTEdicionEvento> listarTodasEdiciones(String nombreEvento) {
		Evento evento = manejadorEventos.findEvento(nombreEvento);
		if (evento == null || evento.getEdiciones() == null)
			return new HashSet<>();

		Set<DTEdicionEvento> dtEdiciones = new HashSet<>();
		Iterator<EdicionEvento> iterator = evento.getEdiciones().values().iterator();
		while (iterator.hasNext()) {
			EdicionEvento edicion = iterator.next();
			dtEdiciones.add(ConversorDTO.toDTO(edicion));
		}
		return dtEdiciones;
	}
	
	public Set<DTEvento> listarTodosEventos() throws ExcepcionGeneral{
		Map<String, Evento> eventos = manejadorEventos.getEventos();
		Set<DTEvento> dtEventos = new HashSet<>();
		if (eventos == null || eventos.isEmpty()) {
	        throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS, 
	            "No hay eventos registrados en el sistema.");
	    }

		Iterator<Evento> iterator = eventos.values().iterator();
		while (iterator.hasNext()) {
			Evento evento = iterator.next();
			dtEventos.add(ConversorDTO.toDTO(evento));
		}
		return dtEventos;
	}

	// Nuevo método a agregar en logica/ControladorEvento.java

	
	public void confirmarAsistencia(String nombreAsistente, String nombreEdicion) throws ExcepcionGeneral {
	    // 1. Obtener Asistente
	    Asistente asistente = manejadorUsuarios.devolverAsistente(nombreAsistente);

	    if (asistente == null) {
	        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "Usuario no encontrado: El nickname '" + nombreAsistente + "' no corresponde a un Asistente válido.");
	    }
	    
	    // 2. Buscar el registro y la edición asociada
	    Registro registroTarget = null;
	    EdicionEvento edicionObj = null;
	    
	    Set<Registro> registros = asistente.getRegistros();
	    if (registros == null || registros.isEmpty()) {
	        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "El asistente '" + nombreAsistente + "' no tiene registros asociados.");
	    }
	    
	    for (Registro reg : registros) {
	        if (reg != null && reg.getEdicion() != null && nombreEdicion.equals(reg.getEdicion().getNombre())) {
	            registroTarget = reg;
	            edicionObj = reg.getEdicion();
	            break;
	        }
	    }
	    
	    if (registroTarget == null) {
	        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, "No se encontró un registro válido para la edición '" + nombreEdicion + "'.");
	    }

	    // 3. Validar la restricción de fecha: La confirmación debe ser igual o posterior a la fecha de inicio.
	    LocalDate fechaInicioEdicion = edicionObj.getFechaInicio();
	    LocalDate fechaActual = LocalDate.now();

	    if (fechaActual.isBefore(fechaInicioEdicion)) {
	        String mensaje = "No se puede confirmar asistencia. La edición del evento comienza el " + fechaInicioEdicion.toString() + ". La confirmación solo es posible a partir de esa fecha.";
	        throw new ExcepcionGeneral(TipoError.DATOS_INVALIDOS, mensaje);
	    }
	    
	    // 4. Confirmar asistencia (si la fecha es válida)
	    registroTarget.setAsistencia(true);
	}
	

}