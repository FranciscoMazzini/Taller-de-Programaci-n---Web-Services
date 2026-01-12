package interfaces;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;


import datatypes.DTEdicionEvento;


import datatypes.DTEvento;
import datatypes.DTTipoRegistro;
import datatypes.DTPatrocinio;
import dominio.NivelDePatrocinio;
import dominio.TipoRegistro;
import datatypes.DTRegistro;

import excepciones.ExcepcionGeneral;

public interface IControladorEvento {
	
	public abstract void altaEvento(String nombre, String sigla, String descripcion, LocalDate fechaAlta, String imagenUrl, List<String> categoria) throws ExcepcionGeneral;
	public abstract void altaCategoria(String nombre);
	public  abstract List<String> listarCategorias();
	public abstract Set<DTEvento> listarEventos() throws ExcepcionGeneral;
	public abstract void altaTipoDeRegistro(String nombreEvento, String nombreEdicion, String nombreTipo, String descripcion, Float costo, Integer cupo) throws ExcepcionGeneral;
	public abstract void altaTipoDeRegistroCarga(String nombreEvento, String nombreEdicion, String nombreTipo, String descripcion, Float costo, Integer cupo) throws ExcepcionGeneral;
	
	public abstract DTEvento consultarEvento(String nombreEvento) throws ExcepcionGeneral;
	public abstract DTEdicionEvento consultarEdicionEvento(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral;
	public abstract void altaEdicionEvento(String nombreEvento, String nombreEdicion, String sigla, LocalDate fechaAlta, LocalDate fechaInicio, LocalDate fechaFin, String ciudad, String pais, String nicknameOrganizador,  Map<String, TipoRegistro> tiposRegistroSeleccionados, String imagenUrl, String videoUrl) throws ExcepcionGeneral;
	public abstract Set<DTEdicionEvento> listarEdiciones(String nombreEvento);
	public abstract Set<DTEdicionEvento> listarEdiciones2(String nombreEvento);
	public abstract Set<DTEdicionEvento> listarEdiciones3(String nombreEvento);
	public abstract Set<DTTipoRegistro> listarTiposRegistro(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral;
	public abstract boolean registrarAsistente(String nickname, String NombreEvento, String nombreEdicion, String tipoRegistro, String codigoPatrocinio);
	public abstract void registrarAsistenteCarga(String nickname, String nombreEvento, String nombreEdicion, String nombreTipoRegistro, LocalDate fechareg, String codigoPatrocinio);
	public abstract void altaPatrocinio(String nombreEvento, String nombreEdicion, String nombreInstitucion, NivelDePatrocinio nivel, float aporte, String tipoRegistro, int cantReg, String codigo) throws ExcepcionGeneral;
	public abstract Set<DTPatrocinio> listarPatrocinios(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral;
	public abstract void altaPatrocinioCarga(String nombreEvento, String nombreEdicion, String nombreInstitucion, NivelDePatrocinio nivel, float aporteEconomico, String nombreTipoRegistro, int cantRegistros, String codPatrocinio, LocalDate fecha) throws ExcepcionGeneral;
	
	public abstract Set<DTEdicionEvento> listarEdicionesOrganizador(String nickname);
	public abstract Set<DTEdicionEvento> listarEdicionesOrganizadorEvento(String evento, String nickname) throws ExcepcionGeneral;
	public abstract String obtenerEventoDeEdicion(String nombreEdicion);
	
	public abstract Set<DTEdicionEvento> listarEdicionesOrganizador2(String nickname);
	public abstract Set<DTEdicionEvento> listarEdicionesOrganizadorEvento2(String evento, String nickname) throws ExcepcionGeneral;
	
	public abstract List<DTEvento> listarEventosPorCategoria(String nombreCategoria);
	
	//para confirmarRechazar
	public abstract Set<DTEdicionEvento> listarEdicionesIngresadas(String nombreEvento) throws ExcepcionGeneral;
	public abstract void cambiarEstadoConfirmada(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral;
	public abstract void cambiarEstadoRechazada(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral;
	
	public abstract DTEdicionEvento obtenerEdicion(String nombreEvento, String nombreEdicion);
	public abstract Map<String, DTRegistro> obtenerRegistrosPorAsistente(String nombreEvento, String nombreEdicion) throws ExcepcionGeneral;
	public abstract void finalizarEvento(String evento) throws ExcepcionGeneral;
	public abstract Set<DTEdicionEvento> listarTodasEdiciones(String nombreEvento);
	public abstract Set<DTEvento> listarTodosEventos() throws ExcepcionGeneral;
	public abstract void confirmarAsistencia(String nickname, String edicion) throws ExcepcionGeneral;

}