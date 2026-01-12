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
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import servidor.Publicador;
import servidor.ExcepcionGeneral_Exception;
import servicios.ProveedorPublicador;

import servidor.StringArray;

@WebServlet("/altaEventoServlet")
@MultipartConfig
public class altaEventoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public altaEventoServlet() {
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
            // Conexión al WS
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            // Llamar al WS para obtener categorías
            servidor.StringArray catWrapper = port.listarCategorias();
            String[] categorias = (catWrapper != null && catWrapper.getItem() != null)
                    ? catWrapper.getItem().toArray(new String[0])
                    : new String[0];

            request.setAttribute("categorias", List.of(categorias));
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error obteniendo categorías: " + e.getMessage());
        }
        request.getRequestDispatcher("/altaEvento.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String nombre = request.getParameter("nombre");
        String sigla = request.getParameter("sigla");
        String descripcion = request.getParameter("desc");
        String[] categorias = request.getParameterValues("categorias");

        if (nombre == null || nombre.trim().isEmpty() || sigla == null || sigla.trim().isEmpty()
                || descripcion == null || descripcion.trim().isEmpty() || categorias == null
                || categorias.length == 0) {
 
        	request.getRequestDispatcher("/altaEvento.jsp").forward(request, response);
            return;
        }

        String imagenUrl = null;
        Part archivoParte = request.getPart("imgEvento");

        if (archivoParte != null && archivoParte.getSize() > 0) {
            String nombreArchivoOriginal = Paths.get(archivoParte.getSubmittedFileName())
                    .getFileName().toString();
            String extension = "";
            int index = nombreArchivoOriginal.lastIndexOf('.');
            if (index > 0) {
                extension = nombreArchivoOriginal.substring(index);
            }
            String idUnico = UUID.randomUUID().toString();
            String nombreArchivo = "evento_" + idUnico + extension;

            String directorioSubidasWeb = getServletContext().getRealPath("/img/");
            Path rutaArchivoWeb = Paths.get(directorioSubidasWeb, nombreArchivo);

            Path currentProjectPath = Paths.get(System.getProperty("user.dir"));
            Path raizTpgr16 = currentProjectPath.getParent(); 
            Path rutaDestinoMovil = raizTpgr16.resolve("MovilDinamicoWS")
                                              .resolve("src")
                                              .resolve("main")
                                              .resolve("webapp")
                                              .resolve("img")
                                              .resolve(nombreArchivo);

            try (InputStream contenidoArchivo = archivoParte.getInputStream()) {
                Files.copy(contenidoArchivo, rutaArchivoWeb, StandardCopyOption.REPLACE_EXISTING);
            }
            
            try {
                Files.createDirectories(rutaDestinoMovil.getParent());
                Files.copy(rutaArchivoWeb, rutaDestinoMovil, StandardCopyOption.REPLACE_EXISTING);
            } catch (Exception copyEx) {
                 System.err.println("Advertencia: No se pudo copiar el archivo a MovilDinamicoWS: " + copyEx.getMessage());
            }

            String esquema = request.getScheme();
            String host = request.getServerName();
            int puerto = request.getServerPort();
            String contexto = request.getContextPath();
            
            String baseUrl = esquema + "://" + host + ":" + puerto + contexto + "/";
            imagenUrl = baseUrl + "img/" + nombreArchivo;
            
        } else {
            imagenUrl = "img/default.jpg";
        }

        StringArray categoriasArray = new StringArray();
        if (categorias != null) {
            categoriasArray.getItem().addAll(Arrays.asList(categorias));
        }

        try {
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            LocalDate fechaAlta = LocalDate.now();
            String fechaISO = fechaAlta.toString();

            port.altaEvento(nombre, sigla, descripcion, fechaISO, imagenUrl, categoriasArray);

            request.setAttribute("exito", "¡Evento '" + nombre + "' creado con éxito!");
        } catch (ExcepcionGeneral_Exception e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("nombreIngresado", nombre);
            request.setAttribute("siglaIngresada", sigla);
            request.setAttribute("descIngresada", descripcion);
            e.printStackTrace();
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            e.printStackTrace();
        }
        
        try {
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
            servidor.StringArray catWrapper = port.listarCategorias();
            String[] catArr = (catWrapper != null && catWrapper.getItem() != null)
                    ? catWrapper.getItem().toArray(new String[0])
                    : new String[0];
            request.setAttribute("categorias", List.of(catArr));
        } catch (Exception e) {
            request.setAttribute("categorias", List.of());
        }

        request.getRequestDispatcher("/altaEvento.jsp").forward(request, response);
    }
}