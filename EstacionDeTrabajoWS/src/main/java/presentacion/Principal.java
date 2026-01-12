package presentacion;

import servidor.DtAsistente;
import servidor.DtEdicionEvento;
import servidor.DtEvento;
import servidor.DtOrganizador;
import servidor.DtPatrocinio;
import servidor.DtTipoRegistro;
import servidor.Publicador;
import servidor.PublicadorService;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

import java.io.FileInputStream;
import java.nio.file.Path;
import java.net.URL;
import java.util.Properties;

import javax.xml.namespace.QName;




public class Principal {
    private JDesktopPane desktop;
    private JFrame frmGestionDeEventos;
    private Publicador puerto;
    private FabricaVentanas fabricaVentanas;


  public Principal() {
    initialize();
    
    try {
        // Carga archivo de configuración externo: ~/.eventosUY/configET.properties
        String userHome = System.getProperty("user.home");
        Path configPath = Path.of(userHome, ".eventosUY", "configET.properties");

        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(configPath.toFile())) {
            props.load(fis);
        }

        // Lee host, puerto y nombre del servicio
        String host = props.getProperty("wsdl.host");
        String port = props.getProperty("wsdl.port");
        String serviceName = props.getProperty("wsdl.service.name");

        if (port == null || port.trim().isEmpty()) {
            throw new RuntimeException("Error crítico: 'wsdl.port' no se encontró en " + configPath);
        }

        if (host == null || host.trim().isEmpty()) {
            host = "localhost";
        }

        // 0.0.0.0 sirve para PUBLICAR en el servidor, pero NO para el cliente
        if ("0.0.0.0".equals(host)) {
            host = "localhost"; // o la IP real del servidor
        }

        if (serviceName == null || serviceName.trim().isEmpty()) {
            serviceName = "publicador";
        }

        // Construir URL del WSDL
        String wsdlUrl = "http://" + host + ":" + port + "/" + serviceName + "?wsdl";
        URL url = new URL(wsdlUrl);
        QName qname = new QName("http://Servidor/", "PublicadorService");

        PublicadorService service = new PublicadorService(url, qname);
        this.puerto = service.getPublicadorPort();

        System.out.println("[EstacionDeTrabajo] Conectada a: " + wsdlUrl);

    } catch (Exception e) {
        System.err.println("[EstacionDeTrabajo] Error crítico al inicializar la conexión con el Web Service.");
        e.printStackTrace();
        System.exit(1);
    }



        fabricaVentanas = FabricaVentanas.getInstance();
        fabricaVentanas.init(this.puerto,this);

    
    desktop.add(fabricaVentanas.getAltaUsuario());
    desktop.add(fabricaVentanas.getAltaAsistente());
    desktop.add(fabricaVentanas.getAltaOrganizador());
    desktop.add(fabricaVentanas.getConsultaUsuario());
    desktop.add(fabricaVentanas.getConsultaAsistente());
    desktop.add(fabricaVentanas.getConsultaOrganizador());
    desktop.add(fabricaVentanas.getConsultaEvento());
    desktop.add(fabricaVentanas.getConsultaEdicionEvento());
    desktop.add(fabricaVentanas.getConsultaPatrocinio());
    desktop.add(fabricaVentanas.getInformacionPatrocinio());
    desktop.add(fabricaVentanas.getConsultaTipoRegistro());
    desktop.add(fabricaVentanas.getInformacionTipoRegistro());
    desktop.add(fabricaVentanas.getConsultaRegistro());
    desktop.add(fabricaVentanas.getAltaEvento());
    desktop.add(fabricaVentanas.getAltaInstitucion());
    desktop.add(fabricaVentanas.getAltaEdicionEvento());
    desktop.add(fabricaVentanas.getRegistroEdicionEvento());
    desktop.add(fabricaVentanas.getAltaTipoRegistro());
    desktop.add(fabricaVentanas.getIngresoTipoRegistro());
    desktop.add(fabricaVentanas.getModificarDatosUsuario());
    desktop.add(fabricaVentanas.getAltaPatrocinio());
    desktop.add(fabricaVentanas.getAceptarRechazarEdicion());
    
  }

   
  /** Esto es para que corra la ventana pricipal.*/
  public static void main(String[] args) {
        
    EventQueue.invokeLater(new Runnable() {
      public void run() {
        try {
          Principal window = new Principal();
          window.frmGestionDeEventos.setVisible(true);
          } catch (Exception e) {
          e.printStackTrace();
          }
        }
      });
  }

  private void initialize() {
    frmGestionDeEventos = new JFrame();
    frmGestionDeEventos.setTitle("Gestion de Eventos 1.0");
    frmGestionDeEventos.setBounds(100, 100, 900, 800);
    frmGestionDeEventos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    JMenuBar menuBar = new JMenuBar();
    frmGestionDeEventos.setJMenuBar(menuBar);

    JMenu menuEventos = new JMenu("Eventos");
    menuBar.add(menuEventos);
        
    JMenu menuEdiciones = new JMenu("Ediciones");
    menuBar.add(menuEdiciones);
        
    JMenu menuInstitucion = new JMenu("Instituciones");
    menuBar.add(menuInstitucion);
        
    JMenu menuUsuario = new JMenu("Usuarios");
    menuBar.add(menuUsuario);
        
    JMenu menuPatrocinio = new JMenu("Patrocinios");
    menuBar.add(menuPatrocinio);
        
    JMenu menuRegistro = new JMenu("Tipo de Registros");
    menuBar.add(menuRegistro);
        
    JMenu menuCargaDatos = new JMenu("Carga Datos");
    menuBar.add(menuCargaDatos);
     
    JMenuItem menuItemAltaEvento = new JMenuItem("Alta de Evento");
    menuItemAltaEvento.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent e) {
          fabricaVentanas.mostrarAltaEvento();
        }
    });
    menuEventos.add(menuItemAltaEvento);
    
    JMenuItem menuItemEdicionEvento = new JMenuItem("Alta de Edición de Evento");
    menuItemEdicionEvento.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarAltaEdicionEvento();
        }
    });
    menuEdiciones.add(menuItemEdicionEvento);
        
      
    JMenuItem menuItemAltaInstitucion = new JMenuItem("Alta de Institución");
    menuItemAltaInstitucion.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarAltaInstitucion();
        }
    });
    menuInstitucion.add(menuItemAltaInstitucion);
	
    JMenuItem menuItemAltaPatrocinio = new JMenuItem("Alta de Patrocinio");
    menuItemAltaPatrocinio.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarAltaPatrocinio();
        }
    });
   
    menuPatrocinio.add(menuItemAltaPatrocinio);   
   
    JMenuItem menuItemAltaTipoRegistro = new JMenuItem("Alta de Tipo de Registro");
    menuItemAltaTipoRegistro.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarAltaTipoRegistro();
        }
    });
    menuRegistro.add(menuItemAltaTipoRegistro);   
        
    JMenuItem menuItemAltaUsuario = new JMenuItem("Alta de Usuario");
    menuItemAltaUsuario.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarAltaUsuario();
        }
    });
    menuUsuario.add(menuItemAltaUsuario);

       
    JMenuItem menuItemConsultaEvento = new JMenuItem("Consulta de Evento");
    menuItemConsultaEvento.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarConsultaEvento();
        }
    });
    menuEventos.add(menuItemConsultaEvento);
    
    JMenuItem menuConsultaEdicionEvento = new JMenuItem("Consulta de Edicion de Evento");
    menuConsultaEdicionEvento.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
        	fabricaVentanas.mostrarConsultaEdicionEvento();
        }
    });
    menuEdiciones.add(menuConsultaEdicionEvento);

    
    JMenuItem menuItemConsultaPatrocinio = new JMenuItem("Consulta de Patrocinio");
    menuItemConsultaPatrocinio.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarConsultaPatrocinio();
        }
    });
    menuPatrocinio.add(menuItemConsultaPatrocinio);

    
    

    JMenuItem menuItemConsultaRegistro = new JMenuItem("Consulta de Registro");
    menuItemConsultaRegistro.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarConsultaRegistro();
        }
    });
    menuUsuario.add(menuItemConsultaRegistro);
 
    JMenuItem menuItemModificarDatosUsuario = new JMenuItem("Modificar Datos de Usuario");
    menuItemModificarDatosUsuario.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarModificarDatosUsuario();
        }
    });
    menuUsuario.add(menuItemModificarDatosUsuario);

    JMenuItem menuItemRegistroEdicion = new JMenuItem("Registro a Edición de Evento");
    menuItemRegistroEdicion.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarRegistroEdicionEvento();
        }
    });
    menuEdiciones.add(menuItemRegistroEdicion);
        
    JMenuItem menuItemAceptarRechazarEdicion = new JMenuItem("Aceptar/Rechazar Edición de Evento");
    menuItemAceptarRechazarEdicion.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarAceptarRechazarEdicion();
        }
    });
    menuEdiciones.add(menuItemAceptarRechazarEdicion);
        

    
    JMenuItem menuItemConsultaTipoRegistro = new JMenuItem("Consulta de Tipo de Registro");
    menuItemConsultaTipoRegistro.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarConsultaTipoRegistro();
        }
    });
    menuRegistro.add(menuItemConsultaTipoRegistro);
    
    JMenuItem menuItemConsulta = new JMenuItem("Consulta de Usuario");
    menuItemConsulta.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            fabricaVentanas.mostrarConsultaUsuario();
        }
    });
    menuUsuario.add(menuItemConsulta);
        

    JMenuItem menuItemCargaDeDatos = new JMenuItem("Carga de Datos");
    menuItemCargaDeDatos.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            try {
            	puerto.cargarDatos();
        } catch (Exception ex) {
          System.out.println(ex.getMessage());
        }
        }
    });
    menuCargaDatos.add(menuItemCargaDeDatos);

    desktop = new JDesktopPane();
    frmGestionDeEventos.getContentPane().add(desktop);
  }

  public void mostrarAltaAsistente() {
	  fabricaVentanas.mostrarAltaAsistente();
  }

  public void mostrarAltaOrganizador() {
	  fabricaVentanas.mostrarAltaOrganizador();
  }

  public void mostrarInformacionAsistente(DtAsistente seleccionado) {
	  fabricaVentanas.mostrarInformacionAsistente(seleccionado);
  }
  
  public void mostrarInformacionOrganizador(DtOrganizador seleccionado) {
	  fabricaVentanas.mostrarInformacionOrganizador(seleccionado);
  }
  
  public void mostrarRegistroEdicionEvento() {
	  fabricaVentanas.mostrarRegistroEdicionEvento();
  }
 
  public void mostrarInformacionTipoRegistro(DtTipoRegistro tipo) {
	  fabricaVentanas.mostrarInformacionTipoRegistro(tipo);
  }

  public void mostrarConsultaEdicionEvento(DtEvento evento, DtEdicionEvento edicion) {
	  fabricaVentanas.mostrarConsultaEdicionEvento(evento, edicion);
  }
  
  public void mostrarInformacionPatrocinio(DtEvento eve, DtEdicionEvento edi, DtPatrocinio patro) {
	  fabricaVentanas.mostrarInformacionPatrocinio(eve, edi, patro);
  }
  
  public void mostrarInformacionPatrocinio(String nombreEvento, String nombreEdicion, DtPatrocinio patrocinio) {
	  fabricaVentanas.mostrarInformacionPatrocinio(nombreEvento, nombreEdicion, patrocinio);
  }
 
  public void ingresarTipoRegistro(DtEvento evento, DtEdicionEvento edicion) {
	  fabricaVentanas.ingresarTipoRegistro(evento, edicion);
  }
 
    
}