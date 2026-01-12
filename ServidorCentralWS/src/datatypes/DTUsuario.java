package datatypes;


import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTUsuario {

    private String nickname;
    private String nombre;
    private String email;
    private String imagenUrl;
    private String password;
    
    public DTUsuario() {
    	
    }

    public DTUsuario(String nickname, String nombre, String email, String imagenUrl, String password) {
        this.nickname = nickname;
        this.nombre = nombre;
        this.email = email;
        this.imagenUrl = imagenUrl;
        this.password = password;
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
    
    public void setEmail(String em) {
    	email = em;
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
}