package utils.ordenamiento;

import servidor.DtEvento;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.stream.Stream;

public class OrdenamientoHelper {
    
    public static final String PARAM_ORDEN = "orden";
    public static final String ATTR_ORDEN_ACTUAL = "ordenActual";
    public static final String ATTR_OPCIONES_ORDEN = "opcionesOrden";
    
    private OrdenamientoHelper() {
        throw new IllegalStateException("Clase de utilidad - no instanciable");
    }
    
    public static OrdenEvento obtenerOrden(HttpServletRequest request) {
        String ordenParam = request.getParameter(PARAM_ORDEN);
        return OrdenEvento.fromCodigo(ordenParam);
    }
    
    public static List<DtEvento> ordenarEventos(List<DtEvento> eventos, OrdenEvento orden) {
        if (eventos == null || eventos.isEmpty())
            return eventos;
        
        if (orden == null)
            orden = OrdenEvento.DEFAULT;
        
        // Si es DEFAULT, preservar orden original
        if (!orden.tieneOrdenamiento())
            return eventos;
        
        return eventos.stream()
                .sorted(orden.getComparator())
                .toList();
    }
    
    public static void configurarAtributosOrdenamiento(HttpServletRequest request, OrdenEvento ordenActual) {
        request.setAttribute(ATTR_ORDEN_ACTUAL, ordenActual);
        request.setAttribute(ATTR_OPCIONES_ORDEN, OrdenEvento.getOpcionesOrdenamiento());
    }
}