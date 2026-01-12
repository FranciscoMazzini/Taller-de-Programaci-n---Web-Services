package datatypes;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTOrganizador extends DTUsuario {
    private String descripcion;
    private String linkWeb;

    public DTOrganizador() {
    	
    }
    
    public DTOrganizador(String nickname, String nombre, String email, String imagenUrl, String password, String descripcion, String linkWeb) {
        super(nickname, nombre, email, imagenUrl, password);
        this.descripcion = descripcion;
        this.linkWeb = linkWeb;
    }

    public String getDescripcion() {
    	return descripcion;
    }
    
    public String getLinkWeb() {
    	return linkWeb;
    }
    
    public void setDescripcion(String desc) {
    	descripcion = desc;
    }
    
    public void setLinkWeb(String link) {
    	linkWeb = link;
    }
}

