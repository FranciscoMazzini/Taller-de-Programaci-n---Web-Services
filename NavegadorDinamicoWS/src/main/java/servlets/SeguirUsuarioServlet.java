package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import servicios.ProveedorPublicador;
import servidor.DtUsuario;
import servidor.ExcepcionGeneral_Exception;
import servidor.Publicador;
import servidor.PublicadorService;

import java.io.IOException;

@WebServlet("/seguirUsuario")
public class SeguirUsuarioServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Publicador port;

    public void init() throws ServletException {
        super.init();
        port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        DtUsuario usuarioLogueado = (DtUsuario) request.getSession().getAttribute("usuario_logueado");
        if (usuarioLogueado == null) {
            response.sendRedirect("login");
            return;
        }

        String nicknameSeguido = request.getParameter("nicknameSeguido");
        String accion = request.getParameter("accion");
        String returnUrl = request.getParameter("returnUrl");

        if (nicknameSeguido == null || accion == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Faltan parámetros.");
            return;
        }

        try {
            if ("seguir".equals(accion)) {
                port.seguirUsuario(usuarioLogueado.getNickname(), nicknameSeguido);
            } else if ("dejarDeSeguir".equals(accion)) {
                port.dejarDeSeguirUsuario(usuarioLogueado.getNickname(), nicknameSeguido);
            }
        } catch (ExcepcionGeneral_Exception e) {
            e.printStackTrace();
        }

        if (returnUrl != null && !returnUrl.isEmpty()) {
            response.sendRedirect(returnUrl);
        } else {
            response.sendRedirect("home");
        }
    }
}
