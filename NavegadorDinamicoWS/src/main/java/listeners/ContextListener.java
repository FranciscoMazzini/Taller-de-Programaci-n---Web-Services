package listeners;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import utils.ordenamiento.OrdenEvento;


@WebListener
public class ContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
    	System.out.println("[DEBUG] ContextListener del NavegadorDinamicoWS inicializado");
    	
        sce.getServletContext().setAttribute("eventos", new servidor.DtEvento[0]);
        sce.getServletContext().setAttribute("categorias", new java.util.ArrayList<String>());
        sce.getServletContext().setAttribute("opcionesOrden", OrdenEvento.getOpcionesOrdenamiento());
        
        System.out.println("Contexto inicializado con datos vacíos.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("ContextListener finalizado.");
    }
}

