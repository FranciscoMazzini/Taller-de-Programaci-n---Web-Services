package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.UUID;

import servidor.Publicador;
import servicios.ProveedorPublicador;
import servidor.DtUsuario;
import servidor.DtAsistente;
import servidor.DtOrganizador;
import servidor.ExcepcionGeneral_Exception;

@WebServlet("/modificarPerfil")
@MultipartConfig
public class ModificarPerfilServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        DtUsuario usuario = (DtUsuario) session.getAttribute("usuario_logueado");
        request.setAttribute("usuario", usuario);

        String returnUrl = request.getParameter("returnUrl") != null ? request.getParameter("returnUrl") : "perfil";
        request.setAttribute("returnUrl", returnUrl);

        request.getRequestDispatcher("/modificarPerfil.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        DtUsuario usuario = (DtUsuario) session.getAttribute("usuario_logueado");
        request.setAttribute("usuario", usuario);

        String nickname = usuario.getNickname();
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String fechaNac = request.getParameter("fechaNac");
        String descripcion = request.getParameter("descripcion");
        String linkWeb = request.getParameter("linkWeb");

        String passwordActual = request.getParameter("password_actual");
        String passwordNueva = request.getParameter("password_nueva");
        String passwordConfirmar = request.getParameter("password_confirmar");

        String mensajeError = null;
        String mensajeExito = null;
        String imagenUrl = null;

        Part archivoParte = request.getPart("imagen");
        if (archivoParte != null && archivoParte.getSize() > 0) {
            String nombreArchivoOriginal = Paths.get(archivoParte.getSubmittedFileName()).getFileName().toString();
            String extension = "";
            int index = nombreArchivoOriginal.lastIndexOf('.');
            if (index > 0) {
                extension = nombreArchivoOriginal.substring(index);
            }

            String idUnico = UUID.randomUUID().toString();
            String nombreArchivo = nickname + "_" + idUnico + extension;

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
        }

        try {
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            if (nombre != null && !nombre.isEmpty()) {
                port.modificarNombre(nickname, nombre);
            }

            if (imagenUrl != null) {
                port.modificarImagen(nickname, imagenUrl);
            }

            if (usuario instanceof DtAsistente) {
                if (apellido != null && !apellido.isEmpty()) {
                    port.modificarApellido(nickname, apellido);
                }
                if (fechaNac != null && !fechaNac.isEmpty()) {
                    port.modificarFechaNac(nickname, fechaNac);
                }

            } else if (usuario instanceof DtOrganizador) {
                if (descripcion != null && !descripcion.isEmpty()) {
                    port.modificarDescripcion(nickname, descripcion);
                }
                if (linkWeb != null && !linkWeb.isEmpty()) {
                    port.modificarLinkWeb(nickname, linkWeb);
                }
            }

            if (passwordActual != null && !passwordActual.isEmpty()
                    && passwordNueva != null && !passwordNueva.isEmpty()) {

                if (!usuario.getPassword().equals(passwordActual)) {
                    mensajeError = "La contraseña actual es incorrecta.";
                } else if (!passwordNueva.equals(passwordConfirmar)) {
                    mensajeError = "La confirmación de la nueva contraseña no coincide.";
                } else {
                    port.modificarPassword(nickname, passwordActual, passwordNueva, passwordConfirmar);
                    mensajeExito = "Contraseña cambiada correctamente.";
                }
            }

            DtUsuario usuarioActualizado = port.consultarUsuario(nickname);
            session.setAttribute("usuario_logueado", usuarioActualizado);
            request.setAttribute("usuario", usuarioActualizado);

        } catch (ExcepcionGeneral_Exception e) {
            mensajeError = e.getMessage();
        }

        if (mensajeError == null) {
            String destino = request.getParameter("returnUrl") != null
                    ? request.getParameter("returnUrl")
                    : "perfil";
            response.sendRedirect(destino + "?nickname=" + usuario.getNickname());
        } else {
            request.setAttribute("exito", mensajeExito);
            request.setAttribute("error", mensajeError);
            request.getRequestDispatcher("/modificarPerfil.jsp").forward(request, response);
        }
    }
}

