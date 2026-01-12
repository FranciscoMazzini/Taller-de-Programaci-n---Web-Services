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
public class DetalleEventoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;


    public static class EdicionParaVista {
        private final DtEdicionEvento edicion;
        private final String fechaInicio;
        private final String fechaFin;

        public EdicionParaVista(DtEdicionEvento edicion, String fechaInicio, String fechaFin) {
            this.edicion = edicion;
            this.fechaInicio = fechaInicio;
            this.fechaFin = fechaFin;
        }

        public DtEdicionEvento getEdicion() { 
            return edicion; 
        }
        
        public String getFechaInicio() { 
            return fechaInicio; 
        }
        
        public String getFechaFin() { 
            return fechaFin; 
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String nombreEvento = request.getParameter("evento");
        
        if (nombreEvento == null || nombreEvento.trim().isEmpty()) {
            request.setAttribute("evento", null);
            request.getRequestDispatcher("/detalleEvento.jsp").forward(request, response);
            return;
        }

        Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
        DtEvento evento = null;
        List<EdicionParaVista> edicionesParaVista = new ArrayList<>();

        try {
            DtEventoArray wrapperEventos = port.listarEventos();
            DtEvento[] eventosArray = (wrapperEventos != null && wrapperEventos.getItem() != null)
                    ? wrapperEventos.getItem().toArray(new DtEvento[0])
                    : new DtEvento[0];

            for (DtEvento ev : eventosArray) {
                if (ev != null && nombreEvento.equals(ev.getNombre())) {
                    evento = ev;
                    break;
                }
            }

            if (evento != null) {
                try {
                    String fechaAlta = port.obtenerFechaAltaEvento(nombreEvento);
                    request.setAttribute("fechaAlta", fechaAlta);
                } catch (ExcepcionGeneral_Exception e) {
                    request.setAttribute("fechaAlta", "No disponible");
                }

                DtEdicionEventoArray wrapperEdiciones = port.listarEdicionesDeEvento(evento.getNombre());
                if (wrapperEdiciones != null && wrapperEdiciones.getItem() != null) {
                    List<DtEdicionEvento> ediciones = wrapperEdiciones.getItem();
                    
                    for (DtEdicionEvento ed : ediciones) {
                        String fechaInicioStr = port.obtenerFechaInicioEdicion(evento.getNombre(), ed.getNombre());
                        String fechaFinStr = port.obtenerFechaFinEdicion(evento.getNombre(), ed.getNombre());
                        edicionesParaVista.add(new EdicionParaVista(ed, fechaInicioStr, fechaFinStr));
                    }
                }
            }

        } catch (Exception e) {
            request.setAttribute("error", "Error inesperado al procesar la solicitud: " + e.getMessage());
            e.printStackTrace();
        }

        request.setAttribute("evento", evento);
        request.setAttribute("ediciones", edicionesParaVista);
        
        request.getRequestDispatcher("/detalleEvento.jsp").forward(request, response);
    }
}