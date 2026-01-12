package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import servidor.Publicador;
import servidor.PublicadorService;
import utils.paginacion.PaginacionConfig;
import servidor.ExcepcionGeneral_Exception;
import servidor.DtEdicionEvento;
import servidor.DtEdicionEventoArray;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.DtRegistro;
import servidor.DtUsuario;
import servidor.DtOrganizador;
import servidor.DtRegistroArray;
import servicios.ProveedorPublicador;


@WebServlet("/consultaEdicionHamb")
public class hambConsultaEdicionEventoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public hambConsultaEdicionEventoServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            // Nadie logueado
            response.sendRedirect("login.jsp");
            return;
        }
        
        Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

        try {

            DtEventoArray wrapper = port.listarEventos();
            DtEvento[] eventosArray = (wrapper != null && wrapper.getItem() != null)
                    ? wrapper.getItem().toArray(new DtEvento[0])
                    : new DtEvento[0];

            List<String> nombreEventos = new ArrayList<>();
            for (DtEvento dt : eventosArray) {
                nombreEventos.add(dt.getNombre());
            }
            Collections.sort(nombreEventos, String.CASE_INSENSITIVE_ORDER);

            request.setAttribute("eventos", nombreEventos);

        } catch (Exception e) {
            request.setAttribute("error", "Error obteniendo eventos: " + e.getMessage());
            e.printStackTrace();
        }
        
        String eventoSeleccionado = request.getParameter("evento");
        if (eventoSeleccionado != null && !eventoSeleccionado.isEmpty()) {
        	try {
	        	DtEdicionEventoArray wrapperEd = port.listarEdicionesDeEvento(eventoSeleccionado);
	            DtEdicionEvento[] edicionesArray = (wrapperEd != null && wrapperEd.getItem() != null)
	                    ? wrapperEd.getItem().toArray(new DtEdicionEvento[0])
	                    : new DtEdicionEvento[0];
	            
	            if (edicionesArray.length == 0) {
	                request.setAttribute("error", "No ha organizado ninguna edición para este evento. Por favor, seleccione otro.");
	                request.getRequestDispatcher("/hambConsultaEdicionEvento.jsp").forward(request, response);
	                return;
	            }
	            
	            List<String> ediciones = new ArrayList<>();
	            for (DtEdicionEvento dt : edicionesArray) {
	                ediciones.add(dt.getNombre());
	            }
	            Collections.sort(ediciones, String.CASE_INSENSITIVE_ORDER);
	            
	            request.setAttribute("ediciones", ediciones);
	            request.setAttribute("eventoSeleccionado", eventoSeleccionado);
	            
	       } catch (ExcepcionGeneral_Exception e) {
               request.setAttribute("error", e.getMessage());
               request.setAttribute("ediciones", new ArrayList<String>());
           } catch (Exception e) {
               e.printStackTrace();
               request.setAttribute("error", "Error al obtener las ediciones: " + e.getMessage());
           }
        }
        String edicionSeleccionada = request.getParameter("edicion");
        if (edicionSeleccionada != null && !edicionSeleccionada.isEmpty()) {
        	request.setAttribute("edicionSeleccionada", edicionSeleccionada);
        }
        String consultar = request.getParameter("consultar");
        if ("1".equals(consultar)) {
            if (eventoSeleccionado == null || eventoSeleccionado.isBlank()
                    || edicionSeleccionada == null || edicionSeleccionada.isBlank()) {
                request.setAttribute("error", "Seleccione un evento y una edición.");
            } else {
                String url = request.getContextPath()
                        + "/consultaEdicion?evento=" + URLEncoder.encode(eventoSeleccionado, StandardCharsets.UTF_8)
                        + "&edicion=" + URLEncoder.encode(edicionSeleccionada, StandardCharsets.UTF_8);
                response.sendRedirect(url);
                return; // importante para no seguir al forward
            }
        }
        
        request.getRequestDispatcher("/hambConsultaEdicionEvento.jsp").forward(request, response);
    }
}