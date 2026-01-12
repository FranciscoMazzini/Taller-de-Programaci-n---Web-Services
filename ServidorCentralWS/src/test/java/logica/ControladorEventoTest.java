package logica;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTEdicionEvento;
import datatypes.DTEvento;
import datatypes.DTTipoRegistro;
import excepciones.ExcepcionGeneral;
import excepciones.ExcepcionGeneral.TipoError;
import interfaces.IControladorEvento;
import dominio.Asistente;
import datatypes.DTPatrocinio;
import dominio.NivelDePatrocinio;
import dominio.Institucion;
import dominio.Registro;
import logica.Fabrica;
import logica.ManejadorInstituciones;
import logica.ManejadorCategorias;
import logica.ManejadorEventos;



class ControladorEventoTest {
    private IControladorEvento controlador;

    @BeforeEach
    void setUp() {
        controlador = Fabrica.getInstance().getIControladorEvento();
    }

    @AfterEach
    void tearDown() {
        ManejadorEventos.getInstance().limpiar();
        ManejadorCategorias.getInstance().limpiar();
        ManejadorInstituciones.getInstance().limpiar();
        ManejadorUsuarios.getInstance().limpiar();
    }

 // === Categorías ===
    @Test
    void testAltaCategoriaYListar() {
        controlador.altaCategoria("cat1");
        controlador.altaCategoria("cat2");
        List<String> cats = controlador.listarCategorias();
        assertEquals(2, cats.size());
        assertTrue(cats.contains("cat1"));
    }

    // === Evento ===
    @Test
    void testAltaEvento_Exitoso() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        List<String> cats = List.of("cat1");

        controlador.altaEvento("evento1", "E1", "desc", LocalDate.now(), "img.png", cats);
        Set<DTEvento> eventos = controlador.listarEventos();
        assertEquals(1, eventos.size());
        assertEquals("evento1", eventos.iterator().next().getNombre());
    }

    @Test
    void testAltaEvento_Repetido() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        List<String> cats = List.of("cat1");
        controlador.altaEvento("evento1", "E1", "desc", LocalDate.now(), null, cats);
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaEvento("evento1", "E2", "otra", LocalDate.now(), null, cats)
        );
        assertEquals(TipoError.EVENTO_REPETIDO, ex.getTipo());
    }

    // === Edición de evento ===
    @Test
    void testAltaEdicionEvento_Exitoso() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("evento1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));

        controlador.altaEdicionEvento("evento1", "ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Montevideo", "Uruguay", "organizadorX",
                new HashMap<>(), null, "");

        Set<DTEdicionEvento> eds = controlador.listarEdicionesIngresadas("evento1");
        assertEquals(1, eds.size());
        assertEquals("ed1", eds.iterator().next().getNombre());
    }

    @Test
    void testAltaEdicionEvento_EventoNoExiste() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaEdicionEvento("fantasma", "ed1", "ED1",
                    LocalDate.now(), LocalDate.now(), LocalDate.now(),
                    "MVD", "UY", "org", new HashMap<>(), null, "");
        });
        assertEquals(TipoError.EVENTO_NO_EXISTE, ex.getTipo());
    }

    @Test
    void testAltaEdicionEvento_DatosInvalidos_Organizador() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("ev1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));

        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaEdicionEvento("ev1", "ed1", "ED1",
                    LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                    "MVD", "UY", "", new HashMap<>(), null, "")
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    // === Tipos de registro ===
    @Test
    void testAltaTipoRegistro_Exitoso() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("evento1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("evento1", "ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "MVD", "UY", "org", new HashMap<>(), null, "");

        controlador.altaTipoDeRegistro("evento1", "ed1", "General", "desc", 100f, 50);
        Set<DTTipoRegistro> tipos = controlador.listarTiposRegistro("evento1", "ed1");
        assertEquals(1, tipos.size());
    }

    @Test
    void testAltaTipoRegistro_Repetido() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("evento1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("evento1", "ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "MVD", "UY", "org", new HashMap<>(), null, "");
        controlador.altaTipoDeRegistro("evento1", "ed1", "VIP", "desc", 50f, 10);

        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaTipoDeRegistro("evento1", "ed1", "VIP", "desc", 20f, 5)
        );
        assertEquals(TipoError.TIPO_REGISTRO_REPETIDO, ex.getTipo());
    }

    // === Patrocinios ===
    @Test
    void testAltaPatrocinio_Exitoso() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Evento1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("Evento1", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        controlador.altaTipoDeRegistro("Evento1", "Ed1", "General", "desc", 100f, 100);
        ManejadorInstituciones.getInstance().addInstitucion(new dominio.Institucion("InstX", "desc", "web"));

        controlador.altaPatrocinio("Evento1", "Ed1", "InstX", NivelDePatrocinio.Oro, 3000f, "General", 5, "COD123");
        Set<DTPatrocinio> pats = controlador.listarPatrocinios("Evento1", "Ed1");
        assertEquals(1, pats.size());
    }

    @Test
    void testAltaPatrocinio_Supera20Porciento() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Evento1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("Evento1", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        controlador.altaTipoDeRegistro("Evento1", "Ed1", "General", "desc", 1000f, 100);
        ManejadorInstituciones.getInstance().addInstitucion(new dominio.Institucion("InstY", "desc", "web"));

        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaPatrocinio("Evento1", "Ed1", "InstY", NivelDePatrocinio.Bronce, 3000f, "General", 10, "COD999")
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    // === Registro de asistentes ===
    @Test
    void testRegistrarAsistente_Exitoso() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Evento1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("Evento1", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        controlador.altaTipoDeRegistro("Evento1", "Ed1", "General", "desc", 100f, 10);

        Asistente a = new Asistente("nick1", "Nom", "mail@x.com", "contra", null, "Ape", LocalDate.of(2000,1,1));
        ManejadorUsuarios.getInstance().addUsuario(a);

        boolean ok = controlador.registrarAsistente("nick1", "Evento1", "Ed1", "General", null);
        assertTrue(ok);
        assertEquals(1, a.getRegistros().size());
    }


    @Test
    void testAltaEdicionEvento_FechasInvalidas() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("E1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));

        // Fecha de alta posterior a inicio
        assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaEdicionEvento("E1", "edInv", "ED", LocalDate.now().plusDays(5),
                    LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                    "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        });

        // Inicio después de fin
        assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaEdicionEvento("E1", "edInv2", "ED", LocalDate.now(),
                    LocalDate.now().plusDays(5), LocalDate.now().plusDays(2),
                    "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        });
    }

    @Test
    void testAltaTipoDeRegistro_DatosInvalidos() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("E1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("E1", "ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");

        assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaTipoDeRegistro("E1", "ed1", "tipo", "desc", -1f, 10)
        );
        assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaTipoDeRegistro("E1", "ed1", "tipo", "desc", 10f, 0)
        );
    }

    @Test
    void testRegistrarAsistente_Errores() {
        // evento inexistente
        assertFalse(controlador.registrarAsistente("nick", "noExiste", "ed1", "tipo", null));
    }

    @Test
    void testAltaPatrocinio_PatrocinioRepetido() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Evento1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("Evento1", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        controlador.altaTipoDeRegistro("Evento1", "Ed1", "General", "desc", 100f, 100);
        var mi = ManejadorInstituciones.getInstance();
        mi.addInstitucion(new dominio.Institucion("InstX", "desc", "web"));
        controlador.altaPatrocinio("Evento1", "Ed1", "InstX", dominio.NivelDePatrocinio.Oro, 3000f, "General", 5, "C1");

        // Duplicado
        assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaPatrocinio("Evento1", "Ed1", "InstX", dominio.NivelDePatrocinio.Oro, 3000f, "General", 5, "C2")
        );
    }

    @Test
    void testCambiarEstadoEdicion() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Evento1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("Evento1", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        controlador.cambiarEstadoConfirmada("Evento1", "Ed1");
        controlador.cambiarEstadoRechazada("Evento1", "Ed1");
        assertNotNull(controlador.obtenerEdicion("Evento1", "Ed1"));
    }

    @Test
    void testListarEventos_SinEventos() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> controlador.listarEventos());
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    @Test
    void testAltaEdicionEvento_EventoNoExiste2() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaEdicionEvento("Fantasma", "ed1", "ED1",
                    LocalDate.now(), LocalDate.now(), LocalDate.now(),
                    "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        });
        assertEquals(TipoError.EVENTO_NO_EXISTE, ex.getTipo());
    }

    @Test
    void testAltaEdicionEvento_FechasNulas() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Ev", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaEdicionEvento("Ev", "Ed", "ED", null, LocalDate.now(), LocalDate.now(),
                    "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        });
    }

    @Test
    void testAltaTipoRegistro_EventoNoExiste() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaTipoDeRegistro("noExiste", "ed1", "VIP", "desc", 100f, 10)
        );
        assertEquals(TipoError.EVENTO_NO_EXISTE, ex.getTipo());
    }

    @Test
    void testAltaTipoRegistro_CostoYCupoInvalidos() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("E1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("E1", "ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");

        assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaTipoDeRegistro("E1", "ed1", "tipo", "desc", -10f, 5)
        );
        assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaTipoDeRegistro("E1", "ed1", "tipo", "desc", 10f, 0)
        );
    }

    @Test
    void testListarTiposRegistro_EdicionNoExiste() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("E1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.listarTiposRegistro("E1", "edNoExiste")
        );
        assertEquals(TipoError.EDICION_NO_EXISTE, ex.getTipo());
    }

    @Test
    void testRegistrarAsistente_Errores2() {
        // Evento inexistente
        assertFalse(controlador.registrarAsistente("nick", "noEvento", "ed", "tipo", null));
        // Evento existe pero edición no
        controlador.altaCategoria("cat1");
        try {
            controlador.altaEvento("E1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        } catch (ExcepcionGeneral ignored) {}
        assertFalse(controlador.registrarAsistente("nick", "E1", "noEd", "tipo", null));
    }

    @Test
    void testListarPatrocinios_Errores() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.listarPatrocinios("noEvento", "noEd")
        );
        assertEquals(TipoError.EVENTO_NO_EXISTE, ex.getTipo());
    }

    @Test
    void testCambiarEstadoConfirmada_EventoNoExiste() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.cambiarEstadoConfirmada("noEvento", "ed")
        );
        assertEquals(TipoError.EVENTO_NO_EXISTE, ex.getTipo());
    }

    @Test
    void testCambiarEstadoRechazada_EventoNoExiste() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.cambiarEstadoRechazada("noEvento", "ed")
        );
        assertEquals(TipoError.EVENTO_NO_EXISTE, ex.getTipo());
    }
    
    @Test
    void testListarEdicionesConfirmadasEIngresadas() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Evento1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("Evento1", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");

        // Confirmar la edición
        controlador.cambiarEstadoConfirmada("Evento1", "Ed1");

        Set<DTEdicionEvento> confirmadas = controlador.listarEdiciones("Evento1");
        assertEquals(1, confirmadas.size());

        Set<DTEdicionEvento> ingresadas = controlador.listarEdicionesIngresadas("Evento1");
        assertTrue(ingresadas.isEmpty()); // ya confirmada, no ingresada
    }

    @Test
    void testListarEventosPorCategoria() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaCategoria("cat2");
        controlador.altaEvento("Ev1", "E1", "desc1", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEvento("Ev2", "E2", "desc2", LocalDate.now(), null, List.of("cat2"));
        List<DTEvento> filtrados = controlador.listarEventosPorCategoria("cat1");
        assertEquals(1, filtrados.size());
        assertEquals("Ev1", filtrados.get(0).getNombre());
    }

    @Test
    void testObtenerEventoDeEdicion() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Ev1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("Ev1", "EdA", "EDA",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        String nombreEvento = controlador.obtenerEventoDeEdicion("EdA");
        assertEquals("Ev1", nombreEvento);
    }

    @Test
    void testListarEdicionesOrganizadorYEvento() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Ev1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("Ev1", "EdA", "EDA",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "OrgA", new HashMap<>(), null, "");
        controlador.altaEdicionEvento("Ev1", "EdB", "EDB",
                LocalDate.now(), LocalDate.now().plusDays(3), LocalDate.now().plusDays(4),
                "Ciudad", "Pais", "OrgB", new HashMap<>(), null, "");

        Set<DTEdicionEvento> todas = controlador.listarEdicionesOrganizador("OrgA");
        assertEquals(1, todas.size());

        Set<DTEdicionEvento> delEvento = controlador.listarEdicionesOrganizadorEvento("Ev1", "OrgB");
        assertEquals(1, delEvento.size());
    }

    @Test
    void testRegistrarAsistenteCargaYObtenerRegistros() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Ev1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("Ev1", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        controlador.altaTipoDeRegistro("Ev1", "Ed1", "General", "desc", 100f, 10);

        Asistente asist = new Asistente("nickCarga", "Nom", "mail@x.com", "contra", null, "Ape", LocalDate.of(1990, 1, 1));
        ManejadorUsuarios.getInstance().addUsuario(asist);

        LocalDate fecha = LocalDate.of(2024, 10, 1);
        controlador.registrarAsistenteCarga("nickCarga", "Ev1", "Ed1", "General", fecha, null);

        var registros = controlador.obtenerRegistrosPorAsistente("Ev1", "Ed1");
        assertEquals(1, registros.size());
        assertTrue(registros.containsKey("nickCarga"));
    }

    @Test
    void testAltaPatrocinioCarga_Exitoso() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("Ev1", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("Ev1", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        controlador.altaTipoDeRegistro("Ev1", "Ed1", "General", "desc", 100f, 10);
        var mi = ManejadorInstituciones.getInstance();
        mi.addInstitucion(new dominio.Institucion("InstCarga", "desc", "web"));
        LocalDate fecha = LocalDate.of(2024, 9, 1);
        controlador.altaPatrocinioCarga("Ev1", "Ed1", "InstCarga",
                dominio.NivelDePatrocinio.Oro, 3000f, "General", 5, "CODC", fecha);

        Set<DTPatrocinio> pats = controlador.listarPatrocinios("Ev1", "Ed1");
        assertEquals(1, pats.size());
    }

    // === NUEVAS PRUEBAS ===

    @Test
    void testAltaTipoDeRegistroCarga_Exitoso() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("EventoCarga", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("EventoCarga", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(2), LocalDate.now().plusDays(3),
                "Montevideo", "Uruguay", "Org", new HashMap<>(), null, "");

        controlador.altaTipoDeRegistroCarga("EventoCarga", "Ed1", "General", "desc", 100f, 50);

        Set<DTTipoRegistro> tipos = controlador.listarTiposRegistro("EventoCarga", "Ed1");
        assertEquals(1, tipos.size());
    }

    @Test
    void testAltaTipoDeRegistroCarga_DatosInvalidos() {
        ExcepcionGeneral ex1 = assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaTipoDeRegistroCarga(" ", "Ed", "Tipo", "desc", 100f, 10)
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex1.getTipo());

        ExcepcionGeneral ex2 = assertThrows(ExcepcionGeneral.class, () ->
            controlador.altaTipoDeRegistroCarga("Ev", "Ed", "Tipo", "desc", -1f, 10)
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex2.getTipo());
    }

    @Test
    void testConsultarEventoYEdicion_Exitoso() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("EvConsulta", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("EvConsulta", "EdCons", "EDCONS",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");

        assertNotNull(controlador.consultarEvento("EvConsulta"));
        assertNotNull(controlador.consultarEdicionEvento("EvConsulta", "EdCons"));
    }

    @Test
    void testConsultarEventoYEdicion_NoExisten() {
        ExcepcionGeneral ex1 = assertThrows(ExcepcionGeneral.class, () ->
            controlador.consultarEvento("NoExiste")
        );
        assertEquals(TipoError.EVENTO_NO_EXISTE, ex1.getTipo());

        controlador.altaCategoria("cat1");
        try {
            controlador.altaEvento("Ev", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        } catch (ExcepcionGeneral ignored) {}

        ExcepcionGeneral ex2 = assertThrows(ExcepcionGeneral.class, () ->
            controlador.consultarEdicionEvento("Ev", "EdNoExiste")
        );
        assertEquals(TipoError.EVENTO_NO_EXISTE, ex2.getTipo());
    }

    @Test
    void testListarEdiciones2YListarTodasEdiciones() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("EvList", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("EvList", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(2), LocalDate.now().plusDays(3),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");

        Set<DTEdicionEvento> eds2 = controlador.listarEdiciones2("EvList");
        Set<DTEdicionEvento> edsTodas = controlador.listarTodasEdiciones("EvList");
        assertEquals(1, eds2.size());
        assertEquals(1, edsTodas.size());
    }

    @Test
    void testListarTodosEventosYFinalizarEvento() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("EvFinal", "E1", "desc", LocalDate.now(), null, List.of("cat1"));

        Set<DTEvento> eventos = controlador.listarTodosEventos();
        assertEquals(1, eventos.size());

        controlador.finalizarEvento("EvFinal");
        var e = ManejadorEventos.getInstance().findEvento("EvFinal");
        assertTrue(e.getFinalizado());
    }

    @Test
    void testListarTodosEventos_SinEventos() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.listarTodosEventos()
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    @Test
    void testConfirmarAsistencia_Exitoso() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("EvAsist", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("EvAsist", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now(), LocalDate.now().plusDays(1), 
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        
        controlador.altaTipoDeRegistro("EvAsist", "Ed1", "General", "desc", 100f, 10);

        Asistente a = new Asistente("nickA", "Nom", "mail@x.com", "contra", null, "Ape", LocalDate.of(2000,1,1));
        ManejadorUsuarios.getInstance().addUsuario(a);
        controlador.registrarAsistente("nickA", "EvAsist", "Ed1", "General", null);

        controlador.confirmarAsistencia("nickA", "Ed1");

        Registro r = a.getRegistros().iterator().next();
        assertTrue(r.getAsistencia());
    }

    @Test
    void testConfirmarAsistencia_SinRegistros() throws ExcepcionGeneral {
        Asistente a = new Asistente("nickX", "Nom", "mail@x.com", "contra", null, "Ape", LocalDate.of(2000,1,1));
        ManejadorUsuarios.getInstance().addUsuario(a);

        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.confirmarAsistencia("nickX", "Ed1")
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    @Test
    void testConfirmarAsistencia_NoExisteUsuario() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.confirmarAsistencia("fantasma", "Ed1")
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    @Test
    void testConfirmarAsistencia_NoCoincideEdicion() throws ExcepcionGeneral {
        controlador.altaCategoria("cat1");
        controlador.altaEvento("EvAsist2", "E1", "desc", LocalDate.now(), null, List.of("cat1"));
        controlador.altaEdicionEvento("EvAsist2", "Ed1", "ED1",
                LocalDate.now(), LocalDate.now().plusDays(1), LocalDate.now().plusDays(2),
                "Ciudad", "Pais", "Org", new HashMap<>(), null, "");
        controlador.altaTipoDeRegistro("EvAsist2", "Ed1", "General", "desc", 100f, 10);

        Asistente a = new Asistente("nickB", "Nom", "mail@x.com", "contra", null, "Ape", LocalDate.of(2000,1,1));
        ManejadorUsuarios.getInstance().addUsuario(a);
        controlador.registrarAsistente("nickB", "EvAsist2", "Ed1", "General", null);

        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.confirmarAsistencia("nickB", "EdNoExiste")
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    
}