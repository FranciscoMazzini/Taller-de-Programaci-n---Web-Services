package servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import servidor.DtEvento;
import servidor.DtItemBusqueda;
import servidor.ExcepcionGeneral_Exception;
import servidor.Publicador;
import servicios.ProveedorPublicador;
import utils.ordenamiento.*;
import utils.paginacion.*;

@WebServlet("/Home")
public class HomeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ParametrosRequest params = extraerParametros(request);
        try {
            Publicador port = ProveedorPublicador.obtenerInstancia().obtenerPuerto();
            
            cargarYConfigurarCategorias(port, request);
            
            List<DtItemBusqueda> itemsResultados = new ArrayList<>();

            if (params.busqueda != null && !params.busqueda.trim().isEmpty()) {
                
                servidor.DtItemBusquedaArray resultadosServidor = port.buscar(params.busqueda);
                if (resultadosServidor != null && resultadosServidor.getItem() != null) {
                    itemsResultados.addAll(resultadosServidor.getItem());
                }

                List<DtEvento> eventosList = obtenerEventos(port, params.categoria, request);
                List<DtItemBusqueda> eventosComoItems = convertirADtItemBusqueda(eventosList, port);
                
                List<DtItemBusqueda> encontradosPorDescripcion = filtrarPorDescripcion(eventosComoItems, params.busqueda);

                agregarSinDuplicados(itemsResultados, encontradosPorDescripcion);

            } else {
                                List<DtEvento> eventosList = obtenerEventos(port, params.categoria, request);
                itemsResultados = convertirADtItemBusqueda(eventosList, port);
            }
            
            itemsResultados = aplicarFiltroCategoria(itemsResultados, params.categoria);
            
            if (params.orden != null) {
                 itemsResultados = ordenarItems(itemsResultados, params.orden);
            }

            PaginacionInfo<DtItemBusqueda> paginacion = PaginacionHelper.paginar(itemsResultados, params.paginaActual, PaginacionConfig.EVENTOS_POR_PAGINA);

            configurarVista(request, paginacion, params);
        } catch (ExcepcionGeneral_Exception e) {
            manejarError(request, "Error al obtener eventos: " + e.getMessage(), e);
        } catch (Exception e) {
            manejarError(request, "Error inesperado al procesar eventos", e);
        }
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
    
    private List<DtItemBusqueda> filtrarPorDescripcion(List<DtItemBusqueda> items, String busqueda) {
        String busquedaLower = busqueda.toLowerCase();
        return items.stream()
            .filter(item -> item.getDescripcion() != null && 
                            item.getDescripcion().toLowerCase().contains(busquedaLower))
            .collect(Collectors.toList());
    }

    private void agregarSinDuplicados(List<DtItemBusqueda> principal, List<DtItemBusqueda> nuevos) {
        Set<String> nombresExistentes = new HashSet<>();
        
        for (DtItemBusqueda item : principal) {
            if (item.getNombre() != null) {
                nombresExistentes.add(item.getNombre());
            }
        }

        for (DtItemBusqueda item : nuevos) {
            if (item.getNombre() != null && !nombresExistentes.contains(item.getNombre())) {
                principal.add(item);
                nombresExistentes.add(item.getNombre());
            }
        }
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
    
    private void cargarYConfigurarCategorias(Publicador port, HttpServletRequest request) throws ExcepcionGeneral_Exception {
        @SuppressWarnings("unchecked")
        List<String> categoriasExistentes = (List<String>) getServletContext().getAttribute("categorias");

        if (categoriasExistentes == null || categoriasExistentes.isEmpty()) {
            servidor.StringArray catWrapper = port.listarCategorias();
            List<String> categorias = (catWrapper != null)
                    ? new java.util.ArrayList<>(catWrapper.getItem())
                    : new java.util.ArrayList<>();

            getServletContext().setAttribute("categorias", categorias);
        }
    }
    
    private List<DtItemBusqueda> convertirADtItemBusqueda(List<DtEvento> eventos, Publicador port) {
    	
    	
        List<DtItemBusqueda> resultados = new ArrayList<>();
        for (DtEvento evento : eventos) {
            DtItemBusqueda item = new DtItemBusqueda();
            item.setNombre(evento.getNombre());
            item.setDescripcion(evento.getDescripcion());
            item.setImagenUrl(evento.getImagenUrl());
            item.setLink("detalle?evento=" + evento.getNombre());
            item.setTipo("Evento");
            
            String fechaAlta = "";
            try {
                fechaAlta = port.obtenerFechaAltaEvento(evento.getNombre());
            } catch (ExcepcionGeneral_Exception e) {
                System.err.println("Error al obtener fecha de alta para " + evento.getNombre() + ": " + e.getMessage());
            }
            
            item.setFecha(fechaAlta);

            if (evento.getCategorias() != null) {
                item.getCategorias().addAll(evento.getCategorias());
            }
            resultados.add(item);
        }
        return resultados;
    }
    
    private List<DtItemBusqueda> ordenarItems(List<DtItemBusqueda> items, OrdenEvento orden) {
        if (orden == null || orden == OrdenEvento.DEFAULT) {
            return items.stream().sorted((i1, i2) -> {
                String f1 = i1.getFecha() != null ? i1.getFecha() : "";
                String f2 = i2.getFecha() != null ? i2.getFecha() : "";
                return f2.compareTo(f1);
            }).collect(Collectors.toList());
        }

        return items.stream().sorted((i1, i2) -> {
            String n1 = i1.getNombre() != null ? i1.getNombre() : "";
            String n2 = i2.getNombre() != null ? i2.getNombre() : "";
            if (orden == OrdenEvento.NOMBRE_ASC) {
                return n1.compareToIgnoreCase(n2);
            } else if (orden == OrdenEvento.NOMBRE_DESC) {
                return n2.compareToIgnoreCase(n1);
            }
            return 0;
        }).collect(Collectors.toList());
    }
    
    private void configurarVista(HttpServletRequest request, PaginacionInfo<DtItemBusqueda> paginacion, ParametrosRequest params) {
        request.setAttribute("eventos", paginacion.getItems());
        request.setAttribute(PaginacionConfig.ATTR_BUSQUEDA, params.busqueda);
        
        OrdenamientoHelper.configurarAtributosOrdenamiento(request, params.orden);
        
        PaginacionHelper.setearURLsPaginacion(request, paginacion, "/Home", PaginacionConfig.PARAM_BUSQUEDA, PaginacionConfig.PARAM_CATEGORIA, PaginacionConfig.PARAM_ORDEN);
    }
    
    private void manejarError(HttpServletRequest request, String mensaje, Exception e) {
        request.setAttribute(PaginacionConfig.ATTR_ERROR, mensaje);
        e.printStackTrace();
    }
    
    private List<DtItemBusqueda> aplicarFiltroCategoria(List<DtItemBusqueda> items, String categoria) {
        if (categoria == null || categoria.trim().isEmpty()) {
            return items;
        }

        String catLower = categoria.toLowerCase();
        
        return items.stream()
            .filter(item -> item.getCategorias() != null && 
                            item.getCategorias().stream()
                                .anyMatch(dtCat -> dtCat.getNombre().equalsIgnoreCase(catLower)))
            .collect(Collectors.toList());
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