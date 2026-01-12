package dominio;

import java.util.HashMap;
import java.util.Map;

public abstract class Usuario {

    private String nickname;
    private String nombre;
    private String email;
    private String password;
    private String imagenUrl;

    private Map<String, Usuario> seguidores = new HashMap<>();
    private Map<String, Usuario> seguidos = new HashMap<>();

    public Usuario(String nickname, String nombre, String email, String password, String imagenUrl) {
        this.nickname = nickname;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.imagenUrl = imagenUrl;
        this.seguidores = new HashMap<>();
        this.seguidos = new HashMap<>();
    }


    public String getImagenUrl() { return imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public String getPassword() { return this.password; }
    public String getNickname() { return this.nickname; }
    public String getNombre() { return this.nombre; }
    public String getEmail() { return this.email; }

    public void setNickname(String nickname) { this.nickname = nickname; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }

    public abstract String getTipoUsuario();

    public Map<String, Usuario> getSeguidores() {
        return seguidores;
    }

    public Map<String, Usuario> getSeguidos() {
        return seguidos;
    }

    public void addSeguidor(Usuario seguidor) {
        if (seguidor != null && !seguidores.containsKey(seguidor.getNickname())) {
            seguidores.put(seguidor.getNickname(), seguidor);
        }
    }

    public void removeSeguidor(Usuario seguidor) {
        if (seguidor != null) {
            seguidores.remove(seguidor.getNickname());
        }
    }

    public void addSeguido(Usuario seguido) {
        if (seguido != null && !seguidos.containsKey(seguido.getNickname())) {
            seguidos.put(seguido.getNickname(), seguido);
        }
    }

    public void removeSeguido(Usuario seguido) {
        if (seguido != null) {
            seguidos.remove(seguido.getNickname());
        }
    }

    public boolean sigueA(String nickname) {
        return seguidos.containsKey(nickname);
    }
}