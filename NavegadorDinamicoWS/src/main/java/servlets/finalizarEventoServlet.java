package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import servicios.ProveedorPublicador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import servidor.Publicador;
import servidor.PublicadorService;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.ExcepcionGeneral_Exception;

@WebServlet("/finalizarEventoServlet")
public class finalizarEventoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public finalizarEventoServlet() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
        	Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            DtEventoArray wrapper = port.listarEventos();
            DtEvento[] eventosArray = (wrapper != null && wrapper.getItem() != null)
                    ? wrapper.getItem().toArray(new DtEvento[0])
                    : new DtEvento[0];

            List<String> eventos = new ArrayList<>();
            for (DtEvento e : eventosArray) {
                eventos.add(e.getNombre());
            }
            Collections.sort(eventos, String.CASE_INSENSITIVE_ORDER);
            request.setAttribute("eventos", eventos);

        } catch (Exception e) {
            request.setAttribute("error", "Error obteniendo eventos: " + e.getMessage());
            e.printStackTrace();
        }

        request.getRequestDispatcher("/finalizarEvento.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String nombreEvento = request.getParameter("evento");
        request.setAttribute("eventoSeleccionado", nombreEvento);

        if (nombreEvento == null || nombreEvento.isEmpty()) {
            request.setAttribute("error", "Debe seleccionar un evento para finalizar.");
            doGet(request, response);
            return;
        }

        try {
        	Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            port.finalizarEvento(nombreEvento);
            request.setAttribute("exito", "¡El evento '" + nombreEvento + "' ha sido finalizado con éxito!");

        } catch (ExcepcionGeneral_Exception e) {
            request.setAttribute("error", e.getMessage());
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
        }

        doGet(request, response);
    }
}

