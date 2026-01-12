package utils.ordenamiento;

import servidor.DtEvento;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;
import java.util.LinkedHashMap;
import java.util.Map;

public enum OrdenEvento {
    DEFAULT(
        "default", 
        "Por defecto", 
        null
    ),
    
    NOMBRE_ASC(
        "nombre_asc", 
        "Nombre (A-Z)", 
        crearComparatorNombreAsc()
    ),
    
    NOMBRE_DESC(
        "nombre_desc", 
        "Nombre (Z-A)", 
        crearComparatorNombreDesc()
    );
    
    private final String codigo;
    private final String descripcion;
    private final Comparator<DtEvento> comparator;
    
    private static final Collator COLLATOR_ES = Collator.getInstance(new Locale("es", "ES"));
    static {
        COLLATOR_ES.setStrength(Collator.PRIMARY);
    }
    
    OrdenEvento(String codigo, String descripcion, Comparator<DtEvento> comparator) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.comparator = comparator;
    }
    
    public String getCodigo() {
    	return codigo;
    }
    
    public String getDescripcion() {
    	return descripcion;
    }
    
    public Comparator<DtEvento> getComparator() {
    	return comparator;
    }
    
    public boolean tieneOrdenamiento() {
    	return comparator != null;
    }
    
    public static OrdenEvento fromCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) return DEFAULT;
        
        String codigoNormalizado = codigo.trim().toLowerCase();
        for (OrdenEvento orden : values())
            if (orden.codigo.equalsIgnoreCase(codigoNormalizado))
                return orden;
        return DEFAULT;
    }
    
    public static Map<String, String> getOpcionesOrdenamiento() {
        Map<String, String> opciones = new LinkedHashMap<>();
        for (OrdenEvento orden : values())
            opciones.put(orden.codigo, orden.descripcion);
        return opciones;
    }
    
    private static Comparator<DtEvento> crearComparatorNombreAsc() {
        return (e1, e2) -> {
            if (e1 == null && e2 == null) return 0;
            if (e1 == null) return 1;
            if (e2 == null) return -1;
            
            return compararNombres(e1.getNombre(), e2.getNombre());
        };
    }
    
    private static Comparator<DtEvento> crearComparatorNombreDesc() {
        return crearComparatorNombreAsc().reversed();
    }
    
    private static int compararNombres(String n1, String n2) {
        return COLLATOR_ES.compare(n1 != null ? n1 : "", n2 != null ? n2 : "");
    }
}
