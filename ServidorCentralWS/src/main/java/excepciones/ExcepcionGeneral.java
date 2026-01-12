package excepciones;

public class ExcepcionGeneral extends Exception {

    public enum TipoError {
        NICKNAME_EXISTENTE("El nickname ya esta en uso"),
        EMAIL_EXISTENTE("El email ya esta en uso"),
        EVENTO_REPETIDO("El evento ya esta registrado"),
        EDICION_REPETIDA("La edición ya existe"),
        TIPO_REGISTRO_REPETIDO("El tipo de registro ya existe en la edición"),
        EVENTO_NO_EXISTE("El evento no existe"),
        EDICION_NO_EXISTE("La edición no existe"),
        TIPO_REGISTRO_NO_EXISTE("El tipo de registro no existe"),
        PATROCINIO_REPETIDO("El patrocinio ya existe para esa institución en esa edición"),
        INSTITUCION_EXISTENTE("Ya existe una institución con ese nombre"),
        INSTITUCION_NO_EXISTE("La institución seleccionada no existe"),
        DATOS_INVALIDOS("Datos inválidos"),
    	TIPO_USUARIO_INCORRECTO("Ingreso exclusivo para asistentes"), 
    	USUARIO_NO_EXISTE("El usuario no existe.");

        private final String mensajePorDefecto;

        TipoError(String mensajePorDefecto) {
            this.mensajePorDefecto = mensajePorDefecto;
        }

        public String getMensajePorDefecto() {
            return mensajePorDefecto;
        }
    }

    private final TipoError tipo;

    public ExcepcionGeneral(TipoError tipo) {
        super(tipo.getMensajePorDefecto());
        this.tipo = tipo;
    }

    public ExcepcionGeneral(TipoError tipo, String message) {
        super(message);
        this.tipo = tipo;
    }

    public TipoError getTipo() {
        return tipo;
    }
}