package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import servidor.Publicador;
import servicios.ProveedorPublicador;

@WebServlet("/validarRegistro")
public class ValidarRegistroServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String campo = request.getParameter("campo");
        String valor = request.getParameter("valor");
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        
        if (campo == null || valor == null || valor.trim().isEmpty()) {
            out.print("{\"error\": true, \"mensaje\": \"Parámetros inválidos\"}");
            out.flush();
            return;
        }
        
        try {
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
            
            boolean existe = false;
            String mensaje = "";            
            
            if ("nickname".equals(campo)) {
                existe = port.existeNickname(valor.trim());
                mensaje = existe ? "El nickname ya está en uso" : "Nickname disponible";
            } else if ("correo".equals(campo)) {
                existe = port.existeEmail(valor.trim());
                mensaje = existe ? "El correo ya está registrado" : "Correo disponible";
            } else {
                out.flush();
                return;
            }
            out.print("{\"existe\": " + existe + ", \"mensaje\": \"" + mensaje + "\"}");
            
        } catch (Exception e) {
            System.err.println("[ValidarRegistro] Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            out.flush();
        }
    }
}