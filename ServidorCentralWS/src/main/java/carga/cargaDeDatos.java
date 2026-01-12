
package carga;

import dominio.NivelDePatrocinio;
import excepciones.ExcepcionGeneral;
import interfaces.IControladorEvento;
import interfaces.IControladorUsuario;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/**Clase para cargar los datos.*/
public class cargaDeDatos {
	
  private IControladorEvento controladorE;
  private IControladorUsuario controladorU;
	
  /**Carga.*/
  public cargaDeDatos(IControladorUsuario icu, IControladorEvento ice) {
    this.controladorU = icu;
    this.controladorE = ice;
  }
  
  /**Carga de datos.*/
  public void cargarDatos() throws ExcepcionGeneral{
	
    // Instituciones
    controladorU.altaInstitucion("Facultad de Ingeniería", "Facultad de Ingeniería de la Universidad de la República", "https://www.fing.edu.uy");
    controladorU.altaInstitucion("ORT Uruguay", "Universidad privada enfocada en tecnología y gestión", "https://ort.edu.uy");
    controladorU.altaInstitucion("Universidad Católica del Uruguay", "Institución de educación superior privada", "https://www.ucu.edu.uy");
    controladorU.altaInstitucion("Antel", "Empresa estatal de telecomunicaciones", "https://antel.com.uy");
    controladorU.altaInstitucion("Agencia Nacional de Investigación e Innovación (ANII)", "Fomenta la investigación y la innovación en Uruguay", "https://anii.org.uy");

    // Asistentes nickname nombre email apellido fechanac institucion
    controladorU.altaAsistente("atorres", "Ana", "atorres@gmail.com" , "123.torres", "img/IMG-US01.jpg", "Torres", LocalDate.of(1990, 5, 12), "Facultad de Ingeniería");
    controladorU.altaAsistente("msilva", "Martin", "martin.silva@fing.edu.uy", "msilva2025", null, "Silva", LocalDate.of(1987, 8, 21), "Facultad de Ingeniería");
    controladorU.altaAsistente("sofirod", "Sofia", "srodriguez@outlook.com", "srod.abc1", "img/IMG-US03.jpeg", "Rodriguez", LocalDate.of(1995, 2, 3), "Universidad Católica del Uruguay");
    controladorU.altaAsistente("vale23", "Valentina", "valentina.costa@mail.com", "valen11c", "img/IMG-US07.jpeg", "Costa", LocalDate.of(1992, 12, 1), null);
    controladorU.altaAsistente("luciag", "Lucía", "lucia.garcia@mail.com", "garcia.22l", "img/IMG-US08.jpeg", "García", LocalDate.of(1993, 11, 9), null);
    controladorU.altaAsistente("andrearod", "Andrea", "andrea.rod@mail.com", "rod77and", "img/IMG-US09.jpeg", "Rodríguez", LocalDate.of(2000, 6, 10), "Agencia Nacional de Investigación e Innovación (ANII)");
    controladorU.altaAsistente("AnaG", "Ana", "ana.gomez@hotmail.com", "gomez88a", "img/IMG-US12.png", "Gómez", LocalDate.of(1998, 3, 15), null);
    controladorU.altaAsistente("JaviL", "Javier", "javier.lopez@outlook.com", "jl99lopez", "img/IMG-US13.jpeg", "López", LocalDate.of(1995, 7, 22), null);
    controladorU.altaAsistente("MariR", "María", "maria.rodriguez@gmail.com", "maria55r", "img/IMG-US14.jpeg", "Rodríguez", LocalDate.of(2000, 11, 10), null);
    controladorU.altaAsistente("SofiM", "Sofía", "sofia.martinez@yahoo.com", "smarti99z", "img/IMG-US15.jpeg", "Martínez", LocalDate.of(1997, 2, 5), null);
    
    // Organizadores nickname, nombre, email, link, descripcion
    controladorU.altaOrganizador("miseventos", "MisEventos", "contacto@miseventos.com", "22miseventos", "img/IMG-US04.jpeg", "https://miseventos.com", "Empresa de organización de eventos.");
	controladorU.altaOrganizador("techcorp", "Corporación Tecnológica", "info@techcorp.com", "tech25corp", null, null, "Empresa líder en tecnologías de la información.");
    controladorU.altaOrganizador("imm", "Intendencia de Montevideo", "contacto@imm.gub.uy", "imm2025", "img/IMG-US06.png", "https://montevideo.gub.uy", "Gobierno departamental de Montevideo.");
    controladorU.altaOrganizador("udelar", "Universidad de la República", "contacto@udelar.edu.uy", "25udelar", null, "https://udelar.edu.uy", "Universidad pública de Uruguay.");
    controladorU.altaOrganizador("mec", "Ministerio de Educación y Cultura", "mec@mec.gub.uy", "mec2025ok", "img/IMG-US11.png", "https://mec.gub.uy", "Institución pública promotora de cultura.");

    
    
    
    // Categorias
    controladorE.altaCategoria("Tecnología"); // 1
    controladorE.altaCategoria("Innovación"); // 2
    controladorE.altaCategoria("Literatura"); // 3
    controladorE.altaCategoria("Cultura"); // 4
    controladorE.altaCategoria("Música"); // 5
    controladorE.altaCategoria("Deporte"); // 6
    controladorE.altaCategoria("Salud"); // 7
    controladorE.altaCategoria("Entretenimiento"); // 8
    controladorE.altaCategoria("Agro"); // 9
    controladorE.altaCategoria("Negocios"); // 10
    controladorE.altaCategoria("Moda"); // 11
    controladorE.altaCategoria("Investigación"); // 12

    // Eventos
    controladorE.altaEvento("Conferencia de Tecnología", "CONFTEC", "Evento sobre innovación tecnológica", LocalDate.of(2025, 1, 10), "img/default.jpg", new ArrayList<>(Arrays.asList("Tecnología", "Innovación")));
    controladorE.altaEvento("Feria del Libro", "FERLIB", "Encuentro anual de literatura", LocalDate.of(2025, 2, 1), "img/IMG-EV02.jpeg", new ArrayList<>(Arrays.asList("Literatura", "Cultura")));
    controladorE.altaEvento("Montevideo Rock", "MONROCK", "Festival de rock con artistas nacionales e internacionales", LocalDate.of(2023, 3, 15), "img/IMG-EV03.jpeg", new ArrayList<>(Arrays.asList("Cultura", "Música")));
    controladorE.altaEvento("Maratón de Montevideo", "MARATON", "Competencia deportiva anual en la capital", LocalDate.of(2022, 1, 1), "img/IMG-EV04.png", new ArrayList<>(Arrays.asList("Deporte", "Salud")));
    controladorE.altaEvento("Montevideo Comics", "COMICS", "Convención de historietas, cine y cultura geek", LocalDate.of(2024, 4, 10), "img/IMG-EV05.png", new ArrayList<>(Arrays.asList("Cultura", "Entretenimiento")));
    controladorE.altaEvento("Expointer Uruguay", "EXPOAGRO", "Exposición internacional agropecuaria y ganadera", LocalDate.of(2024, 12, 12), "img/IMG-EV06.png", new ArrayList<>(Arrays.asList("Agro", "Negocios")));
    controladorE.altaEvento("Montevideo Fashion Week", "MFASHION", "Pasarela de moda uruguaya e internacional", LocalDate.of(2025, 7, 20), "img/default.jpg", new ArrayList<>(Arrays.asList("Cultura", "Moda")));
    controladorE.altaEvento("Global", "GBL", "Aventureros en grupo", LocalDate.of(2025, 1, 1), "img/IMG-EV08.jpeg", new ArrayList<>(Arrays.asList("Cultura")));
    
    
    
    // Ediciones de Evento 
    // nomEve, nomEdi, sig, fecAl, fecIni, fecFin, ciu, pais, nicknameO, tiposVacios, img, vid
    controladorE.altaEdicionEvento("Montevideo Rock", "Montevideo Rock 2025", "MONROCK25", LocalDate.of(2025, 3, 12), LocalDate.of(2025, 11, 20), LocalDate.of(2025, 11, 22), "Montevideo", "Uruguay", "imm", new HashMap<>(), "img/IMG-EDEV01.jpeg", "https://www.youtube.com/watch?v=YFbRrUX04tU");
    controladorE.cambiarEstadoConfirmada("Montevideo Rock", "Montevideo Rock 2025");

    controladorE.altaEdicionEvento("Maratón de Montevideo", "Maratón de Montevideo 2025", "MARATON25", LocalDate.of(2025, 2, 5), LocalDate.of(2025, 9, 14), LocalDate.of(2025, 9, 14), "Montevideo", "Uruguay", "imm", new HashMap<>(), "img/IMG-EDEV02.png", "https://www.youtube.com/watch?v=Pg7Jw787MgE");
    controladorE.cambiarEstadoConfirmada("Maratón de Montevideo", "Maratón de Montevideo 2025");

    controladorE.altaEdicionEvento("Maratón de Montevideo", "Maratón de Montevideo 2024", "MARATON24", LocalDate.of(2024, 4, 21), LocalDate.of(2024, 9, 14), LocalDate.of(2024, 9, 14),  "Montevideo", "Uruguay", "imm", new HashMap<>(), "img/IMG-EDEV03.jpeg", "https://www.youtube.com/watch?v=hxDn4EEMank");
    controladorE.cambiarEstadoConfirmada("Maratón de Montevideo", "Maratón de Montevideo 2024");
	
    controladorE.altaEdicionEvento("Maratón de Montevideo", "Maratón de Montevideo 2022", "MARATON22", LocalDate.of(2022, 5, 21), LocalDate.of(2022, 9, 14), LocalDate.of(2022, 9, 14), "Montevideo", "Uruguay", "imm", new HashMap<>(), "img/IMG-EDEV04.jpeg", "");
    controladorE.cambiarEstadoRechazada("Maratón de Montevideo", "Maratón de Montevideo 2022");

    controladorE.altaEdicionEvento("Montevideo Comics", "Montevideo Comics 2024", "COMICS24", LocalDate.of(2024, 6, 20), LocalDate.of(2024, 7, 18), LocalDate.of(2024, 7, 21), "Montevideo", "Uruguay", "miseventos", new HashMap<>(), "img/IMG-EDEV05.jpeg", "https://www.youtube.com/watch?v=4n0itnXxCMg");
    controladorE.cambiarEstadoConfirmada("Montevideo Comics", "Montevideo Comics 2024");
	
    controladorE.altaEdicionEvento("Montevideo Comics", "Montevideo Comics 2025", "COMICS25", LocalDate.of(2025, 7, 4), LocalDate.of(2025, 8, 4), LocalDate.of(2025, 8, 6), "Montevideo", "Uruguay", "miseventos", new HashMap<>(), "img/IMG-EDEV06.jpeg", "https://www.youtube.com/watch?v=jRJt4i7G-SY");
    controladorE.cambiarEstadoConfirmada("Montevideo Comics", "Montevideo Comics 2025");

    controladorE.altaEdicionEvento("Expointer Uruguay", "Expointer Uruguay 2025", "EXPOAGRO25", LocalDate.of(2025, 2, 1), LocalDate.of(2025, 9, 11), LocalDate.of(2025, 9, 17), "Durazno", "Uruguay", "miseventos", new HashMap<>(), "img/IMG-EDEV07.jpeg", "https://www.youtube.com/watch?v=NFjb-JujCCY");

    controladorE.altaEdicionEvento("Conferencia de Tecnología", "Tecnología Punta del Este 2026", "CONFTECH26", LocalDate.of(2025, 8, 1), LocalDate.of(2026, 4, 6), LocalDate.of(2026, 4, 10), "Punta del Este", "Uruguay", "udelar", new HashMap<>(), "img/IMG-EDEV08.jpeg", "https://www.youtube.com/watch?v=IPukuYb9xWw");
    controladorE.cambiarEstadoConfirmada("Conferencia de Tecnología", "Tecnología Punta del Este 2026");

    controladorE.altaEdicionEvento("Conferencia de Tecnología", "Mobile World Congress 2025", "MWC", LocalDate.of(2025, 8, 21), LocalDate.of(2025, 12, 12), LocalDate.of(2025, 12, 15), "Barcelona",  "España",  "techcorp", new HashMap<>(), "img/default.jpg", "https://www.youtube.com/watch?v=zNVbgEJfgz8");
    controladorE.cambiarEstadoConfirmada("Conferencia de Tecnología", "Mobile World Congress 2025");

    controladorE.altaEdicionEvento("Conferencia de Tecnología", "Web Summit 2026", "WS26", LocalDate.of(2025, 6, 4), LocalDate.of(2026, 1, 13), LocalDate.of(2026, 2, 1), "Lisboa",  "Portugal", "techcorp", new HashMap<>(), "img/default.jpg", "");
    controladorE.cambiarEstadoConfirmada("Conferencia de Tecnología", "Web Summit 2026");
 
    controladorE.altaEdicionEvento("Montevideo Fashion Week", "Montevideo Fashion Week 2026", "MFW26", LocalDate.of(2025, 10, 2), LocalDate.of(2026, 2, 16), LocalDate.of(2026, 2, 20), "Nueva York", "Estados Unidos", "mec", new HashMap<>(), "img/IMG-EDEV11.jpeg", "");
    
    controladorE.altaEdicionEvento("Global", "Descubre la Magia de Machu Picchu", "MAPI25", LocalDate.of(2025, 8, 7), LocalDate.of(2025, 11, 10), LocalDate.of(2025, 11, 30), "Cusco", "Perú", "miseventos", new HashMap<>(), "img/IMG-EDEV12.jpeg", "");
    controladorE.cambiarEstadoConfirmada("Global", "Descubre la Magia de Machu Picchu");
	
    // Tipos de Registro evento.getNombre(), edicion.getNombre(), nombre, descripcion, costo, cupo
    controladorE.altaTipoDeRegistroCarga("Montevideo Rock", "Montevideo Rock 2025", "General", "Acceso general a Montevideo Rock (2 días)", 1500f, 2000);
    controladorE.altaTipoDeRegistroCarga("Montevideo Rock", "Montevideo Rock 2025", "VIP", "Incluye backstage + acceso preferencial", 4000f, 200);
    controladorE.altaTipoDeRegistroCarga("Maratón de Montevideo", "Maratón de Montevideo 2025", "Corredor 42K", "Inscripción a la maratón completa", 1200f, 499);
    controladorE.altaTipoDeRegistroCarga("Maratón de Montevideo", "Maratón de Montevideo 2025", "Corredor 21K", "Inscripción a la media maratón", 800f, 700);
    controladorE.altaTipoDeRegistroCarga("Maratón de Montevideo", "Maratón de Montevideo 2025", "Corredor 10K", "Inscripción a la carrera 10K", 500f, 1000);
    controladorE.altaTipoDeRegistroCarga("Maratón de Montevideo", "Maratón de Montevideo 2024", "Corredor 42K", "Inscripción a la maratón completa", 1000f, 300);
    controladorE.altaTipoDeRegistroCarga("Maratón de Montevideo", "Maratón de Montevideo 2024", "Corredor 21K", "Inscripción a la media maratón", 500f, 500);
    controladorE.altaTipoDeRegistroCarga("Maratón de Montevideo", "Maratón de Montevideo 2022", "Corredor 42K", "Inscripción a la maratón completa", 1100f, 450);
    controladorE.altaTipoDeRegistroCarga("Maratón de Montevideo", "Maratón de Montevideo 2022", "Corredor 21K", "Inscripción a la media maratón", 900f, 750);
    controladorE.altaTipoDeRegistroCarga("Maratón de Montevideo", "Maratón de Montevideo 2022", "Corredor 10K", "Inscripción a la carrera 10K", 650f, 1400);
    controladorE.altaTipoDeRegistroCarga("Montevideo Comics", "Montevideo Comics 2024", "General", "Entrada para los 4 días de Montevideo Comics", 600f, 1500);
    controladorE.altaTipoDeRegistroCarga("Montevideo Comics", "Montevideo Comics 2024", "Cosplayer", "Entrada especial con acreditación para concurso cosplay", 300f, 50);
    controladorE.altaTipoDeRegistroCarga("Montevideo Comics", "Montevideo Comics 2025", "General", "Entrada para los 4 días de Montevideo Comics", 800f, 1000);
    controladorE.altaTipoDeRegistroCarga("Montevideo Comics", "Montevideo Comics 2025", "Cosplayer", "Entrada especial con acreditación para concurso cosplay", 500f, 100);
    controladorE.altaTipoDeRegistroCarga("Expointer Uruguay", "Expointer Uruguay 2025", "General", "Acceso a la exposición agropecuaria", 300f, 5000);
    controladorE.altaTipoDeRegistroCarga("Expointer Uruguay", "Expointer Uruguay 2025", "Empresarial", "Acceso para empresas + networking", 2000f, 5);
    controladorE.altaTipoDeRegistroCarga("Conferencia de Tecnología", "Tecnología Punta del Este 2026", "Full", "Acceso ilimitado + Cena de gala", 1800f, 300);
    controladorE.altaTipoDeRegistroCarga("Conferencia de Tecnología", "Tecnología Punta del Este 2026", "General", "Acceso general", 1500f, 500);
    controladorE.altaTipoDeRegistroCarga("Conferencia de Tecnología", "Tecnología Punta del Este 2026", "Estudiante", "Acceso para estudiantes", 1000f, 50);
    controladorE.altaTipoDeRegistroCarga("Conferencia de Tecnología", "Mobile World Congress 2025", "Full", "Acceso ilimitado + Cena de gala", 750f, 550);
	controladorE.altaTipoDeRegistroCarga("Conferencia de Tecnología", "Mobile World Congress 2025", "General", "Acceso general", 500f, 400);
	controladorE.altaTipoDeRegistroCarga("Conferencia de Tecnología", "Mobile World Congress 2025", "Estudiante", "Acceso para estudiantes", 250f, 400);
	controladorE.altaTipoDeRegistroCarga("Conferencia de Tecnología", "Web Summit 2026", "Full", "Acceso ilimitado + Cena de gala", 900f, 30);
	controladorE.altaTipoDeRegistroCarga("Conferencia de Tecnología", "Web Summit 2026", "General", "Acceso general", 650f, 5);
	controladorE.altaTipoDeRegistroCarga("Conferencia de Tecnología", "Web Summit 2026", "Estudiante", "Acceso para estudiantes", 300f, 1);
	controladorE.altaTipoDeRegistroCarga("Montevideo Fashion Week", "Montevideo Fashion Week 2026", "Full", "Acceso a todos los eventos de la semana", 450f, 50);
	controladorE.altaTipoDeRegistroCarga("Montevideo Fashion Week", "Montevideo Fashion Week 2026", "Visitante", "Acceso parcial a los eventos de la semana", 150f, 25);

	controladorE.altaTipoDeRegistroCarga("Global", "Descubre la Magia de Machu Picchu", "plus50", "Viaje para personas con más de 50 años", 250f, 10);
	controladorE.altaTipoDeRegistroCarga("Global", "Descubre la Magia de Machu Picchu", "Mayores", "Viaje para personas con más de 18 años", 300f, 20);
	
    // Patrocinios 
	// String nombreEvento, String nombreEdicion, String nombreInstitucion, NivelDePatrocinio nivel, float aporteEconomico, String nombreTipoRegistro, int cantRegistros, String codPatrocinio
    controladorE.altaPatrocinioCarga("Conferencia de Tecnología", "Tecnología Punta del Este 2026", "Facultad de Ingeniería", NivelDePatrocinio.Oro, 20000f, "Estudiante", 4, "TECHUDELAR", LocalDate.of(2025, 8, 21));
	controladorE.altaPatrocinioCarga("Conferencia de Tecnología", "Tecnología Punta del Este 2026", "Agencia Nacional de Investigación e Innovación (ANII)", NivelDePatrocinio.Plata, 10000f, "General", 1, "TECHANII", LocalDate.of(2025, 8, 20));
	controladorE.altaPatrocinioCarga("Maratón de Montevideo", "Maratón de Montevideo 2025", "Antel", NivelDePatrocinio.Platino, 25000f, "Corredor 10K", 10, "CORREANTEL", LocalDate.of(2025, 3, 4));
	controladorE.altaPatrocinioCarga("Expointer Uruguay", "Expointer Uruguay 2025", "Universidad Católica del Uruguay", NivelDePatrocinio.Bronce, 15000f, "General", 10, "EXPOCAT", LocalDate.of(2025, 5, 5));

    // Registros 
	// asistente.getNickname(), evento.getNombre(), edicion.getNombre(), tipoRegistro.getNombre(), LocalDate fechareg, String codigoPatrocinio
    controladorE.registrarAsistenteCarga("sofirod", "Montevideo Rock", "Montevideo Rock 2025", "VIP", LocalDate.of(2025, 5, 14), null);
	controladorE.registrarAsistenteCarga("sofirod", "Maratón de Montevideo", "Maratón de Montevideo 2024", "Corredor 21K", LocalDate.of(2024, 7, 30), null);
	controladorE.registrarAsistenteCarga("andrearod", "Conferencia de Tecnología", "Web Summit 2026", "Estudiante", LocalDate.of(2025, 8, 21), null);
	controladorE.registrarAsistenteCarga("sofirod", "Maratón de Montevideo", "Maratón de Montevideo 2025", "Corredor 42K", LocalDate.of(2025, 3, 3), null);
	controladorE.registrarAsistenteCarga("vale23", "Conferencia de Tecnología", "Mobile World Congress 2025", "Full", LocalDate.of(2025, 8, 22), null);
	controladorE.registrarAsistenteCarga("AnaG", "Maratón de Montevideo", "Maratón de Montevideo 2025", "Corredor 10K", LocalDate.of(2025, 4, 9), null);
	controladorE.registrarAsistenteCarga("JaviL", "Maratón de Montevideo", "Maratón de Montevideo 2025", "Corredor 21K", LocalDate.of(2025, 4, 10), null);
	controladorE.registrarAsistenteCarga("MariR", "Montevideo Comics", "Montevideo Comics 2025", "Cosplayer", LocalDate.of(2025, 8, 3), null);
	controladorE.registrarAsistenteCarga("SofiM", "Montevideo Comics", "Montevideo Comics 2024", "General", LocalDate.of(2024, 7, 16), null);
	controladorE.registrarAsistenteCarga("msilva", "Conferencia de Tecnología", "Tecnología Punta del Este 2026", "Estudiante", LocalDate.of(2025, 10, 1), "TECHUDELAR");
	controladorE.registrarAsistenteCarga("andrearod", "Conferencia de Tecnología", "Tecnología Punta del Este 2026", "General", LocalDate.of(2025, 10, 6), "TECHANII");
	controladorE.registrarAsistenteCarga("MariR", "Conferencia de Tecnología", "Tecnología Punta del Este 2026", "General", LocalDate.of(2025, 10, 10), null);
	
	controladorE.registrarAsistenteCarga("atorres", "Global", "Descubre la Magia de Machu Picchu", "Mayores", LocalDate.of(2025, 11, 7), null);
	controladorE.registrarAsistenteCarga("msilva", "Global", "Descubre la Magia de Machu Picchu", "Mayores", LocalDate.of(2025, 8, 10), null);
	controladorE.registrarAsistenteCarga("AnaG", "Global", "Descubre la Magia de Machu Picchu", "plus50", LocalDate.of(2025, 9, 30), null);
	
	//Asistencia
	controladorE.confirmarAsistencia("sofirod", "Maratón de Montevideo 2025");
	controladorE.confirmarAsistencia("AnaG", "Maratón de Montevideo 2025");
	controladorE.confirmarAsistencia("SofiM", "Montevideo Comics 2024");          // Registro 9
	controladorE.confirmarAsistencia("atorres", "Descubre la Magia de Machu Picchu"); // Registro 13
	controladorE.confirmarAsistencia("AnaG", "Descubre la Magia de Machu Picchu");    // Registro 15
	
	 //Finalizar 
	controladorE.finalizarEvento("Global");
	
	//seguidores
	controladorU.seguirUsuario("atorres", "sofirod");
	controladorU.seguirUsuario("atorres", "imm");
	controladorU.seguirUsuario("sofirod", "imm");
	controladorU.seguirUsuario("sofirod", "atorres");
	controladorU.seguirUsuario("udelar", "techcorp");
	controladorU.seguirUsuario("udelar", "mec");
	controladorU.seguirUsuario("techcorp", "sofirod");
	
  }
  
 
}