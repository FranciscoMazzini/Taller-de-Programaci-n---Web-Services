package Servidor;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.ParameterStyle;
import jakarta.jws.soap.SOAPBinding.Style;
import jakarta.xml.ws.Endpoint;

import java.util.Set;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;

import interfaces.IControladorEvento;
import interfaces.IControladorUsuario;
import logica.Fabrica;
import excepciones.ExcepcionGeneral;
import datatypes.DTEvento;
import datatypes.DTUsuario;
import datatypes.DTPatrocinio;
import datatypes.DTEdicionEvento;
import datatypes.DTTipoRegistro;
import datatypes.DTInstitucion;
import dominio.NivelDePatrocinio;
import datatypes.DTAsistente;
import datatypes.DTOrganizador;
import datatypes.DTRegistro;


import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@WebService
@SOAPBinding(style = Style.RPC, parameterStyle = ParameterStyle.WRAPPED)
@XmlJavaTypeAdapter(value = LocalDateAdapter.class, type = java.time.LocalDate.class)
public class Publicador {
	
	private Endpoint endpoint = null;
	private IControladorEvento controladorE;
	private IControladorUsuario controladorU;
	
    //Constructor
    public Publicador(){
    	controladorE = Fabrica.getInstance().getIControladorEvento();
    	controladorU = Fabrica.getInstance().getIControladorUsuario();
    }

    //Operaciones a publicar

    @WebMethod(exclude = true)
    public void publicar(){
         endpoint = Endpoint.publish("http://localhost:9128/publicador", this);
         System.out.println("Servicio publicado en: http://localhost:9128/publicador?wsdl");
    }

    @WebMethod(exclude = true)
    public Endpoint getEndpoint() {
            return endpoint;
    }
    
    @WebMethod
    public DTEvento[] listarEventos() throws ExcepcionGeneral {
        try {
            Set<DTEvento> eventos = controladorE.listarEventos();
            System.out.println("se listaron eventos :"+ eventos.size());
            return eventos.toArray(new DTEvento[0]);
        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }

        @WebMethod
    public DTEvento[] listarEventos2() throws ExcepcionGeneral {
        try {
            Set<DTEvento> eventos = controladorE.listarEventos();
            
            // Este chequeo sigue siendo necesario para evitar devolver un Set nulo
            if (eventos == null || eventos.isEmpty()) { 
                return new DTEvento[0];
            }
            
            System.out.println("se listaron eventos :"+ eventos.size());
            return eventos.toArray(new DTEvento[0]);
            
        } catch (ExcepcionGeneral e) {
            // 💡 CAPTURA LA EXCEPCIÓN CUANDO NO HAY DATOS
            // Si tu controlador lanza la excepción SOLO cuando no hay datos:
            if (e.getMessage().contains("No hay eventos registrados")) { 
                 System.out.println("Servidor: Interceptada ExcepcionGeneral por falta de eventos. Devolviendo array vacío.");
                 return new DTEvento[0]; // Retorna array vacío en lugar de lanzar la excepción al cliente.
            }
            
            // Si es cualquier otra ExcepcionGeneral, lánzala.
            throw e; 
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }
    
    @WebMethod
    public String[] listarCategorias() {
        List<String> categorias = controladorE.listarCategorias();
        return categorias.toArray(new String[0]);
    }
    
    @WebMethod
    public DTUsuario[] listarUsuarios() {
        Set<DTUsuario> usuarios = Fabrica.getInstance().getIControladorUsuario().listarUsuarios();
        return usuarios.toArray(new DTUsuario[0]);
    }

    @WebMethod
    public DTUsuario[] listarAsistentes() {
        Set<DTUsuario> asistente = Fabrica.getInstance().getIControladorUsuario().listarAsistentes();
        return asistente.toArray(new DTUsuario[0]);
    }
    
    @WebMethod
    public DTInstitucion[] listarInstituciones() {
        Set<DTInstitucion> instituciones = Fabrica.getInstance().getIControladorUsuario().listarInstituciones();
        return instituciones.toArray(new DTInstitucion[0]);
    }

    @WebMethod
    public DTEdicionEvento[] listarEdicionesOrganizadorEvento(
    		@WebParam(name = "evento") String evento,
    		@WebParam(name = "nickname") String nickname
    		) throws ExcepcionGeneral {
    	try {
            IControladorEvento ctrl = Fabrica.getInstance().getIControladorEvento();
            Set<DTEdicionEvento> ediciones = ctrl.listarEdicionesOrganizadorEvento(evento, nickname);
            return ediciones.toArray(new DTEdicionEvento[0]);

        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }

    @WebMethod
    public DTTipoRegistro[] listarTiposRegistro(
            @WebParam(name = "evento") String evento,
            @WebParam(name = "edicion") String edicion) throws ExcepcionGeneral {
        try {
            Set<DTTipoRegistro> tipos = Fabrica.getInstance().getIControladorEvento().listarTiposRegistro(evento, edicion);
            return tipos.toArray(new DTTipoRegistro[0]);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }
    
    @WebMethod
    public DTUsuario[] listarOrganizadores() throws ExcepcionGeneral {
        try {
            Set<DTUsuario> organizadores = Fabrica.getInstance().getIControladorUsuario().listarOrganizadores();
            return organizadores.toArray(new DTUsuario[0]);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }
    
    
    //carga de datos
    @WebMethod
    public String cargarDatos() {
        try {
            IControladorEvento ice = Fabrica.getInstance().getIControladorEvento();
            IControladorUsuario icu = Fabrica.getInstance().getIControladorUsuario();

            carga.cargaDeDatos cd = new carga.cargaDeDatos(icu, ice);
            cd.cargarDatos();

            return "Datos cargados correctamente.";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error al cargar los datos: " + e.getMessage();
        }
    }
    
    @WebMethod
    public DTUsuario consultarUsuario(@WebParam(name = "nickname") String nickname) throws ExcepcionGeneral {
        return controladorU.consultarUsuario(nickname);
    }
    
    @WebMethod
    public DTEdicionEvento[] listarEdicionesOrganizador(@WebParam(name = "nickname") String nickname) throws ExcepcionGeneral {
        Set<DTEdicionEvento> edicionesSet = controladorE.listarEdicionesOrganizador(nickname);
        if (edicionesSet == null) {
            return new DTEdicionEvento[0];
        }

        List<DTEdicionEvento> ediciones = new ArrayList<>(edicionesSet);

        // Ordenar de más reciente a más antigua según fechaAlta
        ediciones.sort((e1, e2) -> e2.getFechaAlta().compareTo(e1.getFechaAlta()));

        return ediciones.toArray(new DTEdicionEvento[0]);
    }

    @WebMethod
     public DTEdicionEvento[] listarEdicionesDeEvento(@WebParam(name = "nombreEvento") String nombreEvento) throws ExcepcionGeneral {
        Set<DTEdicionEvento> edicionesSet = controladorE.listarEdiciones(nombreEvento);
        
        // 1. Manejo de resultado nulo/vacío (siempre devuelve array vacío)
        // El controlador ahora garantiza que no es null, pero mantenemos el chequeo por seguridad.
        if (edicionesSet == null || edicionesSet.isEmpty()) { 
            return new DTEdicionEvento[0];
        }

        List<DTEdicionEvento> ediciones = new ArrayList<>(edicionesSet);

        // 2. Ordenamiento
        ediciones.sort((e1, e2) -> e1.getNombre().compareTo(e2.getNombre()));

        // 3. Devolver como array
        return ediciones.toArray(new DTEdicionEvento[0]);
    }


    @WebMethod
    public DTPatrocinio[] listarPatrocinios(
            @WebParam(name = "nombreEvento") String nombreEvento,
            @WebParam(name = "nombreEdicion") String nombreEdicion) throws ExcepcionGeneral {
        
        // Si tienes placeholders en el servidor, este chequeo es útil
        if (nombreEdicion == null || nombreEdicion.startsWith("No hay") || nombreEdicion.startsWith("Seleccione")) {
            return new DTPatrocinio[0];
        }
        
        try {
            Set<DTPatrocinio> patrociniosSet = controladorE.listarPatrocinios(nombreEvento, nombreEdicion);
            
            if (patrociniosSet == null || patrociniosSet.isEmpty()) {
                return new DTPatrocinio[0];
            }

            List<DTPatrocinio> patrocinios = new ArrayList<>(patrociniosSet);
            // ... (Ordenamiento) ...
            
            return patrocinios.toArray(new DTPatrocinio[0]);
            
        } catch (ExcepcionGeneral e) {
            // ✅ CORRECCIÓN CLAVE: Capturamos CUALQUIER ExcepcionGeneral (incluyendo 'no existe') 
            // y devolvemos un array vacío, evitando la ruptura SOAP.
            System.out.println("Servidor: Excepción de negocio interceptada en listarPatrocinios: " + e.getMessage());
            return new DTPatrocinio[0];
            
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }







    @WebMethod
    public String obtenerEventoDeEdicion(@WebParam(name = "nombreEdicion") String nombreEdicion) throws ExcepcionGeneral {
        return controladorE.obtenerEventoDeEdicion(nombreEdicion);
    }
    
    @WebMethod
    public DTEdicionEvento obtenerEdicion(
    		@WebParam(name = "nombreEvento") String nombreEvento,
    		@WebParam(name = "nombreEdicion") String nombreEdicion) {
    	return controladorE.obtenerEdicion(nombreEvento, nombreEdicion);
    }
    
    @WebMethod
    public boolean registrarAsistente(@WebParam(name = "nickname") String nickname,
    		@WebParam(name = "nombreEvento") String nombreEvento,
    		@WebParam(name = "nombreEdicion") String nombreEdicion,
    		@WebParam(name ="nombreTipoRegistro") String nombreTipoRegistro,
    		@WebParam(name = "codigoPatrocinio") String codigoPatrocinio) {
    	return controladorE.registrarAsistente(nickname, nombreEvento, nombreEdicion, nombreTipoRegistro, codigoPatrocinio);
    			
    }
    @WebMethod
    public DTRegistro[] getRegistrosAsistente(@WebParam(name = "nickname") String nickname) throws ExcepcionGeneral {
        List<DTRegistro> registros = controladorU.getRegistrosAsistente(nickname);
        if (registros == null) {
            return new DTRegistro[0];
        }

        // Ordenar de más reciente a más antiguo
        registros.sort((r1, r2) -> r2.getFecha().compareTo(r1.getFecha()));

        return registros.toArray(new DTRegistro[0]);
    }
    
    @WebMethod
    public DTEvento[] listarEventosPorCategoria(@WebParam(name = "categoria") String categoria) throws ExcepcionGeneral {
    	List<DTEvento> eventos = controladorE.listarEventosPorCategoria(categoria);
        if (eventos == null) {
            return new DTEvento[0];
        }

        return eventos.toArray(new DTEvento[0]);
    }

    @WebMethod
    public void incluirTiposExtras(
            DTAsistente a,
            DTOrganizador o,
            DTEdicionEvento e,
            DTRegistro r
    ) {
        // Este método no hace nada.
        // Solo sirve para que JAXB incluya estos tipos en el WSDL.
    }
    
    @WebMethod
    public String obtenerFechaNacimiento(@WebParam(name = "nickname") String nickname)
            throws ExcepcionGeneral {
        DTUsuario u = Fabrica.getInstance().getIControladorUsuario().consultarUsuario(nickname);
        if (u instanceof DTAsistente) {
            LocalDate f = ((DTAsistente) u).getFechaNac();
            return (f != null) ? f.toString() : "";
        }
        return "";
    }

    @WebMethod
    public String obtenerFechaPatrocinio(
            @WebParam(name = "nombreEvento") String nombreEvento,
            @WebParam(name = "nombreEdicion") String nombreEdicion,
            @WebParam(name = "codigoPatrocinio") String codigoPatrocinio) throws ExcepcionGeneral {
        
        // 1. Obtener la interfaz del controlador
        IControladorEvento controlador = Fabrica.getInstance().getIControladorEvento();

        // 2. Listar todos los patrocinios para la edición (usando la función existente)
        Set<DTPatrocinio> patrocinios = controlador.listarPatrocinios(nombreEvento, nombreEdicion);
        
        // 3. Recorrer el Set hasta encontrar el DTPatrocinio con el código coincidente
        for (DTPatrocinio dtPatrocinio : patrocinios) {
            if (dtPatrocinio.getCodigo() != null && dtPatrocinio.getCodigo().equals(codigoPatrocinio)) {
                
                // 4. Retornar la fecha de alta como String
                // Asumiendo que DTPatrocinio tiene un campo fechaAlta (LocalDate o String)
                // y que la clase DTPatrocinio tiene un método getFechaAlta() que devuelve la fecha como LocalDate,
                // si es LocalDate se le hace toString().
                if (dtPatrocinio.getFecha() != null) {
                    return dtPatrocinio.getFecha().toString();
                }
            }
        }
        
        // Si no se encuentra o la fecha es null
        return null;
    }
    
    @WebMethod
    public String obtenerFechaRegistro(
            @WebParam(name = "nickname") String nickname,
            @WebParam(name = "nombreEdicion") String nombreEdicion) throws ExcepcionGeneral {

        List<DTRegistro> registros = Fabrica.getInstance().getIControladorUsuario().getRegistrosAsistente(nickname);

        for (DTRegistro r : registros) {
            if (r.getEdicion() != null && r.getEdicion().getNombre().equals(nombreEdicion)) {
                if (r.getFecha() != null)
                    return r.getFecha().toString();
            }
        }

        return "";
    }

    @WebMethod
    public String obtenerFechaAltaEvento(
            @WebParam(name = "nombreEvento") String nombreEvento) throws ExcepcionGeneral {

        DTEvento ev = Fabrica.getInstance().getIControladorEvento()
                .consultarEvento(nombreEvento);

        if (ev != null && ev.getFecha() != null)
            return ev.getFecha().toString();

        return "";
    }
    
    @WebMethod
    public String obtenerFechaAltaEdicion(
            @WebParam(name = "nombreEvento") String nombreEvento,
            @WebParam(name = "nombreEdicion") String nombreEdicion) throws ExcepcionGeneral {

        DTEdicionEvento ed = Fabrica.getInstance().getIControladorEvento()
                .consultarEdicionEvento(nombreEvento, nombreEdicion);

        if (ed != null && ed.getFechaAlta() != null)
            return ed.getFechaAlta().toString();

        return "";
    }

    @WebMethod
    public String obtenerFechaInicioEdicion(
            @WebParam(name = "nombreEvento") String nombreEvento,
            @WebParam(name = "nombreEdicion") String nombreEdicion) throws ExcepcionGeneral {

        DTEdicionEvento ed = Fabrica.getInstance().getIControladorEvento()
                .consultarEdicionEvento(nombreEvento, nombreEdicion);

        if (ed != null && ed.getFechaInicio() != null)
            return ed.getFechaInicio().toString();

        return "";
    }

    @WebMethod
    public String obtenerFechaFinEdicion(
            @WebParam(name = "nombreEvento") String nombreEvento,
            @WebParam(name = "nombreEdicion") String nombreEdicion) throws ExcepcionGeneral {

        DTEdicionEvento ed = Fabrica.getInstance().getIControladorEvento()
                .consultarEdicionEvento(nombreEvento, nombreEdicion);

        if (ed != null && ed.getFechaFin() != null)
            return ed.getFechaFin().toString();

        return "";
    }
    
    @WebMethod
    public void modificarNombre(
            @WebParam(name = "nickname") String nickname,
            @WebParam(name = "nombre") String nombre)
            throws ExcepcionGeneral {
        controladorU.modificarNombre(nickname, nombre);
    }

    @WebMethod
    public void modificarApellido(
            @WebParam(name = "nickname") String nickname,
            @WebParam(name = "apellido") String apellido)
            throws ExcepcionGeneral {
        controladorU.modificarApellido(nickname, apellido);
    }

    @WebMethod
    public void modificarDescripcion(
            @WebParam(name = "nickname") String nickname,
            @WebParam(name = "descripcion") String descripcion)
            throws ExcepcionGeneral {
        controladorU.modificarDescripcion(nickname, descripcion);
    }

    @WebMethod
    public void modificarLinkWeb(
            @WebParam(name = "nickname") String nickname,
            @WebParam(name = "linkWeb") String linkWeb)
            throws ExcepcionGeneral {
        controladorU.modificarLinkWeb(nickname, linkWeb);
    }

    @WebMethod
    public void modificarImagen(
            @WebParam(name = "nickname") String nickname,
            @WebParam(name = "imagenUrl") String imagenUrl)
            throws ExcepcionGeneral {
        controladorU.modificarImagen(nickname, imagenUrl);
    }

    @WebMethod
    public void modificarPassword(
            @WebParam(name = "nickname") String nickname,
            @WebParam(name = "passwordActual") String passwordActual,
            @WebParam(name = "passwordNueva") String passwordNueva,
            @WebParam(name = "passwordConfirmar") String passwordConfirmar)
            throws ExcepcionGeneral {
        controladorU.modificarPassword(nickname, passwordActual, passwordNueva, passwordConfirmar);
    }
    
    @WebMethod
    public void modificarFechaNac(
            @WebParam(name = "nickname") String nickname,
            @XmlJavaTypeAdapter(LocalDateAdapter.class) LocalDate fechaNac)
            throws ExcepcionGeneral {

        try {
            System.out.println("[Publicador] modificarFechaNac() -> " + nickname + " : " + fechaNac);
            IControladorUsuario controladorU = Fabrica.getInstance().getIControladorUsuario();
            controladorU.modificarFechaNac(nickname, fechaNac);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }

    
    
    //login 
    @WebMethod
    public DTUsuario iniciarSesion(
            @WebParam(name = "login") String login,
            @WebParam(name = "password") String password) throws ExcepcionGeneral {

        try {
            System.out.println("[Publicador] iniciarSesion() login=" + login);
            IControladorUsuario controladorU = Fabrica.getInstance().getIControladorUsuario();
            return controladorU.iniciarSesion(login, password);
        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }
    //CONSULTAS
    @WebMethod
    public DTEdicionEvento consultarEdicionEvento(
    		@WebParam(name = "eventoNombre") String eventoNombre, 
    		@WebParam(name = "edicionNombre") String edicionNombre) throws ExcepcionGeneral {
    	 try {
             System.out.println("[Publicador] consultarEdicionEvento() -> " + edicionNombre);
             IControladorEvento controladorE = Fabrica.getInstance().getIControladorEvento();
             return controladorE.consultarEdicionEvento(eventoNombre, edicionNombre);
    	 } catch (ExcepcionGeneral e) {
             throw e;
         } catch (Exception e) {
             e.printStackTrace();
             throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
         }
    }
    
    @WebMethod
    public DTRegistro[] obtenerRegistrosPorAsistente(
            @WebParam(name = "eventoNombre") String nombreEvento,
            @WebParam(name = "edicionNombre") String edicionNombre
    ) throws ExcepcionGeneral {
        try {
            IControladorEvento controladorE = Fabrica.getInstance().getIControladorEvento();
            Map<String, DTRegistro> registrosMap = controladorE.obtenerRegistrosPorAsistente(nombreEvento, edicionNombre);
            if (registrosMap == null || registrosMap.isEmpty()) {
                return new DTRegistro[0]; 
            }
            List<DTRegistro> registrosList = new ArrayList<>(registrosMap.values());
            return registrosList.toArray(new DTRegistro[0]);

        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }

    
    @WebMethod
    public void altaAsistente(
            @WebParam(name = "nickname") String nickname,
            @WebParam(name = "nombre") String nombre,
            @WebParam(name = "email") String email,
            @WebParam(name = "password") String password,
            @WebParam(name = "imagenUrl") String imagenUrl,
            @WebParam(name = "apellido") String apellido,
            @XmlJavaTypeAdapter(LocalDateAdapter.class) LocalDate fecha,
            @WebParam(name = "nombreInstitucion") String nombreInstitucion)
            throws ExcepcionGeneral {
        try {
            controladorU.altaAsistente(nickname, nombre, email, password, imagenUrl, apellido, fecha, nombreInstitucion);
        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }

    @WebMethod
    public void altaOrganizador(
            @WebParam(name = "nickname") String nickname,
            @WebParam(name = "nombre") String nombre,
            @WebParam(name = "email") String email,
            @WebParam(name = "password") String password,
            @WebParam(name = "imagenUrl") String imagenUrl,
            @WebParam(name = "linkWeb") String linkWeb,
            @WebParam(name = "descripcion") String descripcion)
            throws ExcepcionGeneral {
        try {
            controladorU.altaOrganizador(nickname, nombre, email, password, imagenUrl, linkWeb, descripcion);
        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }

    @WebMethod
    public boolean existeNickname(@WebParam(name = "nickname") String nickname) {
        try {
            return controladorU.existeNickname(nickname);
        } catch (Exception e) {
            return false;
        }
    }

    @WebMethod
    public boolean existeEmail(@WebParam(name = "email") String email) {
        try {
            return controladorU.existeEmail(email);
        } catch (Exception e) {
            return false;
        }
    }

    //ALTAS
    
    //altaEvento
    @WebMethod
    public void altaEvento(
            @WebParam(name = "nombre") String nombre,
            @WebParam(name = "sigla") String sigla,
            @WebParam(name = "descripcion") String descripcion,
            @XmlJavaTypeAdapter(LocalDateAdapter.class) LocalDate fecha,
            @WebParam(name = "imagenUrl") String imagenUrl,
            @WebParam(name = "categorias") String[] categorias)
            throws ExcepcionGeneral {

        try {
            System.out.println("[Publicador] altaEvento() -> " + nombre);
            IControladorEvento controladorE = Fabrica.getInstance().getIControladorEvento();
            controladorE.altaEvento(nombre, sigla, descripcion, fecha, imagenUrl, Arrays.asList(categorias));
        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }
    
    @WebMethod
    public void altaEdicionEvento(
            @WebParam(name = "nombreEvento") String nombreEvento,
            @WebParam(name = "nombreEdicion") String nombreEdicion,
            @WebParam(name = "sigla") String sigla,
            @WebParam(name = "fechaAlta") String fechaAltaISO,
            @WebParam(name = "fechaInicio") String fechaInicioISO,
            @WebParam(name = "fechaFin") String fechaFinISO,
            @WebParam(name = "ciudad") String ciudad,
            @WebParam(name = "pais") String pais,
            @WebParam(name = "organizador") String organizadorNick,
            @WebParam(name = "imagenUrl") String imagenUrl
    ) throws ExcepcionGeneral {

        try {
            IControladorEvento controladorE = Fabrica.getInstance().getIControladorEvento();
            LocalDate fechaAlta = LocalDate.parse(fechaAltaISO);
            LocalDate fechaInicio = LocalDate.parse(fechaInicioISO);
            LocalDate fechaFin = LocalDate.parse(fechaFinISO);

            controladorE.altaEdicionEvento(nombreEvento,nombreEdicion,sigla,fechaAlta,fechaInicio,fechaFin,ciudad,pais,organizadorNick,new java.util.HashMap<>(),imagenUrl);
            System.out.println("[Publicador] altaEdicionEvento() -> " + nombreEdicion);

        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }
    
    @WebMethod
    public void altaInstitucion(
    		 @WebParam(name = "nombreInstitucion") String nombreInstitucion,
             @WebParam(name = "descripcion") String descripcion,
             @WebParam(name = "sitioweb") String sitioweb
    ) throws ExcepcionGeneral{
    	try {
    		IControladorUsuario controladorU = Fabrica.getInstance().getIControladorUsuario();
    		controladorU.altaInstitucion(nombreInstitucion, descripcion, sitioweb);
    	} catch (ExcepcionGeneral e) {
    		throw e;
    	} catch (Exception e) {
    		
    	}
    	
    }
    
    @WebMethod
    public void altaPatrocinio(
            @WebParam(name = "nombreEvento") String nombreEvento,
            @WebParam(name = "nombreEdicion") String nombreEdicion,
            @WebParam(name = "nombreInstitucion") String nombreInstitucion,
            @WebParam(name = "nivel") String nivel,
            @WebParam(name = "aporteEconomico") float aporteEconomico,
            @WebParam(name = "nombreTipoRegistro") String nombreTipoRegistro,
            @WebParam(name = "cantRegistros") int cantRegistros,
            @WebParam(name = "codPatrocinio") String codPatrocinio
    ) throws ExcepcionGeneral {

        try {
            NivelDePatrocinio nivelEnum = NivelDePatrocinio.valueOf(nivel);
            IControladorEvento ctrl = Fabrica.getInstance().getIControladorEvento();
            ctrl.altaPatrocinio(nombreEvento, nombreEdicion, nombreInstitucion, nivelEnum,
                    aporteEconomico, nombreTipoRegistro, cantRegistros, codPatrocinio);
            System.out.println("[Publicador] altaPatrocinio() -> " + codPatrocinio);
        } catch (IllegalArgumentException e) {
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }
    
    @WebMethod
    public void altaTipoDeRegistro(
            @WebParam(name = "nombreEvento") String nombreEvento,
            @WebParam(name = "nombreEdicion") String nombreEdicion,
            @WebParam(name = "nombreTipo") String nombreTipo,
            @WebParam(name = "descripcion") String descripcion,
            @WebParam(name = "costo") float costo,
            @WebParam(name = "cupo") int cupo
    ) throws ExcepcionGeneral {
        try {
            IControladorEvento controladorE = Fabrica.getInstance().getIControladorEvento();
            controladorE.altaTipoDeRegistro(nombreEvento, nombreEdicion, nombreTipo, descripcion, costo, cupo);
            System.out.println("[Publicador] altaTipoDeRegistro() -> " + nombreTipo);
        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }
    
    @WebMethod
    public DTEdicionEvento[] listarEdicionesIngresadas(@WebParam(name = "nombreEvento") String nombreEvento)
            throws ExcepcionGeneral {
        try {
            IControladorEvento ctrl = Fabrica.getInstance().getIControladorEvento();
            Set<DTEdicionEvento> ediciones = ctrl.listarEdicionesIngresadas(nombreEvento);
            return ediciones.toArray(new DTEdicionEvento[0]);
        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }

    @WebMethod
    public void cambiarEstadoConfirmada(
            @WebParam(name = "nombreEvento") String nombreEvento,
            @WebParam(name = "nombreEdicion") String nombreEdicion) throws ExcepcionGeneral {
        try {
            Fabrica.getInstance().getIControladorEvento().cambiarEstadoConfirmada(nombreEvento, nombreEdicion);
        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }

    @WebMethod
    public void cambiarEstadoRechazada(
            @WebParam(name = "nombreEvento") String nombreEvento,
            @WebParam(name = "nombreEdicion") String nombreEdicion) throws ExcepcionGeneral {
        try {
            Fabrica.getInstance().getIControladorEvento().cambiarEstadoRechazada(nombreEvento, nombreEdicion);
        } catch (ExcepcionGeneral e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new ExcepcionGeneral(ExcepcionGeneral.TipoError.DATOS_INVALIDOS);
        }
    }   

}
