package utils.paginacion;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class PaginacionInfo<T> implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private final int paginaActual;
    private final int totalPaginas;
    private final int totalItems;
    private final int itemsPorPagina;
    private final List<T> items;
    
    public PaginacionInfo(int paginaActual, int totalPaginas, int totalItems, int itemsPorPagina, List<T> items) {
        this.paginaActual = paginaActual;
        this.totalPaginas = totalPaginas;
        this.totalItems = totalItems;
        this.itemsPorPagina = itemsPorPagina;
        this.items = items != null ? Collections.unmodifiableList(items) : Collections.emptyList();
    }
    
    public int getPaginaActual() {
    	return paginaActual;
    }
    
    public int getTotalPaginas() {
    	return totalPaginas;
    }
    
    public int getTotalItems() {
    	return totalItems;
    }
    
    public int getItemsPorPagina() {
    	return itemsPorPagina;
    }
    
    public List<T> getItems() {
    	return items;
    }
    
    public boolean haySiguiente() {
    	return paginaActual < totalPaginas;
    }
    
    public boolean hayAnterior() {
    	return paginaActual > 1;
    }
    
    public boolean hayMultiplesPaginas() {
    	return totalPaginas > 1;
    }
    
    public boolean estaVacia() {
    	return items.isEmpty();
    }
    
    public int getInicio() { 
        return (paginaActual - 1) * itemsPorPagina; 
    }
    
    public int getFin() { 
        return Math.min(getInicio() + itemsPorPagina, totalItems); 
    }
    
    public String getInfoPaginacion() {
        if (totalItems == 0)
        	return "Sin resultados";
        return String.format("Mostrando %d-%d de %d", getInicio() + 1, getFin(), totalItems);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o)
        	return true;
        if (!(o instanceof PaginacionInfo))
        	return false;
        PaginacionInfo<?> that = (PaginacionInfo<?>) o;
        return paginaActual == that.paginaActual && totalPaginas == that.totalPaginas && totalItems == that.totalItems;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(paginaActual, totalPaginas, totalItems);
    }
    
    @Override
    public String toString() {
        return String.format("PaginacionInfo{pagina=%d/%d, items=%d}", paginaActual, totalPaginas, totalItems);
    }
}