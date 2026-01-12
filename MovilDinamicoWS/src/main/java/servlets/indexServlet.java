package servlets;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import servidor.DtEvento;
import servidor.ExcepcionGeneral_Exception;
import servidor.Publicador;
import servicios.ProveedorPublicador;
import utils.ordenamiento.*;
import utils.paginacion.*;

@WebServlet("/indexMovil")
public class indexServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ParametrosRequest params = extraerParametros(request);
        try {
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
            
            List<DtEvento> eventosList = obtenerEventos(port, params.categoria, request);
            
            List<DtEvento> eventosFinales = aplicarFiltrosYOrdenamiento(eventosList, params.busqueda, params.orden);

            PaginacionInfo<DtEvento> paginacion = PaginacionHelper.paginar(eventosFinales, params.paginaActual, PaginacionConfig.EVENTOS_POR_PAGINA);

            configurarVista(request, paginacion, params);
        } catch (ExcepcionGeneral_Exception e) {
            manejarError(request, "Error al obtener eventos: " + e.getMessage(), e);
        } catch (Exception e) {
            manejarError(request, "Error inesperado al procesar eventos", e);
        }
        request.getRequestDispatcher("/indexMovil.jsp").forward(request, response);
    }
      
    private ParametrosRequest extraerParametros(HttpServletRequest request) {
        return new ParametrosRequest(
            PaginacionHelper.obtenerBusqueda(request),
            request.getParameter(PaginacionConfig.PARAM_CATEGORIA),
            OrdenamientoHelper.obtenerOrden(request),
            PaginacionHelper.obtenerNumeroPagina(request)
        );
    }
    
    private List<DtEvento> obtenerEventos(Publicador port, String categoria, HttpServletRequest request) throws ExcepcionGeneral_Exception {
        if (categoria != null && !categoria.trim().isEmpty()) {
            servidor.DtEventoArray eventosArray = port.listarEventosPorCategoria(categoria);
            request.setAttribute("categoriaSeleccionada", categoria);
            return eventosArray != null ? eventosArray.getItem() : List.of();
        } else {
            servidor.DtEventoArray wrapper = port.listarEventos();
            DtEvento[] eventosArray = wrapper != null && wrapper.getItem() != null
                    ? wrapper.getItem().toArray(new DtEvento[0])
                    : new DtEvento[0];
            return Arrays.asList(eventosArray);
        }
    }
    
    private List<DtEvento> aplicarFiltrosYOrdenamiento(List<DtEvento> eventos, String busqueda, OrdenEvento orden) {
        Predicate<DtEvento> filtro = evento -> 
            busqueda == null || 
            (evento != null && evento.getNombre() != null &&
             evento.getNombre().toLowerCase().contains(busqueda.toLowerCase()));
        
        List<DtEvento> eventosFiltrados = eventos.stream()
                .filter(filtro)
                .toList();
        
        return OrdenamientoHelper.ordenarEventos(eventosFiltrados, orden);
    }
    
    private void configurarVista(HttpServletRequest request, PaginacionInfo<DtEvento> paginacion, ParametrosRequest params) {
        request.setAttribute("eventos", paginacion.getItems());
        request.setAttribute(PaginacionConfig.ATTR_BUSQUEDA, params.busqueda);
        
        OrdenamientoHelper.configurarAtributosOrdenamiento(request, params.orden);
        
        PaginacionHelper.setearURLsPaginacion(request, paginacion, "/indexMovil", PaginacionConfig.PARAM_BUSQUEDA, PaginacionConfig.PARAM_CATEGORIA, PaginacionConfig.PARAM_ORDEN);
    }
    
    private void manejarError(HttpServletRequest request, String mensaje, Exception e) {
        request.setAttribute(PaginacionConfig.ATTR_ERROR, mensaje);
        e.printStackTrace();
    }
    
    private static class ParametrosRequest {
        final String busqueda;
        final String categoria;
        final OrdenEvento orden;
        final int paginaActual;
        
        ParametrosRequest(String busqueda, String categoria, OrdenEvento orden, int paginaActual) {
            this.busqueda = busqueda;
            this.categoria = categoria;
            this.orden = orden;
            this.paginaActual = paginaActual;
        }
    }
}