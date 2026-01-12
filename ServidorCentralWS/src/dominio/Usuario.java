package dominio;

public abstract class Usuario {

  private String nickname;
  private String nombre;
  private String email;
  private String password;
  private String imagenUrl;

  public Usuario(String nickname, String nombre, String email, String password, String imagenUrl) {
    this.nickname = nickname;
    this.nombre = nombre;
    this.email = email;
    this.password = password;
    this.imagenUrl = imagenUrl;
  }

  public String getImagenUrl() {
    return imagenUrl;
  }

  public void setImagenUrl(String imagenUrl) {
    this.imagenUrl = imagenUrl;
  }

  public String getPassword() {
    return this.password;
  }

  public String getNickname() {
    return this.nickname;
  }

  public String getNombre() {
    return this.nombre;
  }

  public String getEmail() {
    return this.email;
  }

  public void setNickname(String nickname) {
    this.nickname = nickname;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public void setPassword(String password) {
    this.password = password;
  }
  
  public abstract String getTipoUsuario();
}