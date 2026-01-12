package servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servidor.DtUsuario;
import servidor.ExcepcionGeneral_Exception;
import servidor.Publicador;
import servicios.ProveedorPublicador;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String login = request.getParameter("usuario");
        String password = request.getParameter("password");

        try {
            // Conectar al WS
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            // Llamar al WS remoto
            DtUsuario usuario = port.iniciarSesionMovil(login, password);

            // Guardar en sesión
            HttpSession sesion = request.getSession(true);
            sesion.setAttribute("usuario_logueado", usuario);

            // Redirigir según parámetro o al Home
            String urlDeRetorno = request.getParameter("urlDeRetorno");
            if (urlDeRetorno != null && !urlDeRetorno.isEmpty())
                response.sendRedirect(urlDeRetorno);
            else
                response.sendRedirect(request.getContextPath() + "/indexMovil");

        } catch (ExcepcionGeneral_Exception e) {
            request.setAttribute("error", e.getMessage());
            e.printStackTrace();
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error general al iniciar sesión: " + e.getMessage());
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
