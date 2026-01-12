package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import servidor.Publicador;
import servidor.PublicadorService;
import utils.paginacion.PaginacionConfig;
import servidor.ExcepcionGeneral_Exception;
import servidor.DtAsistente;
import servidor.DtEdicionEvento;
import servidor.DtEdicionEventoArray;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.DtRegistro;
import servidor.DtUsuario;
import servidor.EstadoEdicion;
import servidor.DtOrganizador;
import servidor.DtRegistroArray;
import servicios.ProveedorPublicador;


@WebServlet("/consultaRegistro")
public class hambConsultaRegistroServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public hambConsultaRegistroServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        DtUsuario usuarioSesion = (session != null) ? (DtUsuario) session.getAttribute("usuario_logueado") : null;

        if (usuarioSesion == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String nickname = request.getParameter("nickname");
        String edicionSeleccionada = request.getParameter("edicion");
        String consultar = request.getParameter("consultar");
        String confirmar = request.getParameter("confirmar");

        if (edicionSeleccionada != null) {
            request.setAttribute("edicionSeleccionada", edicionSeleccionada);
        }

        Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

        // Action: Confirmar Asistencia
        if ("1".equals(confirmar) && edicionSeleccionada != null && !edicionSeleccionada.isEmpty()) {
            try {
                port.confirmarAsistencia(usuarioSesion.getNickname(), edicionSeleccionada);
                request.setAttribute("successMessage", "Asistencia confirmada exitosamente para la edición: " + edicionSeleccionada);
            } catch (ExcepcionGeneral_Exception e) {
                request.setAttribute("error", "Error al confirmar asistencia: " + e.getMessage());
                e.printStackTrace();
            }
        }

        // Data fetching for display
        try {
            DtUsuario usuario;
            if (nickname != null && !nickname.isEmpty()) {
                usuario = port.consultarUsuario(nickname);
            } else {
                usuario = port.consultarUsuario(usuarioSesion.getNickname());
            }

            if (usuario == null) {
                response.sendRedirect("listarUsuarios");
                return;
            }

            request.setAttribute("usuario", usuario);
            Map<String, String> mapaEventoPorEdicion = new HashMap<>();
            List<DtRegistro> registros = new ArrayList<>();

            if (usuario instanceof DtAsistente) {
                DtAsistente asistente = (DtAsistente) usuario;
                servidor.DtRegistroArray wrapperRegistros = port.getRegistrosAsistente(asistente.getNickname());
                if (wrapperRegistros != null && wrapperRegistros.getItem() != null) {
                    registros.addAll(wrapperRegistros.getItem());
                }
                request.setAttribute("registros", registros);

                List<String> ediciones = new ArrayList<>();
                Map<String, String> mapaFechasRegistros = new HashMap<>();

                for (DtRegistro reg : registros) {
                    DtEdicionEvento edicion = reg.getEdicion();
                    ediciones.add(edicion.getNombre());
                    String eventoPadre = port.obtenerEventoDeEdicion(edicion.getNombre());
                    mapaEventoPorEdicion.put(edicion.getNombre(), eventoPadre);
                    String fechaRegistro = port.obtenerFechaRegistro(asistente.getNickname(), edicion.getNombre());
                    mapaFechasRegistros.put(edicion.getNombre(), fechaRegistro);
                }
                
                Collections.sort(ediciones, String.CASE_INSENSITIVE_ORDER);
                request.setAttribute("ediciones", ediciones);
                request.setAttribute("mapaFechasRegistros", mapaFechasRegistros);

                String fechaNac = port.obtenerFechaNacimiento(usuario.getNickname());
                request.setAttribute("fechaNacString", fechaNac);
            }
            
            request.setAttribute("mapaEventoPorEdicion", mapaEventoPorEdicion);
            
          
            if ("1".equals(consultar) && edicionSeleccionada != null && !edicionSeleccionada.isEmpty()) {
                for (DtRegistro reg : registros) {
                    if (reg.getEdicion().getNombre().equals(edicionSeleccionada)) {
                        request.setAttribute("registroSeleccionado", reg);
                        request.setAttribute("mostrarModal", true);
                        break;
                    }
                }
            }

        } catch (ExcepcionGeneral_Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al cargar datos: " + e.getMessage());
        }

        request.getRequestDispatcher("/hambConsultaRegistro.jsp").forward(request, response);
    }
}
