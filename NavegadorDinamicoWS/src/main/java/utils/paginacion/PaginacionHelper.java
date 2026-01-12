package utils.paginacion;

import jakarta.servlet.http.HttpServletRequest;
import utils.url.URLBuilder;
import java.util.List;
import java.util.ArrayList;

public class PaginacionHelper {
    
    public static String obtenerBusqueda(HttpServletRequest request) {
        String busqueda = request.getParameter(PaginacionConfig.PARAM_BUSQUEDA);
        return (busqueda != null && !busqueda.trim().isEmpty()) ? busqueda.trim() : null;
    }
    
    public static int obtenerNumeroPagina(HttpServletRequest request) {
        String paginaParam = request.getParameter(PaginacionConfig.PARAM_PAGINA);
        try {
            if (paginaParam == null || paginaParam.trim().isEmpty())
                return 1;
            int pagina = Integer.parseInt(paginaParam.trim());
            return Math.max(1, pagina);
        } catch (NumberFormatException e) {
            return 1;
        }
    }
    
    public static <T> PaginacionInfo<T> paginar(List<T> items, int paginaActual, int itemsPorPagina) {
        if (items == null)
            items = new ArrayList<>();
        
        if (itemsPorPagina <= 0)
            itemsPorPagina = PaginacionConfig.ITEMS_POR_PAGINA_DEFAULT;
        
        int totalItems = items.size();
        int totalPaginas = (int) Math.ceil((double) totalItems / itemsPorPagina);
        if (totalPaginas == 0) totalPaginas = 1;
        int paginaValida = Math.min(Math.max(1, paginaActual), totalPaginas);
        
        int inicio = (paginaValida - 1) * itemsPorPagina;
        int fin = Math.min(inicio + itemsPorPagina, totalItems);
        
        List<T> itemsPagina = (totalItems > 0 && inicio < totalItems) ? items.subList(inicio, fin) : new ArrayList<>();
        
        return new PaginacionInfo<>(paginaValida, totalPaginas, totalItems, itemsPorPagina, itemsPagina);
    }
    
    public static void setearURLsPaginacion(HttpServletRequest request, PaginacionInfo<?> paginacion, String basePath, String... preserveParams) {
        String contextPath = request.getContextPath();
        
        URLBuilder urlAnterior = new URLBuilder()
            .contextPath(contextPath)
            .path(basePath)
            .param(PaginacionConfig.PARAM_PAGINA, paginacion.getPaginaActual() - 1);
        
        URLBuilder urlSiguiente = new URLBuilder()
            .contextPath(contextPath)
            .path(basePath)
            .param(PaginacionConfig.PARAM_PAGINA, paginacion.getPaginaActual() + 1);
        
        URLBuilder baseUrl = new URLBuilder()
            .contextPath(contextPath)
            .path(basePath);
        
        for (String param : preserveParams) {
            String value = request.getParameter(param);
            if (value != null && !value.trim().isEmpty()) {
                urlAnterior.param(param, value);
                urlSiguiente.param(param, value);
                baseUrl.param(param, value);
            }
        }
        
        request.setAttribute(PaginacionConfig.ATTR_URL_ANTERIOR, urlAnterior.build());
        request.setAttribute(PaginacionConfig.ATTR_URL_SIGUIENTE, urlSiguiente.build());
        request.setAttribute(PaginacionConfig.ATTR_BASE_URL_PAGINACION, baseUrl.build());
        request.setAttribute(PaginacionConfig.ATTR_PAGINACION, paginacion);
    }
}