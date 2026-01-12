package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import servidor.Publicador;
import servicios.ProveedorPublicador;
import servidor.DtEvento;
import servidor.DtEventoArray;
import servidor.ExcepcionGeneral_Exception;
import servidor.DtUsuario;
import servidor.DtEdicionEvento;
import servidor.DtEdicionEventoArray;
import servidor.DtInstitucion;
import servidor.DtInstitucionArray;
import servidor.DtTipoRegistro;
import servidor.DtTipoRegistroArray;
import servidor.NivelDePatrocinio;

@WebServlet("/altaPatrocinioServlet")
public class altaPatrocinioServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public altaPatrocinioServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario_logueado") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

        String eventoSeleccionado = request.getParameter("evento");
        String edicionSeleccionada = request.getParameter("edicion");

        if (request.getAttribute("exito") != null) {
            eventoSeleccionado = null;
            edicionSeleccionada = null;
        }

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
            request.setAttribute("eventoSeleccionado", eventoSeleccionado);
        } catch (Exception e) {
            request.setAttribute("error", "Error obteniendo eventos: " + e.getMessage());
            e.printStackTrace();
        }
        
        DtUsuario user = (DtUsuario) session.getAttribute("usuario_logueado");
        
        if (eventoSeleccionado != null && !eventoSeleccionado.isEmpty()) {
        	try {
	        	DtEdicionEventoArray wrapperEd = port.listarEdicionesOrganizadorEvento2(eventoSeleccionado, user.getNickname());
	            DtEdicionEvento[] edicionesArray = (wrapperEd != null && wrapperEd.getItem() != null)
	                    ? wrapperEd.getItem().toArray(new DtEdicionEvento[0])
	                    : new DtEdicionEvento[0];
	            
	            List<String> ediciones = new ArrayList<>();
	            for (DtEdicionEvento dt : edicionesArray) {
	                ediciones.add(dt.getNombre());
	            }
	            Collections.sort(ediciones, String.CASE_INSENSITIVE_ORDER);
	            
	            request.setAttribute("ediciones", ediciones);
	            request.setAttribute("edicionSeleccionada", edicionSeleccionada);
	            
	       } catch (ExcepcionGeneral_Exception e) {
               request.setAttribute("error", e.getMessage());
               request.setAttribute("ediciones", new ArrayList<String>());
           } catch (Exception e) {
               e.printStackTrace();
               request.setAttribute("error", "Error al obtener las ediciones: " + e.getMessage());
           }
        } else {
            request.setAttribute("ediciones", new ArrayList<String>());
        }

        if (eventoSeleccionado != null && !eventoSeleccionado.isEmpty() && edicionSeleccionada != null && !edicionSeleccionada.isEmpty()) {
            try {
            	DtTipoRegistroArray wrapperTipos = port.listarTiposRegistro(eventoSeleccionado, edicionSeleccionada);
                DtTipoRegistro[] tiposArray = (wrapperTipos != null && wrapperTipos.getItem() != null)
                        ? wrapperTipos.getItem().toArray(new DtTipoRegistro[0])
                        : new DtTipoRegistro[0];

                List<String> tiposRegistro = new ArrayList<>();
                for (DtTipoRegistro t : tiposArray) {
                    tiposRegistro.add(t.getNombre());
                }
                Collections.sort(tiposRegistro, String.CASE_INSENSITIVE_ORDER);
                request.setAttribute("tiposRegistro", tiposRegistro);
            } catch (ExcepcionGeneral_Exception e) {
                request.setAttribute("tiposRegistro", new ArrayList<String>());
                request.setAttribute("error", e.getMessage());
            }
        } else {
            request.setAttribute("tiposRegistro", new ArrayList<String>());
        }

        try {
            DtInstitucionArray wrapperInst = port.listarInstituciones();
            DtInstitucion[] instArray = (wrapperInst != null && wrapperInst.getItem() != null)
                    ? wrapperInst.getItem().toArray(new DtInstitucion[0])
                    : new DtInstitucion[0];
            List<String> nombreInstituciones = new ArrayList<>();
            for (DtInstitucion dt : instArray) {
                nombreInstituciones.add(dt.getNombre());
            }
            Collections.sort(nombreInstituciones, String.CASE_INSENSITIVE_ORDER);
            request.setAttribute("instituciones", nombreInstituciones);
        } catch (Exception e) {
            request.setAttribute("error", "Error obteniendo instituciones: " + e.getMessage());
        }

        request.getRequestDispatcher("/altaPatrocinio.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");

        if ("confirmar".equals(accion)) {
            
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("usuario_logueado") == null) {
                response.sendRedirect("login.jsp");
                return;
            }
        
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            String evento = request.getParameter("evento");
            String edicion = request.getParameter("edicion");
            String tipoRegistro = request.getParameter("tipoRegistro");
            String institucion = request.getParameter("institucion");
            String codigo = request.getParameter("codigo");
            String nivelSeleccionado = request.getParameter("nivelPatrocinio");
            
            float aporte = 0f;
            int cantidadRegistros = 0;
            boolean hasError = false;

            try {
                aporte = Float.parseFloat(request.getParameter("aporte"));
            } catch (NumberFormatException e) {
                request.setAttribute("error", "El valor del aporte no es válido.");
                hasError = true;
            }

            try {
                cantidadRegistros = Integer.parseInt(request.getParameter("cantidadregistros"));
            } catch (NumberFormatException e) {
                request.setAttribute("error", "La cantidad de registros no es válida.");
                hasError = true;
            }

            if (!hasError) {
                try {
                    port.altaPatrocinio(evento,edicion,institucion,nivelSeleccionado,aporte,tipoRegistro,cantidadRegistros,codigo);
                    request.setAttribute("exito", "¡Patrocinio '" + codigo + "' creado con éxito!");
                    
                } catch (ExcepcionGeneral_Exception e) {
                    request.setAttribute("error", e.getMessage());
                    request.setAttribute("eventoSeleccionado", evento);
                    request.setAttribute("edicionSeleccionada", edicion);
                    request.setAttribute("tipoRegistroSeleccionado", tipoRegistro);
                    request.setAttribute("institucionSeleccionada", institucion);
                    request.setAttribute("codigoIngresado", codigo);
                    request.setAttribute("nivelSeleccionado", nivelSeleccionado);
                    request.setAttribute("aporteIngresado", request.getParameter("aporte"));
                    request.setAttribute("cantidadIngresada", request.getParameter("cantidadregistros"));
                    e.printStackTrace();
                } catch (Exception e) {
                    request.setAttribute("error", e.getMessage());
                    e.printStackTrace();
                }
            }
            
            request.setAttribute("submitConfirmed", true); 
            doGet(request, response);
            
        } else {

            doGet(request, response);
        }
    }
}