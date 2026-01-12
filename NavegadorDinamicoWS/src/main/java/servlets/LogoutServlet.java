package servlets;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import jakarta.servlet.annotation.WebServlet;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public LogoutServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession sesion = request.getSession(false);
        
        String paginaDeOrigen = request.getHeader("Referer");

        if (sesion != null)
            sesion.invalidate();
            
        String urlLoginJsp = request.getContextPath() + "/login.jsp";
        
        if (paginaDeOrigen != null && !paginaDeOrigen.isEmpty() && !paginaDeOrigen.contains("/login"))
            urlLoginJsp += "?urlDeRetorno=" + URLEncoder.encode(paginaDeOrigen, StandardCharsets.UTF_8.toString());

        response.sendRedirect(urlLoginJsp);
    }
}
