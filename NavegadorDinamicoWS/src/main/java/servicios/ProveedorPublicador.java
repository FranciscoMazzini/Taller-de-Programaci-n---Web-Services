package servicios;

import servidor.Publicador;
import servidor.PublicadorService;

import javax.xml.namespace.QName;
import java.net.URL;
import java.nio.file.Path;
import java.io.FileInputStream;
import java.util.Properties;

public class ProveedorPublicador {

    private static ProveedorPublicador instancia = null;
    private final Publicador puerto;

    private ProveedorPublicador() {
        try {
            // Carga archivo de configuración externo
            String userHome = System.getProperty("user.home");
            Path configPath = Path.of(userHome, ".eventosUY", "configNV.properties");

            Properties props = new Properties();
            try (FileInputStream fis = new FileInputStream(configPath.toFile())) {
                props.load(fis);
            }

            // Lee host, puerto y serviceName (igual que en el servidor)
            String host = props.getProperty("wsdl.host");
            String port = props.getProperty("wsdl.port");
            String serviceName = props.getProperty("wsdl.service.name");

            if (port == null || port.trim().isEmpty()) {
                throw new RuntimeException("Falta propiedad obligatoria wsdl.port en " + configPath);
            }

            if (host == null || host.trim().isEmpty()) {
                host = "localhost";
            }

            if ("0.0.0.0".equals(host)) {
                // 0.0.0.0 sirve para publicar, pero NO para consumir.
                host = "localhost"; // o la IP real si corresponde
            }

            if (serviceName == null || serviceName.trim().isEmpty()) {
                serviceName = "publicador";
            }

            // Construir URL del WSDL como hace el servidor
            String wsdlUrl = "http://" + host + ":" + port + "/" + serviceName + "?wsdl";

            URL url = new URL(wsdlUrl);
            QName qname = new QName("http://Servidor/", "PublicadorService");

            PublicadorService service = new PublicadorService(url, qname);
            this.puerto = service.getPublicadorPort();

            System.out.println("[ProveedorPublicador] Conectado exitosamente a: " + wsdlUrl);

        } catch (Exception e) {
            System.err.println("[ProveedorPublicador] ERROR CRÍTICO al inicializar la conexión.");
            e.printStackTrace();
            throw new RuntimeException("No se pudo inicializar ProveedorPublicador", e);
        }
    }

    public static synchronized ProveedorPublicador obtenerInstancia() {
        if (instancia == null)
            instancia = new ProveedorPublicador();
        return instancia;
    }

    public Publicador obtenerPuerto() {
        return this.puerto;
    }
}




