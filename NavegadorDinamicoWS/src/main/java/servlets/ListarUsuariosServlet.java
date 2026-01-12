package servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servidor.DtUsuario;
import servidor.DtUsuarioArray;
import servidor.Publicador;
import servicios.ProveedorPublicador;
import utils.paginacion.*;

@WebServlet("/usuarios")
public class ListarUsuariosServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String busqueda = PaginacionHelper.obtenerBusqueda(request);
        int paginaActual = PaginacionHelper.obtenerNumeroPagina(request);
        HttpSession session = request.getSession(false);
        DtUsuario usuarioLogueado = (session != null) ? (DtUsuario) session.getAttribute("usuario_logueado") : null;

        try {
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
            DtUsuarioArray usuariosArray = port.listarUsuarios();


            if (usuarioLogueado != null) {
                DtUsuarioArray seguidosArray = port.getSeguidosPor(usuarioLogueado.getNickname());
                if (seguidosArray != null && seguidosArray.getItem() != null) {
                    Set<String> seguidosNicknames = seguidosArray.getItem().stream()
                            .map(DtUsuario::getNickname)
                            .collect(Collectors.toSet());
                    request.setAttribute("seguidosPorLogueado", seguidosNicknames);
                }
            }

            List<DtUsuario> usuariosLista = (usuariosArray != null && usuariosArray.getItem() != null)
                    ? new ArrayList<>(usuariosArray.getItem())
                    : new ArrayList<>();

            Predicate<DtUsuario> filtro = usuario ->
                busqueda == null ||
                usuario.getNickname().toLowerCase().contains(busqueda.toLowerCase()) ||
                (usuario.getEmail() != null && usuario.getEmail().toLowerCase().contains(busqueda.toLowerCase()));

            List<DtUsuario> usuariosFiltrados = usuariosLista.stream()
                    .filter(filtro)
                    .sorted(Comparator.comparing(DtUsuario::getNickname))
                    .toList();

            PaginacionInfo<DtUsuario> paginacion = PaginacionHelper.paginar(usuariosFiltrados, paginaActual, PaginacionConfig.USUARIOS_POR_PAGINA);

            request.setAttribute("usuarios", paginacion.getItems());
            request.setAttribute(PaginacionConfig.ATTR_BUSQUEDA, busqueda);

            PaginacionHelper.setearURLsPaginacion(request, paginacion, "/usuarios", PaginacionConfig.PARAM_BUSQUEDA);

        } catch (Exception e) {
            request.setAttribute(PaginacionConfig.ATTR_ERROR, "Error al cargar usuarios: " + e.getMessage());
            e.printStackTrace();
        }

        request.getRequestDispatcher("/listarUsuarios.jsp").forward(request, response);
    }
}