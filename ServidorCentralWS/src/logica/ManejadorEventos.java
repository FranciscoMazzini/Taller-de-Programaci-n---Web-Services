package logica;

import java.util.Map;
import java.util.HashMap;
import dominio.Evento;

public class ManejadorEventos {
	
	private Map<String, Evento> eventos;
	private static ManejadorEventos instancia = null;
	
	public ManejadorEventos() {
		this.eventos = new HashMap<>();
	}
	
	public static ManejadorEventos getInstance() {
		if (instancia == null) {
			instancia = new ManejadorEventos();
		}
		return instancia;
	}
	
	public void addEvento(Evento evento) {
		String key = evento.getNombre();
		eventos.put(key, evento);
	}
	
	public Evento findEvento(String nombre) {
		return eventos.get(nombre);
	}
	
	public Map<String, Evento> getEventos(){
		return new HashMap<>(eventos);
	}
	
	 public void limpiar() {
		  eventos.clear();
	  }
}
