package logica;

import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import dominio.Usuario;
import dominio.Asistente;
import dominio.Organizador;

public class ManejadorUsuarios {

  private Map<String, Usuario> usuarios;
  private Map<String, Asistente> asistentes;
  private Map<String, Organizador> organizadores;
  private Set<String> emailSet;
  private static ManejadorUsuarios instancia = null;

  public ManejadorUsuarios() {
    this.usuarios = new HashMap<>();
    this.asistentes = new HashMap<>();
    this.organizadores = new HashMap<>();
    this.emailSet = new HashSet<>();
  }

  public static ManejadorUsuarios getInstance() {
    if (instancia == null)
      instancia = new ManejadorUsuarios();
    return instancia;
  }

  public void addUsuario(Usuario user) {
    String key = user.getNickname();
    usuarios.put(key, user);
    emailSet.add(user.getEmail());
    if (user instanceof Asistente)
      asistentes.put(key, (Asistente) user);
    else
      organizadores.put(key, (Organizador) user);
  }

  public boolean existeNickname(String nickname) {
    return usuarios.containsKey(nickname);
  }

  public Usuario findUsuario(String nickname) {
    return usuarios.get(nickname);
  }

  public Map<String, Usuario> getUsuarios() {
    return new HashMap<>(usuarios);
  }

  public Usuario devolverUsuario(String nickname) {
    return this.usuarios.get(nickname);
  }

  public Asistente devolverAsistente(String nickname) {
    return this.asistentes.get(nickname);
  }

  public Organizador devolverOrganizador(String nickname) {
    return this.organizadores.get(nickname);
  }

  public boolean existeEmail(String email) {
    return emailSet.contains(email);
  }

  public Usuario buscarUsuarioPorEmail(String email) {
    for (Usuario user : usuarios.values()) {
        if (user.getEmail().equalsIgnoreCase(email)) {
            return user;
        }
    }
    return null;
  }

  public Map<String, Organizador> getOrganizadores(){
	  return new HashMap<>(organizadores);
  }
  
  public Map<String, Asistente> getAsistentes(){
	  return new HashMap<>(asistentes);
  }
  
  public void limpiar() {
	  usuarios.clear();
	  asistentes.clear();
	  organizadores.clear();
	  emailSet.clear();
  }

}