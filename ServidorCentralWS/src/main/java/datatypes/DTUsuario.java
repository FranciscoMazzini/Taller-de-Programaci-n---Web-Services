package datatypes;


import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlElementWrapper;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTUsuario {

    private String nickname;
    private String nombre;
    private String email;
    private String imagenUrl;
    private String password;
    private Map<String, DTUsuario> seguidores;                       
	private Map<String, DTUsuario> seguidos;

    
    public DTUsuario() {
    	
    }

    public DTUsuario(String nickname, String nombre, String email, String imagenUrl, String password) {
        this.nickname = nickname;
        this.nombre = nombre;
        this.email = email;
        this.imagenUrl = imagenUrl;
        this.password = password;
        this.seguidos = new HashMap<>();
        this.seguidores = new HashMap<>();
    }

    public Map<String, DTUsuario> getSeguidores() {
        return seguidores;
    }

    public void setSeguidores(Map<String, DTUsuario> seguidores) {
        this.seguidores = seguidores;
    }

    public Map<String, DTUsuario> getSeguidos() {
        return seguidos;
    }

    public void setSeguidos(Map<String, DTUsuario> seguidos) {
        this.seguidos = seguidos;
    }
    
    public String getImagenUrl() {
        return imagenUrl;
    }
    

    public String getNickname() {
    	return nickname;
    }
    
    public String getNombre() {
    	return nombre;
    }
    
    public String getEmail() {
    	return email;
    }
    
    public String getPassword() {
    	return password;
    }
    
    public void setImagenUrl(String img) {
        imagenUrl = img;
    }
    

    public void setNickname(String nick) {
    	nickname = nick;
    }
    
    public void setNombre(String name) {
    	nombre = name;
    }
    
    public void setEmail(String email) {
    	this.email = email;
    }
    
    public void  setPassword(String passw) {
    	password = passw;
    }
    
    @Override
    public String toString() {
        return nickname;
    }

    public static DTUsuario getSeleccioneAsistenteInstance() {
        return new DTUsuario("Seleccione un Asistente...", "", "", null, null);
    }

    public static DTUsuario getSeleccioneOrganizadorInstance() {
    	return new DTUsuario("Seleccione un Organizador...", "", "", null, null);
    }
    
    public static DTUsuario getNullInstance() {
        return new DTUsuario("Seleccione un Usuario...", "", "", null, null);
    }
    
    public static DTUsuario getNoHayOrga() {
    	return new DTUsuario("No hay Organizadores.", "", "", null, null);
    }
    
    public void removeSeguidor(DTUsuario seguidor) {                 
    	this.seguidores.remove(seguidor.getNickname());              
    }                                                              
    public void addSeguido(DTUsuario seguido) {                      
    	this.seguidos.put(seguido.getNickname(),seguido);
    }
    public void addSeguidor(DTUsuario seguidor) {
    	this.seguidores.put(seguidor.getNickname(), seguidor);
    }
    public void removeSeguido(DTUsuario seguido) {                   
    	this.seguidos.remove(seguido.getNickname());                 
    }   
    public boolean sigueA(String nickname) {                       
    	return this.seguidos.containsKey(nickname);                  
    }                                      
}