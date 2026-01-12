package servlets;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.Publicador;
import servicios.ProveedorPublicador;

@WebServlet("/eventos")
public class ListarEventosPorCategoriaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String categoria = request.getParameter("categoria");

        Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();


        List<DtEvento> eventos = null;

        try {
        	DtEventoArray eventosArray  = port.listarEventosPorCategoria(categoria);
            if (eventosArray != null)
                eventos = eventosArray.getItem();
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "No se pudieron obtener los eventos de la categoría seleccionada.");
        }

        request.setAttribute("eventos", eventos);
        request.setAttribute("categoriaSeleccionada", categoria);

        request.getRequestDispatcher("/eventosPorCategoria.jsp").forward(request, response);
    }
}
