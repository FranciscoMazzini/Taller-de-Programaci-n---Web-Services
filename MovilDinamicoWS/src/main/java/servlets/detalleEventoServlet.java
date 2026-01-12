package servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import servidor.DtEdicionEvento;
import servidor.DtEdicionEventoArray;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.ExcepcionGeneral_Exception;
import servidor.Publicador;
import servicios.ProveedorPublicador;

@WebServlet("/detalle")
public class detalleEventoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public detalleEventoServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nombreEvento = request.getParameter("evento");
        Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
        
        DtEvento evento = null;
        List<DtEdicionEvento> ediciones = new ArrayList<>();

        try {
            DtEventoArray wrapperEventos = port.listarEventos();
            DtEvento[] eventosArray = (wrapperEventos != null && wrapperEventos.getItem() != null)
                    ? wrapperEventos.getItem().toArray(new DtEvento[0])
                    : new DtEvento[0];
            List<DtEvento> eventos = (eventosArray != null)
                     ? new ArrayList<>(List.of(eventosArray))
                     : new ArrayList<>();

            if (nombreEvento != null && !nombreEvento.isEmpty()) {
                evento = eventos.stream()
                        .filter(ev -> ev.getNombre().equals(nombreEvento))
                        .findFirst()
                        .orElse(null);
                
                if (evento != null) {
                	try {
                	  String fechaAlta = port.obtenerFechaAltaEvento(nombreEvento);
                      request.setAttribute("fechaAlta", fechaAlta);
                  } catch (ExcepcionGeneral_Exception e) {
                      request.setAttribute("fechaAlta", "No disponible");
                  }
                    DtEdicionEventoArray wrapperEdiciones = port.listarEdicionesDeEvento(evento.getNombre());
                    if (wrapperEdiciones != null && wrapperEdiciones.getItem() != null) {
                    	 DtEdicionEvento[] edicionesArray = wrapperEdiciones.getItem().toArray(new DtEdicionEvento[0]);
                         ediciones = new ArrayList<>(List.of(edicionesArray));
                    }
                }
            }
        } catch (ExcepcionGeneral_Exception e) {
            request.setAttribute("error", e.getMessage());
        }

        request.setAttribute("evento", evento);
        request.setAttribute("ediciones", ediciones);
        request.getRequestDispatcher("/detalleEvento.jsp").forward(request, response);
    }
}