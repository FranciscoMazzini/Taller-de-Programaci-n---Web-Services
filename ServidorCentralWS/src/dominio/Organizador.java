package dominio;

public class Organizador extends Usuario {
	
	private String descripcion;
	private String linkWeb;
	
	public Organizador(String nickname, String nombre, String email, String password, String imagenUrl, String descripcion, String linkWeb) {
		super(nickname, nombre, email, password, imagenUrl);
		this.descripcion = descripcion;
		this.linkWeb = linkWeb;
	}
	
	public String getDescripcion() {
		return this.descripcion;
	}
	
	public String getLinkWeb() {
		return this.linkWeb;
	}
	
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	public void setLinkWeb(String linkWeb) {
		this.linkWeb = linkWeb;
	}
	
	public String getTipoUsuario() { return "Organizador"; }
}