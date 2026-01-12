package servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servidor.Publicador;
import servicios.ProveedorPublicador;
import servidor.DtUsuario;
import servidor.DtAsistente;
import servidor.DtOrganizador;
import servidor.DtEdicionEvento;
import servidor.DtRegistro;
import servidor.EstadoEdicion;
import servidor.ExcepcionGeneral_Exception;

@WebServlet("/perfil")
public class PerfilServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        DtUsuario usuarioSesion = (session != null) ? (DtUsuario) session.getAttribute("usuario_logueado") : null;

        String nickname = request.getParameter("nickname");

        try {
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            DtUsuario usuario;

            if (nickname != null && !nickname.isEmpty()) {
                usuario = port.consultarUsuario(nickname);
            } else if (usuarioSesion != null) {
                usuario = port.consultarUsuario(usuarioSesion.getNickname());
            } else {
                response.sendRedirect("login.jsp");
                return;
            }

            if (usuario == null) {
                response.sendRedirect("listarUsuarios");
                return;
            }

            request.setAttribute("usuario", usuario);
            Map<String, String> mapaEventoPorEdicion = new HashMap<>();

            // Si el usuario es organizador
            if (usuario instanceof DtOrganizador) {
                servidor.DtEdicionEventoArray wrapper = port.listarEdicionesOrganizador(usuario.getNickname());
                List<DtEdicionEvento> ediciones = (wrapper != null) ? wrapper.getItem() : new ArrayList<>();

                List<DtEdicionEvento> edicionesAceptadas = new ArrayList<>();
                List<DtEdicionEvento> edicionesPendientes = new ArrayList<>();
                Map<String, String[]> mapaFechasEdicion = new HashMap<>();

                for (DtEdicionEvento e : ediciones) {
                    String eventoPadre = port.obtenerEventoDeEdicion(e.getNombre());
                    mapaEventoPorEdicion.put(e.getNombre(), eventoPadre);

                    String fechaAlta = port.obtenerFechaAltaEdicion(eventoPadre, e.getNombre());
                    String fechaInicio = port.obtenerFechaInicioEdicion(eventoPadre, e.getNombre());
                    String fechaFin = port.obtenerFechaFinEdicion(eventoPadre, e.getNombre());
                    mapaFechasEdicion.put(e.getNombre(), new String[]{fechaAlta, fechaInicio, fechaFin});

                    if (e.getEstado() == EstadoEdicion.CONFIRMADA)
                        edicionesAceptadas.add(e);
                    else
                        edicionesPendientes.add(e);
                }

                request.setAttribute("edicionesAceptadas", edicionesAceptadas);
                request.setAttribute("edicionesPendientes", edicionesPendientes);
                request.setAttribute("mapaFechasEdicion", mapaFechasEdicion);
            }

            // Si es asistente
            else if (usuario instanceof DtAsistente) {
                DtAsistente asistente = (DtAsistente) usuario;
                servidor.DtRegistroArray wrapperRegistros = port.getRegistrosAsistente(asistente.getNickname());
                List<DtRegistro> registros = (wrapperRegistros != null) ? wrapperRegistros.getItem() : new ArrayList<>();

                request.setAttribute("registros", registros);

                Map<String, String> mapaFechasRegistros = new HashMap<>();

                for (DtRegistro reg : registros) {
                    DtEdicionEvento edicion = reg.getEdicion();
                    String eventoPadre = port.obtenerEventoDeEdicion(edicion.getNombre());
                    mapaEventoPorEdicion.put(edicion.getNombre(), eventoPadre);

                    String fechaRegistro = port.obtenerFechaRegistro(asistente.getNickname(), edicion.getNombre());
                    mapaFechasRegistros.put(edicion.getNombre(), fechaRegistro);
                }

                request.setAttribute("mapaFechasRegistros", mapaFechasRegistros);

                String fechaNac = port.obtenerFechaNacimiento(usuario.getNickname());
                request.setAttribute("fechaNacString", fechaNac);
            }


            request.setAttribute("mapaEventoPorEdicion", mapaEventoPorEdicion);

            servidor.DtUsuarioArray seguidoresWrapper = port.getSeguidoresDe(usuario.getNickname());
            List<DtUsuario> seguidores = (seguidoresWrapper != null) ? seguidoresWrapper.getItem() : new ArrayList<>();
            request.setAttribute("seguidores", seguidores);

            servidor.DtUsuarioArray seguidosWrapper = port.getSeguidosPor(usuario.getNickname());
            List<DtUsuario> seguidos = (seguidosWrapper != null) ? seguidosWrapper.getItem() : new ArrayList<>();
            request.setAttribute("seguidos", seguidos);

            boolean sigueAlUsuario = false;
            if (usuarioSesion != null && !usuarioSesion.getNickname().equals(usuario.getNickname())) {
                sigueAlUsuario = port.usuarioSigueAUsuario(usuarioSesion.getNickname(), usuario.getNickname());
            }
            request.setAttribute("sigueAlUsuario", sigueAlUsuario);


        } catch (ExcepcionGeneral_Exception e) {
            e.printStackTrace();
            request.setAttribute("error", e.getMessage());
        }

        request.getRequestDispatcher("/perfil.jsp").forward(request, response);
    }
}
