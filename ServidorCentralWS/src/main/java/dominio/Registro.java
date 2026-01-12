package dominio;

import java.time.LocalDate;

public class Registro {
	private String nickname;
	private LocalDate fecha;
	private Float costo;
	private EdicionEvento edicion;
	private Patrocinio patrocinio;
	private String nombreTipoRegistro;
	private Boolean asistencia;
	
	public Registro(String nickname, LocalDate fecha, Float costo, EdicionEvento edicion, Patrocinio patrocinio, String nombreTipoRegistro) {
		this.nickname = nickname;
		this.fecha = fecha;
		this.costo = costo;
		this.edicion = edicion;
		this.patrocinio = patrocinio;
		this.nombreTipoRegistro = nombreTipoRegistro;
		this.asistencia = false;
	}
	
	public String getNickname() {
		return nickname;
	}
	
	public Patrocinio getPatrocinio() {
		return patrocinio;
	}
	
	public LocalDate getFecha() {
		return fecha;
	}

	public Float getCosto() {
		return costo;
	}

	public EdicionEvento getEdicion() {
		return this.edicion;
	}
	
	public String getNombreTipoRegistro() {
		return this.nombreTipoRegistro;
	}
	
	public Boolean getAsistencia() {
		return this.asistencia;
	}
	
	public void setAsistencia(Boolean asistencia) {
		this.asistencia = asistencia;
	}
}