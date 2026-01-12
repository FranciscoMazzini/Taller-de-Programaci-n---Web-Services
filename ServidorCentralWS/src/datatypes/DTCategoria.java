package datatypes;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.FIELD)

public class DTCategoria {
    private String nombre;
    
    public DTCategoria() {
    	
    }

    public DTCategoria(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String name) {
    	nombre = name;
    }

    public String toString() {
        return nombre;
    }
}
