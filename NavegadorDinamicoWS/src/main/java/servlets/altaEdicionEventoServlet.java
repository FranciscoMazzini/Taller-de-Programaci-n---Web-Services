package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.Collections;

import servidor.Publicador;
import servicios.ProveedorPublicador;
import servidor.DtEvento;
import servidor.DtUsuario;
import servidor.ExcepcionGeneral_Exception;
import servidor.DtEventoArray;

@WebServlet("/altaEdicionEventoServlet")
@MultipartConfig
public class altaEdicionEventoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public altaEdicionEventoServlet() {
        super();
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            // Nadie logueado
            response.sendRedirect("login.jsp");
            return;
        }
       
        try {
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            DtEventoArray wrapper = port.listarEventos();
            DtEvento[] eventosArray = (wrapper != null && wrapper.getItem() != null)
                    ? wrapper.getItem().toArray(new DtEvento[0])
                    : new DtEvento[0];

            List<String> nombreEventos = new ArrayList<>();
            for (DtEvento dt : eventosArray) {
                nombreEventos.add(dt.getNombre());
            }
            Collections.sort(nombreEventos, String.CASE_INSENSITIVE_ORDER);

            request.setAttribute("eventos", nombreEventos);

        } catch (Exception e) {
            request.setAttribute("error", "Error obteniendo eventos: " + e.getMessage());
            e.printStackTrace();
        }
        request.getRequestDispatcher("/altaEdicionEvento.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        DtUsuario user = (DtUsuario) session.getAttribute("usuario_logueado");

        String evento = request.getParameter("eventos");
        String nombre = request.getParameter("nombre");
        String sigla = request.getParameter("sigla");
        String fechaini = request.getParameter("fechainicio");
        String fechafin = request.getParameter("fechafin");
        String pais = request.getParameter("pais");
        String ciudad = request.getParameter("ciudad");

        String imagenUrl = null;
        Part archivoParte = request.getPart("imgEdEvento");
        String videoUrl = request.getParameter("videoUrl");

        if (archivoParte != null && archivoParte.getSize() > 0) {
            String nombreArchivoOriginal = Paths.get(archivoParte.getSubmittedFileName()).getFileName().toString();
            String extension = "";
            int index = nombreArchivoOriginal.lastIndexOf('.');
            if (index > 0) {
                extension = nombreArchivoOriginal.substring(index);
            }
            String idUnico = UUID.randomUUID().toString();
            String nombreArchivo = "edicion_" + idUnico + extension;

            // 1. Definir rutas
            String directorioSubidasWeb = getServletContext().getRealPath("/img/");
            Path rutaArchivoWeb = Paths.get(directorioSubidasWeb, nombreArchivo);

            // 2. Definir la ruta del Movil Dinámico (Ruta Hermana)
            Path currentProjectPath = Paths.get(System.getProperty("user.dir"));
            Path raizTpgr16 = currentProjectPath.getParent(); 
            Path rutaDestinoMovil = raizTpgr16.resolve("MovilDinamicoWS")
                                              .resolve("src")
                                              .resolve("main")
                                              .resolve("webapp")
                                              .resolve("img")
                                              .resolve(nombreArchivo);

            // A. Guardar primero en la Web App (rutaArchivoWeb)
            try (InputStream contenidoArchivo = archivoParte.getInputStream()) {
                Files.copy(contenidoArchivo, rutaArchivoWeb, StandardCopyOption.REPLACE_EXISTING);
            }
            
            // B. Copiar el archivo guardado (desde el disco) a la App Móvil
            try {
                Files.createDirectories(rutaDestinoMovil.getParent());
                Files.copy(rutaArchivoWeb, rutaDestinoMovil, StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception copyEx) {
                 System.err.println("Advertencia: No se pudo copiar el archivo a MovilDinamicoWS: " + copyEx.getMessage());
            }

            // 3. Crear URL ABSOLUTA para el Web Service
            String esquema = request.getScheme();
            String host = request.getServerName();
            int puerto = request.getServerPort();
            String contexto = request.getContextPath();
            
            String baseUrl = esquema + "://" + host + ":" + puerto + contexto + "/";
            imagenUrl = baseUrl + "img/" + nombreArchivo;
            
        } else {
            imagenUrl = "img/default.jpg";
        }

        try {
            if (fechaini == null || fechaini.isEmpty() ||
                fechafin == null || fechafin.isEmpty()) {
                throw new Exception("Debe ingresar las fechas de inicio y fin.");
            }

            String fechaAlta = LocalDate.now().toString();
            String fechaInicio = LocalDate.parse(fechaini).toString();
            String fechaFin = LocalDate.parse(fechafin).toString();

            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
            port.altaEdicionEvento(evento,nombre,sigla,fechaAlta,fechaInicio,fechaFin,ciudad,pais,user.getNickname(),imagenUrl, videoUrl);

            request.setAttribute("exito", "¡Edición '" + nombre + "' creada con éxito!");

        } catch (ExcepcionGeneral_Exception e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("eventoSeleccionado", evento);
            request.setAttribute("nombreIngresado", nombre);
            request.setAttribute("siglaIngresada", sigla);
            request.setAttribute("fechaIniIngresada", fechaini);
            request.setAttribute("fechaFinIngresada", fechafin);
            request.setAttribute("paisIngresado", pais);
            request.setAttribute("ciudadIngresada", ciudad);
            e.printStackTrace();
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            e.printStackTrace();
        }
        
        try {
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
            DtEventoArray wrapper = port.listarEventos();
            DtEvento[] eventosArray = (wrapper != null && wrapper.getItem() != null)
                    ? wrapper.getItem().toArray(new DtEvento[0])
                    : new DtEvento[0];

            List<String> nombreEventos = new ArrayList<>();
            for (DtEvento dt : eventosArray) {
                nombreEventos.add(dt.getNombre());
            }
            Collections.sort(nombreEventos, String.CASE_INSENSITIVE_ORDER);
            request.setAttribute("eventos", nombreEventos);

        } catch (Exception e) {
            request.setAttribute("eventos", List.of());
        }

        request.getRequestDispatcher("/altaEdicionEvento.jsp").forward(request, response);
	}
}