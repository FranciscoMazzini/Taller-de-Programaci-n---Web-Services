package dominio;

import java.time.LocalDate;

public class Patrocinio {
	
	private LocalDate fecha;
	private Float monto;
	private Integer cantidadReg;
	private String codigo;
	private NivelDePatrocinio nivel;
	private Institucion institucion;
	private TipoRegistro tipoRegistro;
	
	public Patrocinio(LocalDate fecha, Float monto, Integer cantidadReg, String codigo, NivelDePatrocinio nivel, Institucion institucion, TipoRegistro tipoRegistro) {
		this.fecha = fecha;
		this.monto = monto;
		this.cantidadReg = cantidadReg;
		this.codigo = codigo;
		this.nivel = nivel;
		this.institucion = institucion;
		this.tipoRegistro = tipoRegistro;
	}
	
	public Institucion getInstitucion() {
		return institucion;
	}

	public TipoRegistro getTipoRegistro() {
		return tipoRegistro;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Float getMonto() {
		return monto;
	}

	public void setMonto(Float monto) {
		this.monto = monto;
	}

	public Integer getCantidadReg() {
		return cantidadReg;
	}

	public void setCantidadReg(Integer cantidadReg) {
		this.cantidadReg = cantidadReg;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public NivelDePatrocinio getNivel() {
		return nivel;
	}

	public void setNivel(NivelDePatrocinio nivel) {
		this.nivel = nivel;
	}
	
	public void canjearRegistro() {
		if (this.cantidadReg > 0)
			this.cantidadReg--;
	}
}