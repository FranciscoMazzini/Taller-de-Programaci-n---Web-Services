package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap; 
import java.util.List;
import java.util.Map; 

import servidor.Publicador;
import servidor.PublicadorService;
import servidor.ExcepcionGeneral_Exception;
import servidor.DtEdicionEvento;
import servidor.DtRegistro;
import servidor.DtUsuario;
import servidor.DtOrganizador;
import servidor.DtRegistroArray;
import servicios.ProveedorPublicador;


@WebServlet("/consultaEdicion")
public class ConsultaEdicionEventoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ConsultaEdicionEventoServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String eventoNombre = request.getParameter("evento");
        String edicionNombre = request.getParameter("edicion");

        if (eventoNombre != null && !eventoNombre.isEmpty() && edicionNombre != null && !edicionNombre.isEmpty()) {
        	 Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();

            
            try {
                // Obtener fechas principales de la edición
            	String fechaInicio = port.obtenerFechaInicioEdicion(eventoNombre, edicionNombre);
                request.setAttribute("fechaInicio", fechaInicio);
                
                String fechaFin = port.obtenerFechaFinEdicion(eventoNombre, edicionNombre);
                request.setAttribute("fechaFin", fechaFin);
                
                String fechaAlta = port.obtenerFechaAltaEdicion(eventoNombre, edicionNombre);
                request.setAttribute("fechaAlta", fechaAlta);
            	
                DtEdicionEvento edicion = port.consultarEdicionEvento(eventoNombre, edicionNombre);
                request.setAttribute("edicion", edicion);
                request.setAttribute("nombreEvento", eventoNombre);
                
                HttpSession session = request.getSession(false);
                DtUsuario usuarioLogueado = (session != null)
                        ? (DtUsuario) session.getAttribute("usuario_logueado")
                        : null;

                if (usuarioLogueado != null && usuarioLogueado instanceof DtOrganizador) {
                    if (usuarioLogueado.getNickname().equals(edicion.getOrganizador())) {
                    	 DtRegistroArray wrapperRegistros = port.obtenerRegistrosPorAsistente(eventoNombre, edicionNombre);
                    	 DtRegistro[] registrosArray = (wrapperRegistros != null && wrapperRegistros.getItem() != null)
                                 ? wrapperRegistros.getItem().toArray(new DtRegistro[0])
                                 : new DtRegistro[0];
                         List<DtRegistro> registros = (registrosArray != null)
                                 ? new ArrayList<>(List.of(registrosArray))
                                 : new ArrayList<>();
                        
                        Map<String, String> mapaFechasRegistros = new HashMap<>();

                        for (DtRegistro reg : registros) {
                            String eventoPadre = port.obtenerEventoDeEdicion(edicionNombre);
                            String fechaRegistro = port.obtenerFechaRegistro(reg.getNickname(), edicion.getNombre());
                            mapaFechasRegistros.put(reg.getNickname(), fechaRegistro);
                        }

                        request.setAttribute("mapaFechasRegistros", mapaFechasRegistros);
   

                        request.setAttribute("registros", registros);
                    }
                }
            } catch (ExcepcionGeneral_Exception e) {
                e.printStackTrace();
                request.getSession().setAttribute("error_message", e.getMessage());
            }
        }
        
        request.getRequestDispatcher("/consultaEdicionEvento.jsp").forward(request, response);
    }
}