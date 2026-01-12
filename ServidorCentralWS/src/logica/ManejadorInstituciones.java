package logica;

import java.util.HashMap;
import java.util.Map;
import dominio.Institucion;

public class ManejadorInstituciones {
	private Map<String, Institucion> instituciones;
	private static ManejadorInstituciones instancia = null;
	
	private ManejadorInstituciones() {
		instituciones = new HashMap<>();
	}
	
	public static ManejadorInstituciones getInstance() {
		if (instancia == null)
			instancia = new ManejadorInstituciones();
		return instancia;
	}
	
	public void addInstitucion(Institucion institucion) {
        instituciones.put(institucion.getNombre(), institucion);
    }
    
    public Institucion findInstitucion(String nombre) {
        return instituciones.get(nombre);
    }
    
    public boolean existeInstitucion(String nombre) {
        return instituciones.containsKey(nombre);
    }
    
    public Map<String, Institucion> getInstituciones() {
        return instituciones;
    }
    
    public void limpiar() {
        instituciones.clear();
    }
}
