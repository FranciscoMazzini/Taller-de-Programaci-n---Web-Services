package utils.paginacion;

public final class PaginacionConfig {
    
    // Valores por defecto
    public static final int ITEMS_POR_PAGINA_DEFAULT = 10;
    public static final int EVENTOS_POR_PAGINA = 2;
    public static final int USUARIOS_POR_PAGINA = 8;
    
    // Parametros de request
    public static final String PARAM_PAGINA = "pagina";
    public static final String PARAM_BUSQUEDA = "busqueda";
    public static final String PARAM_ORDEN = "orden";
    public static final String PARAM_CATEGORIA = "categoria";
    
    // Atributos para JSP
    public static final String ATTR_PAGINACION = "paginacion";
    public static final String ATTR_BUSQUEDA = "busqueda";
    public static final String ATTR_BASE_URL = "baseUrl";
    public static final String ATTR_ERROR = "error";
    public static final String ATTR_URL_ANTERIOR = "urlAnterior";
    public static final String ATTR_URL_SIGUIENTE = "urlSiguiente";
    public static final String ATTR_BASE_URL_PAGINACION = "baseUrlPaginacion";
    
    private PaginacionConfig() {
        throw new AssertionError("Clase de utilidad no instanciable");
    }
}