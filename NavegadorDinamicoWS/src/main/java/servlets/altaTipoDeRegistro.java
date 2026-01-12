package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import servidor.Publicador;
import servidor.ExcepcionGeneral_Exception;
import servidor.DtUsuario;
import servidor.DtEdicionEvento;
import servidor.DtEdicionEventoArray;
import servicios.ProveedorPublicador;

@WebServlet("/altaTipoDeRegistro")
public class altaTipoDeRegistro extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public altaTipoDeRegistro() {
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
        DtUsuario user = (DtUsuario) session.getAttribute("usuario_logueado");
        Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

        try {
            DtEdicionEventoArray wrapper = port.listarEdicionesOrganizador2(user.getNickname());
            DtEdicionEvento[] edicionesArray = (wrapper != null && wrapper.getItem() != null)
                    ? wrapper.getItem().toArray(new DtEdicionEvento[0])
                    : new DtEdicionEvento[0];

            List<String> ediciones = new ArrayList<>();
            for (DtEdicionEvento ed : edicionesArray) {
                ediciones.add(ed.getNombre());
            }
            Collections.sort(ediciones, String.CASE_INSENSITIVE_ORDER);
            request.setAttribute("ediciones", ediciones);
        } catch (ExcepcionGeneral_Exception e) {
            request.setAttribute("error", "Error obteniendo ediciones: " + e.getMessage());
            request.setAttribute("ediciones", new ArrayList<String>());
        }

        request.getRequestDispatcher("/altaTipoDeRegistro.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            // Nadie logueado
            response.sendRedirect("login.jsp");
            return;
        }
        
        Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

        String edicion = request.getParameter("ediciones");
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("desc");
        String costoStr = request.getParameter("costo");
        String cupoStr = request.getParameter("cupo");
        

        if (edicion == null || edicion.isEmpty()) {
            request.setAttribute("error", "Seleccione una edición de evento.");
            request.getRequestDispatcher("/altaTipoDeRegistro.jsp").forward(request, response);
            return;
        }

        float costo = 0f;
        int cupo = 0;

        try {
            costo = Float.parseFloat(costoStr);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "El valor del costo no es válido.");
        }

        try {
            cupo = Integer.parseInt(cupoStr);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "La cantidad de cupos no es válida.");
        }

        try {
            String nombreEvento = port.obtenerEventoDeEdicion(edicion);

            if (nombreEvento == null || nombreEvento.isEmpty()) {
                request.setAttribute("error", "No se encontró el evento asociado a la edición seleccionada.");
            } else {
                port.altaTipoDeRegistro(nombreEvento, edicion, nombre, descripcion, costo, cupo);
                request.setAttribute("exito", "¡Tipo de registro '" + nombre + "' creado con éxito!");
            }
        } catch (ExcepcionGeneral_Exception e) {
            request.setAttribute("error", e.getMessage());
            request.setAttribute("edicionSeleccionada", edicion);
            request.setAttribute("nombreIngresado", nombre);
            request.setAttribute("descripcionIngresada", descripcion);
            request.setAttribute("costoIngresado", costoStr);
            request.setAttribute("cupoIngresado", cupoStr);
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
        } 
        
        try {
	        DtUsuario user = (DtUsuario) session.getAttribute("usuario_logueado");
	        DtEdicionEventoArray wrapper = port.listarEdicionesOrganizador(user.getNickname());
	        DtEdicionEvento[] edicionesArray = (wrapper != null && wrapper.getItem() != null)
	                ? wrapper.getItem().toArray(new DtEdicionEvento[0])
	                : new DtEdicionEvento[0];
	
	        List<String> ediciones = new ArrayList<>();
	        for (DtEdicionEvento ed : edicionesArray) {
	            ediciones.add(ed.getNombre());
	        }
	        Collections.sort(ediciones, String.CASE_INSENSITIVE_ORDER);
	        request.setAttribute("ediciones", ediciones);
        } catch (Exception e) {
        	request.setAttribute("error", "Error Recarga Ediciones");
        }

        request.getRequestDispatcher("/altaTipoDeRegistro.jsp").forward(request, response);
    }
}
