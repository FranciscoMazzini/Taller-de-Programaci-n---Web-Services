package servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import servidor.DtEvento;
import servidor.Publicador;
import servidor.StringArray;
import servicios.ProveedorPublicador;

@WebServlet("/cargaDatos")
public class CargaDatosServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public CargaDatosServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();

        try {
            Publicador puerto = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            puerto.cargarDatos();

            servidor.DtEventoArray wrapper = puerto.listarEventos();
            DtEvento[] eventos = wrapper != null
                    ? wrapper.getItem().toArray(new DtEvento[0])
                    : new DtEvento[0];
            StringArray catWrapper = puerto.listarCategorias();
            List<String> categorias = (catWrapper != null)
                    ? new ArrayList<>(catWrapper.getItem())
                    : new ArrayList<>();

            getServletContext().setAttribute("eventos", eventos);
            getServletContext().setAttribute("categorias", categorias);

            session.setAttribute("mensajeCarga", "Datos cargados correctamente.");

        } catch (Exception e) {
            session.setAttribute("mensajeCarga", "Error al cargar los datos.");
        }
        
        response.sendRedirect(request.getContextPath() + "/");
    }
}
