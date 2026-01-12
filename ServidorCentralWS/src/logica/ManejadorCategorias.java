package logica;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import dominio.Categoria;

public class ManejadorCategorias {
	
	private Map<String, Categoria> categorias;
	private static ManejadorCategorias instancia = null;
	
	public ManejadorCategorias() {
		this.categorias = new HashMap<>();
	}
	
	public static ManejadorCategorias getInstance() {
		if (instancia == null) {
			instancia = new ManejadorCategorias();
		}
		return instancia;
	}
	
	public void addCategoria(Categoria categoria) {
		String key = categoria.getNombre();
		categorias.put(key, categoria);
	}
	
	public Categoria findCategoria(String nombre) {
		return categorias.get(nombre);
	}
	
	public Map<String, Categoria> getCategorias(){
		return categorias;
	}
	
	public List<String> listarCategorias(){
		return new ArrayList<String>(this.categorias.keySet());
	}
	
	public void limpiar() {
		categorias.clear();
	}
}
