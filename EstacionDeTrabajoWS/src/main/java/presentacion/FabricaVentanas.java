package presentacion;

import servidor.DtAsistente;
import servidor.DtEdicionEvento;
import servidor.DtEvento;
import servidor.DtOrganizador;
import servidor.DtPatrocinio;
import servidor.DtTipoRegistro;
import servidor.Publicador;

public class FabricaVentanas {

  private static FabricaVentanas instancia;

  private Publicador puerto;
  private Principal principal;

  private AltaUsuario altaUsuario;
  private AltaAsistente altaAsistente;
  private AltaOrganizador altaOrganizador;
  private AltaEvento altaEvento;
  private AltaInstitucion altaInstitucion;
  private ConsultaUsuario consultaUsuario;
  private ConsultaAsistente consultaAsistente;
  private AltaEdicionEvento altaEdicionEvento;
  private ConsultaEdicionEvento consultaEdicionEvento;
  private ConsultaRegistro consultaRegistro;
  private ConsultaOrganizador consultaOrganizador;
  private RegistroEdicionEvento registroEdicionEvento;
  private ConsultaTipoRegistro consultaTipoRegistro;
  private ConsultaEvento consultaEvento;
  private InformacionTipoRegistro informacionTipoRegistro;
  private IngresoTipoRegistro ingresoTipoRegistro;
  private AltaTipoRegistro altaTipoRegistro;
  private ModificarDatosUsuario modificarDatosUsuario;
  private AltaPatrocinio altaPatrocinio;
  private ConsultaPatrocinio consultaPatrocinio;
  private InformacionPatrocinio informacionPatrocinio;
  private AceptarRechazarEdicion aceptarRechazarEdicion;
 

  private FabricaVentanas() {}

  public static FabricaVentanas getInstance() {
    if (instancia == null)
      instancia = new FabricaVentanas();
    return instancia;
  }

  public void init(Publicador pue, Principal principal) {
    this.puerto = pue;
    this.principal = principal;
  }

  public AltaUsuario getAltaUsuario() {
    if (altaUsuario == null) {
      altaUsuario = new AltaUsuario(puerto, principal);
      altaUsuario.setBounds(40, 40, 360, 160);
    }
    return altaUsuario;
  }

  public AltaAsistente getAltaAsistente() {
    if (altaAsistente == null) {
      altaAsistente = new AltaAsistente(puerto);
      altaAsistente.setBounds(70, 70, 400, 300);
    }
    return altaAsistente;
  }

  public AltaOrganizador getAltaOrganizador() {
    if (altaOrganizador == null) {
      altaOrganizador = new AltaOrganizador(puerto);
      altaOrganizador.setBounds(70, 70, 425, 360);
    }
    return altaOrganizador;
  }
  
  public ConsultaUsuario getConsultaUsuario() {
	    if (consultaUsuario == null) {
	      consultaUsuario = new ConsultaUsuario(puerto, principal);
	      consultaUsuario.setBounds(40, 40, 350, 200);
	    }
	    return consultaUsuario;
	  }
  
  
  public ConsultaAsistente getConsultaAsistente() {
	    if (consultaAsistente == null) {
	      consultaAsistente = new ConsultaAsistente(puerto);
	      consultaAsistente.setBounds(40, 40, 395, 200);
	    }
	    return consultaAsistente;
	  }
  
  public ConsultaOrganizador getConsultaOrganizador() {
	    if (consultaOrganizador == null) {
	      consultaOrganizador = new ConsultaOrganizador();
	      consultaOrganizador.setBounds(40, 40, 390, 280);
	    }
	    return consultaOrganizador;
	  }
  
  public ConsultaEvento getConsultaEvento() {
	    if (consultaEvento == null) {
	      consultaEvento = new ConsultaEvento(puerto, principal);
	      consultaEvento.setBounds(50, 50, 450, 540);
	    }
	    return consultaEvento;
	  }
  
  public ConsultaEdicionEvento getConsultaEdicionEvento() {
	    if (consultaEdicionEvento == null) {
	      consultaEdicionEvento = new ConsultaEdicionEvento(puerto, principal);
	      consultaEdicionEvento.setBounds(50, 40, 380, 620);

	    }
	    return consultaEdicionEvento;
	  }
  
  public ConsultaTipoRegistro getConsultaTipoRegistro() {
	    if (consultaTipoRegistro == null) {
	      consultaTipoRegistro = new ConsultaTipoRegistro(puerto, principal);
	      consultaTipoRegistro.setBounds(50, 50, 400, 250);
	    }
	    return consultaTipoRegistro;
	  }
  
  public ConsultaRegistro getConsultaRegistro() {
	    if (consultaRegistro == null) {
	      consultaRegistro = new ConsultaRegistro(puerto);
	      consultaRegistro.setBounds(50, 50, 600, 400);
	    }
	    return consultaRegistro;
	  }

  public AltaEvento getAltaEvento() {
    if (altaEvento == null) {
      altaEvento = new AltaEvento(puerto);
      altaEvento.setBounds(70, 70, 310, 500);
    }
    return altaEvento;
  }
  
  public AltaInstitucion getAltaInstitucion() {
    if (altaInstitucion == null) {
      altaInstitucion = new AltaInstitucion(puerto);
      altaInstitucion.setBounds(70, 70, 450, 310);
    }
    return altaInstitucion;
  }

 AltaEdicionEvento getAltaEdicionEvento() {
    if (altaEdicionEvento == null) {
      altaEdicionEvento = new AltaEdicionEvento(puerto);
      altaEdicionEvento.setBounds(80, 80, 360, 480);
    }
    return altaEdicionEvento;
  }

  public RegistroEdicionEvento getRegistroEdicionEvento() {
    if (registroEdicionEvento == null) {
      registroEdicionEvento = new RegistroEdicionEvento(puerto);
      registroEdicionEvento.setBounds(50, 50, 450, 260);
    }
    return registroEdicionEvento;
  }
  
  public IngresoTipoRegistro getIngresoTipoRegistro() {
	  if (ingresoTipoRegistro == null) {
		  ingresoTipoRegistro = new IngresoTipoRegistro(puerto);
		  ingresoTipoRegistro.setBounds(50, 50, 400, 300);
	  }
	  return ingresoTipoRegistro;
  }
  
  public AltaTipoRegistro getAltaTipoRegistro() {
	  if (altaTipoRegistro == null) {
		  altaTipoRegistro = new AltaTipoRegistro(puerto, principal);
		  altaTipoRegistro.setBounds(50, 50, 350, 240);
	  }
	  return altaTipoRegistro;
  }

  public ModificarDatosUsuario getModificarDatosUsuario() {
	    if (modificarDatosUsuario == null) {
	      modificarDatosUsuario = new ModificarDatosUsuario(puerto);
	      modificarDatosUsuario.setBounds(50, 50, 450, 450);
	    }
	    return modificarDatosUsuario;
	  }
  
  public AltaPatrocinio getAltaPatrocinio() {
	  if (altaPatrocinio == null) {
		  altaPatrocinio = new AltaPatrocinio(puerto);
		  altaPatrocinio.setBounds(50, 50, 475, 475);
	  }
	  return altaPatrocinio;
  }
 
 public AceptarRechazarEdicion getAceptarRechazarEdicion() {
	 if (aceptarRechazarEdicion == null) {
		 aceptarRechazarEdicion = new AceptarRechazarEdicion(puerto);
	 }
	 return aceptarRechazarEdicion;
 }
  
  public InformacionTipoRegistro getInformacionTipoRegistro() {
	    if (informacionTipoRegistro == null) {
	      informacionTipoRegistro = new InformacionTipoRegistro();
	      informacionTipoRegistro.setBounds(50, 50, 500, 200);
	    }
	    return informacionTipoRegistro;
	  }
  
  public InformacionPatrocinio getInformacionPatrocinio() {
		 if (informacionPatrocinio == null) {
			 informacionPatrocinio = new InformacionPatrocinio(puerto);
			 informacionPatrocinio.setBounds(50, 50, 375, 350);
		 }
		 return informacionPatrocinio;
	 }
  
  public ConsultaPatrocinio getConsultaPatrocinio() {
	  if (consultaPatrocinio == null) {
		  consultaPatrocinio = new ConsultaPatrocinio(puerto);
		  consultaPatrocinio.setBounds(50, 50, 375, 475);
	  }
	  return consultaPatrocinio;
  }
  
  public void mostrarAltaUsuario() {
    getAltaUsuario().setVisible(true);
  }
  
  public void mostrarConsultaUsuario() {
	    ConsultaUsuario ventana = getConsultaUsuario();
	    ventana.cargarUsuarios();
	    ventana.setVisible(true);
	  }

  public void mostrarAltaEvento() {
	AltaEvento ventana = getAltaEvento();
	ventana.cargarCategorias();
    ventana.setVisible(true);
    
  }

  public void mostrarAltaInstitucion() {
    getAltaInstitucion().setVisible(true);
  }

  public void mostrarAltaEdicionEvento() {
    AltaEdicionEvento ventana = getAltaEdicionEvento();
    ventana.cargarOrganizadores();
    ventana.cargarEventos();
    ventana.setVisible(true);
  }

  public void mostrarRegistroEdicionEvento() {
    RegistroEdicionEvento ventana = getRegistroEdicionEvento();
    ventana.cargarDatos();
    ventana.setVisible(true);
  }


  public void mostrarConsultaRegistro() {
    ConsultaRegistro ventana = getConsultaRegistro();
    ventana.cargarUsuarios();
    ventana.setVisible(true);
  }
  
  public void mostrarConsultaTipoRegistro() {
	    ConsultaTipoRegistro ventana = getConsultaTipoRegistro();
	    ventana.cargarEventos();
	    ventana.setVisible(true);
	  } 

  public void mostrarConsultaEdicionEvento() {
	    ConsultaEdicionEvento ventana = getConsultaEdicionEvento();
	    ventana.cargarEventos();
	    ventana.setVisible(true);
	  }

	  public void mostrarConsultaEdicionEvento(DtEvento evento, DtEdicionEvento edicion) {
	    ConsultaEdicionEvento ventana = getConsultaEdicionEvento();
	    ventana.cargarDatos(evento, edicion);
	    ventana.setVisible(true);
	  }




	public void mostrarConsultaEvento() {
	    ConsultaEvento ventana = getConsultaEvento();
	    ventana.cargarEventos();
	    ventana.setVisible(true);
	  }

  public void mostrarAltaAsistente() {
    AltaAsistente ventana = getAltaAsistente();
    ventana.cargarInstituciones();
    ventana.setVisible(true);
  }

  public void mostrarAltaOrganizador() {
    getAltaOrganizador().setVisible(true);
  }

  public void mostrarInformacionAsistente(DtAsistente seleccionado) {
    ConsultaAsistente ventana = getConsultaAsistente();
    ventana.cargarDatosAsis(seleccionado);
    ventana.setVisible(true);
  }

  public void mostrarInformacionOrganizador(DtOrganizador seleccionado) {
    ConsultaOrganizador ventana = getConsultaOrganizador();
    ventana.cargarDatosOrg(seleccionado);
    ventana.setVisible(true);
  }

  public void mostrarInformacionTipoRegistro(DtTipoRegistro tipo) {
	  InformacionTipoRegistro ventana = getInformacionTipoRegistro();
	  ventana.cargarDatos(tipo);
	  ventana.setVisible(true);
  }
	  
	  public void mostrarInformacionPatrocinio(DtEvento eventoSel, DtEdicionEvento edicionSel, DtPatrocinio Patrocinio ) {
		  ConsultaPatrocinio ventana = getConsultaPatrocinio();
		  ventana.cargarDatosPatrocinio(eventoSel, edicionSel, Patrocinio);
	    ventana.setVisible(true);
	  }
	  
	  public void mostrarConsultaPatrocinio() {
		  ConsultaPatrocinio ventana = getConsultaPatrocinio();
		  ventana.cargarDatos();
		  ventana.setVisible(true);
	  }
	  public void mostrarInformacionPatrocinio(String nombreEvento, String nombreEdicion, DtPatrocinio patrocinio) {
		  InformacionPatrocinio ventana = getInformacionPatrocinio();
		  ventana.cargarDatos(nombreEvento, nombreEdicion, patrocinio);
		  ventana.setVisible(true);	  
	  }
	  
  public void ingresarTipoRegistro(DtEvento evento, DtEdicionEvento edicion) {
	  IngresoTipoRegistro ventana = getIngresoTipoRegistro();
	  ventana.cargarDatos(evento, edicion);
	  ventana.setVisible(true);
  }
  
  public void mostrarAltaTipoRegistro() {
	  AltaTipoRegistro ventana = getAltaTipoRegistro();
	  ventana.cargarEventos();
	  ventana.setVisible(true);
  }

  public void mostrarModificarDatosUsuario() {
    ModificarDatosUsuario ventana = getModificarDatosUsuario();
    ventana.cargarUsuarios();
    ventana.setVisible(true);
  }

  public void mostrarAltaPatrocinio() {
	  AltaPatrocinio ventana = getAltaPatrocinio();
	  ventana.cargarDatos();
	  ventana.setVisible(true);
  }
  
  
  public void mostrarAceptarRechazarEdicion() {
	    AceptarRechazarEdicion ventana = getAceptarRechazarEdicion();
	    ventana.cargarDatos();
	    ventana.setVisible(true);
	  }
}