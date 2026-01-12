package servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import servidor.Publicador;
import servidor.ExcepcionGeneral_Exception;
import servicios.ProveedorPublicador;

import jakarta.servlet.annotation.WebServlet;

@WebServlet("/altaInstitucion")
public class AltaInstitucionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public AltaInstitucionServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/altaInstitucion.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        String sitioWeb = request.getParameter("sitioWeb");

        Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

        try {
            port.altaInstitucion(nombre, descripcion, sitioWeb);
            request.setAttribute("exito", "¡Institución '" + nombre + "' registrada con éxito!");
        } catch (ExcepcionGeneral_Exception e) {
        	request.setAttribute("nombre", nombre);
        	request.setAttribute("descripcion", descripcion);
        	request.setAttribute("sitioWeb", sitioWeb);
            request.setAttribute("error", e.getMessage());
        }

        request.getRequestDispatcher("/altaInstitucion.jsp").forward(request, response);
    }
}
