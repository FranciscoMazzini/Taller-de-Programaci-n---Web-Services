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
import java.util.List;
import java.util.UUID;

import servidor.DtUsuario;
import servidor.Publicador;
import servidor.DtInstitucion;
import servicios.ProveedorPublicador;


@WebServlet("/registro")
@MultipartConfig
public class RegistroServlet extends HttpServlet {
  private static final long serialVersionUID = 1L;


  public RegistroServlet() {
    super();
  }

  protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
    List<DtInstitucion> instituciones = port.listarInstituciones().getItem();
    request.setAttribute("instituciones", instituciones);
    request.getRequestDispatcher("/registro.jsp").forward(request, response);
  }

  protected void doPost(HttpServletRequest request, HttpServletResponse response)
	      throws ServletException, IOException {
	    String tipoUsuario = request.getParameter("tipoUsuario");
	    String nickname = request.getParameter("nickname");
	    String nombre = request.getParameter("nombre");
	    String correo = request.getParameter("correo");
	    String contrasena = request.getParameter("password");

	    try {
	      Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
	      String imagenUrl = "";
	      Part archivoParte = request.getPart("imagen");
	      
	      if (archivoParte != null && archivoParte.getSize() > 0) {
	        String nombreArchivoOriginal = Paths.get(archivoParte.getSubmittedFileName()).getFileName().toString();
	        String extension = "";
	        int iterador = nombreArchivoOriginal.lastIndexOf('.');
	        if (iterador > 0)
	          extension = nombreArchivoOriginal.substring(iterador);
	        
	        String idUnico = UUID.randomUUID().toString();
	        String nombreArchivo = nickname + "_" + idUnico + extension;

	        // 1. Definir rutas
	        String directorioSubidasWeb = getServletContext().getRealPath("/img/");
	        Path rutaArchivoWeb = Paths.get(directorioSubidasWeb, nombreArchivo);
	        
	        // 2. Definir la ruta del Movil Dinámico (asumiendo estructura /tpgr16/MovilDinamicoWS)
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
	      }

	      if ("asistente".equals(tipoUsuario)) {
	        String apellido = request.getParameter("apellido");
	        String fechaNacimientoStr = request.getParameter("fechaNacimiento");
	        LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoStr);
	        String institucion = request.getParameter("institucion");
	        port.altaAsistente(nickname, nombre, correo, contrasena, imagenUrl, apellido, fechaNacimiento.toString(), institucion);
	      } else if ("organizador".equals(tipoUsuario)) {
	        String descripcion = request.getParameter("descripcion");
	        String web = request.getParameter("web");
	        port.altaOrganizador(nickname, nombre, correo, contrasena, imagenUrl, web, descripcion);
	      }

	      DtUsuario usuario = port.iniciarSesion(nickname, contrasena);
	      HttpSession sesion = request.getSession(true);
	      sesion.setAttribute("usuario_logueado", usuario);

	      response.sendRedirect(request.getContextPath() + "/");

	    } catch (servidor.ExcepcionGeneral_Exception e) {
	      request.setAttribute("error", e.getMessage());

	      request.setAttribute("nickname", request.getParameter("nickname"));
	      request.setAttribute("nombre", request.getParameter("nombre"));
	      request.setAttribute("correo", request.getParameter("correo"));
	      request.setAttribute("tipoUsuario", request.getParameter("tipoUsuario"));
	      request.setAttribute("apellido", request.getParameter("apellido"));
	      request.setAttribute("fechaNacimiento", request.getParameter("fechaNacimiento"));
	      request.setAttribute("descripcion", request.getParameter("descripcion"));
	      request.setAttribute("web", request.getParameter("web"));
	      request.setAttribute("institucion", request.getParameter("institucion"));

	      Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
	      List<DtInstitucion> instituciones = port.listarInstituciones().getItem();
	      request.setAttribute("instituciones", instituciones);
	      request.getRequestDispatcher("/registro.jsp").forward(request, response);
	    }
	  }
  
}
