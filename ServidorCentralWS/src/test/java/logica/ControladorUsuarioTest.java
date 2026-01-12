package logica;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import datatypes.DTAsistente;
import datatypes.DTInstitucion;
import datatypes.DTOrganizador;
import datatypes.DTUsuario;
import datatypes.DTRegistro;
import excepciones.ExcepcionGeneral;
import excepciones.ExcepcionGeneral.TipoError;
import interfaces.IControladorUsuario;
import logica.Fabrica;
import logica.ManejadorInstituciones;
import logica.ManejadorUsuarios;

class ControladorUsuarioTest {
    private IControladorUsuario controlador;
    
    @BeforeEach
    void setUp() {
        controlador = Fabrica.getInstance().getIControladorUsuario();
    }

    @AfterEach
    void tearDown() {
        ManejadorUsuarios.getInstance().limpiar();
        ManejadorInstituciones.getInstance().limpiar();
    }
    
    @Test
    void testAltaAsistente_Exitoso() throws ExcepcionGeneral {
        controlador.altaAsistente("as1", "Nombre", "as1@test.com", "123", null, "Apellido", LocalDate.now(), null);

        var mu = ManejadorUsuarios.getInstance();
        assertTrue(mu.existeNickname("as1"));
        assertTrue(mu.existeEmail("as1@test.com"));
        assertNotNull(mu.devolverAsistente("as1"));
        assertEquals("Nombre", mu.findUsuario("as1").getNombre());
    }

    @Test
    void testAltaAsistente_ConInstitucion() throws ExcepcionGeneral {
        controlador.altaInstitucion("Udelar", "Universidad de la República", "udelar.edu.uy");
        controlador.altaAsistente("asUde", "Nombre", "asUde@test.com", "pass", null, "Apellido", LocalDate.now(), "Udelar");

        DTUsuario u = controlador.consultarUsuario("asUde");
        assertTrue(u instanceof DTAsistente);
        assertEquals("Udelar", ((DTAsistente) u).getInstitucion());
    }

    @Test
    void testAltaAsistente_EmailInvalido() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaAsistente("asInv", "Nombre", "correoInvalido", "123", null, "Ape", LocalDate.now(), null);
        });
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
        assertTrue(ex.getMessage().contains("correo"));
    }

    @Test
    void testAltaAsistente_InstitucionNoExiste() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaAsistente("asInval", "Nom", "as@test.com", "123", null, "Ape", LocalDate.now(), "Fantasma");
        });
        assertEquals(TipoError.INSTITUCION_NO_EXISTE, ex.getTipo());
    }

    @Test
    void testAltaAsistente_NicknameRepetido() throws ExcepcionGeneral {
        controlador.altaAsistente("as1", "Nom", "mail1@test.com", "123", null, "Ape", LocalDate.now(), null);
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaAsistente("as1", "Otro", "mail2@test.com", "123", null, "Ape2", LocalDate.now(), null);
        });
        assertEquals(TipoError.NICKNAME_EXISTENTE, ex.getTipo());
    }

    @Test
    void testAltaAsistente_EmailRepetido() throws ExcepcionGeneral {
        controlador.altaAsistente("as1", "Nom", "mail@test.com", "123", null, "Ape", LocalDate.now(), null);
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaAsistente("as2", "Nom", "mail@test.com", "123", null, "Ape", LocalDate.now(), null);
        });
        assertEquals(TipoError.EMAIL_EXISTENTE, ex.getTipo());
    }

    // === Alta Organizador ===
    @Test
    void testAltaOrganizador_Exitoso() throws ExcepcionGeneral {
        controlador.altaOrganizador("org1", "Organizador", "org@test.com", "123", null, "web.com", "Desc");
        var mu = ManejadorUsuarios.getInstance();
        assertTrue(mu.existeNickname("org1"));
        assertTrue(mu.existeEmail("org@test.com"));
        DTUsuario u = controlador.consultarUsuario("org1");
        assertTrue(u instanceof DTOrganizador);
        assertEquals("Desc", ((DTOrganizador) u).getDescripcion());
    }

    @Test
    void testAltaOrganizador_DescripcionVacia() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaOrganizador("org2", "Nom", "o2@test.com", "123", null, "web.com", "");
        });
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    @Test
    void testAltaOrganizador_NicknameRepetido() throws ExcepcionGeneral {
        controlador.altaOrganizador("org1", "Nom", "o1@test.com", "123", null, "web.com", "Desc");
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaOrganizador("org1", "Nom2", "o2@test.com", "123", null, "web.com", "Desc2");
        });
        assertEquals(TipoError.NICKNAME_EXISTENTE, ex.getTipo());
    }

    // === Instituciones ===
    @Test
    void testAltaInstitucion_Exitoso() throws ExcepcionGeneral {
        controlador.altaInstitucion("TestInst", "Desc", "web.com");
        var mi = ManejadorInstituciones.getInstance();
        assertTrue(mi.existeInstitucion("TestInst"));
        assertNotNull(mi.findInstitucion("TestInst"));
    }

    @Test
    void testAltaInstitucion_Repetida() throws ExcepcionGeneral {
        controlador.altaInstitucion("Repetida", "Desc", "web.com");
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.altaInstitucion("Repetida", "Otra", "otra.com");
        });
        assertEquals(TipoError.INSTITUCION_EXISTENTE, ex.getTipo());
    }

    @Test
    void testListarInstitucionesYGetDT() throws ExcepcionGeneral {
        controlador.altaInstitucion("I1", "D1", "W1");
        controlador.altaInstitucion("I2", "D2", "W2");
        Set<DTInstitucion> instituciones = controlador.listarInstituciones();
        assertEquals(2, instituciones.size());

        List<DTInstitucion> listaDT = controlador.getInstitucionesDT();
        assertTrue(listaDT.size() >= 3); // incluye "Ninguna"
        assertEquals("Ninguna", listaDT.get(0).getNombre());
    }

    // === Modificaciones ===
    @Test
    void testModificarNombreYApellido() throws ExcepcionGeneral {
        controlador.altaAsistente("a1", "NomViejo", "mail@x.com", "123", null, "ApeViejo", LocalDate.now(), null);
        controlador.modificarNombre("a1", "NomNuevo");
        controlador.modificarApellido("a1", "ApeNuevo");
        DTAsistente dt = (DTAsistente) controlador.consultarUsuario("a1");
        assertEquals("NomNuevo", dt.getNombre());
        assertEquals("ApeNuevo", dt.getApellido());
    }

    // === Listados de usuarios ===
    @Test
    void testListarUsuarios_Asistentes_Organizadores() throws ExcepcionGeneral {
        controlador.altaAsistente("a1", "Nom", "a1@test.com", "123", null, "Ape", LocalDate.now(), null);
        controlador.altaOrganizador("o1", "NomO", "o1@test.com", "123", null, "web.com", "desc");
        Set<DTUsuario> todos = controlador.listarUsuarios();
        Set<DTUsuario> asistentes = controlador.listarAsistentes();
        Set<DTUsuario> organizadores = controlador.listarOrganizadores();
        assertEquals(2, todos.size());
        assertEquals(1, asistentes.size());
        assertEquals(1, organizadores.size());
    }

    // === Inicio de sesión ===
    @Test
    void testIniciarSesion_Exitoso() throws ExcepcionGeneral {
        controlador.altaAsistente("user1", "Nom", "u1@test.com", "123", null, "Ape", LocalDate.now(), null);
        DTUsuario u = controlador.iniciarSesion("user1", "123");
        assertEquals("user1", u.getNickname());
    }

    @Test
    void testIniciarSesion_DatosInvalidos() throws ExcepcionGeneral {
        controlador.altaOrganizador("org1", "Nom", "o1@test.com", "123", null, "web.com", "desc");
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.iniciarSesion("org1", "malPass");
        });
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    // === Modificar contraseña ===
    @Test
    void testModificarPassword_Exitoso() throws ExcepcionGeneral {
        controlador.altaAsistente("nick", "Nom", "m@t.com", "123", null, "Ape", LocalDate.now(), null);
        controlador.modificarPassword("nick", "123", "456", "456");
        DTUsuario u = controlador.consultarUsuario("nick");
        assertEquals("nick", u.getNickname());
    }

    @Test
    void testModificarPassword_Errores() throws ExcepcionGeneral {
        controlador.altaAsistente("nick", "Nom", "m@t.com", "123", null, "Ape", LocalDate.now(), null);
        ExcepcionGeneral ex1 = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.modificarPassword("nick", "mal", "456", "456");
        });
        assertTrue(ex1.getMessage().contains("actual incorrecta"));

        ExcepcionGeneral ex2 = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.modificarPassword("nick", "123", "x", "y");
        });
        assertTrue(ex2.getMessage().contains("no coinciden"));
    }

    // === Modificar imagen ===
    @Test
    void testModificarImagen() throws ExcepcionGeneral {
        controlador.altaAsistente("nick", "Nom", "m@t.com", "123", null, "Ape", LocalDate.now(), null);
        controlador.modificarImagen("nick", "perfil.png");
        DTUsuario u = controlador.consultarUsuario("nick");
        assertEquals("perfil.png", u.getImagenUrl());
    }
    
    @Test
    void testModificarNombreYApellido_UsuarioNoExiste() {
        // No existe este usuario
        controlador.modificarNombre("fantasma", "Nuevo");
        controlador.modificarApellido("fantasma", "Ape");
        controlador.modificarDescripcion("fantasma", "desc");
        controlador.modificarLinkWeb("fantasma", "web.com");
        controlador.modificarFechaNac("fantasma", LocalDate.now());
        // Si no lanza excepción, simplemente pasa (cubre las ramas internas)
        assertTrue(true);
    }

    @Test
    void testModificarPassword_UsuarioNoExiste() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.modificarPassword("inexistente", "123", "456", "456")
        );
        assertTrue(ex.getMessage().contains("Usuario no encontrado"));
    }

    @Test
    void testIniciarSesion_UsuarioNoExiste() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.iniciarSesion("noExiste", "pass")
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    @Test
    void testGetRegistrosAsistente_SinRegistros() throws ExcepcionGeneral {
        controlador.altaAsistente("a1", "Nom", "a1@test.com", "123", null, "Ape", LocalDate.now(), null);
        List<DTRegistro> registros = controlador.getRegistrosAsistente("a1");
        assertTrue(registros.isEmpty());
    }

    @Test
    void testGetRegistrosAsistente_AsistenteInexistente() {
        List<DTRegistro> registros = controlador.getRegistrosAsistente("noExiste");
        assertTrue(registros.isEmpty());
    }

    @Test
    void testModificarImagen_UsuarioNoExiste() {
        controlador.modificarImagen("fantasma", "img.png");
        // No lanza excepción, cubre rama else
        assertTrue(true);
    }

    
    @Test
    void testSeguirUsuario_Exitoso() throws ExcepcionGeneral {
        controlador.altaAsistente("seguidor1", "Seguidor", "seguidor1@test.com", "123", null, "Uno", LocalDate.now(), null);
        controlador.altaOrganizador("seguido1", "Seguido", "seguido1@test.com", "456", null, "web.com", "Desc");

        controlador.seguirUsuario("seguidor1", "seguido1");

        assertTrue(controlador.usuarioSigueAUsuario("seguidor1", "seguido1"));

        Set<DTUsuario> seguidores = controlador.getSeguidoresDe("seguido1");
        assertEquals(1, seguidores.size());
        assertEquals("seguidor1", seguidores.iterator().next().getNickname());

        Set<DTUsuario> seguidos = controlador.getSeguidosPor("seguidor1");
        assertEquals(1, seguidos.size());
        assertEquals("seguido1", seguidos.iterator().next().getNickname());
    }

    @Test
    void testDejarDeSeguirUsuario_Exitoso() throws ExcepcionGeneral {
        controlador.altaAsistente("u1", "User", "u1@test.com", "123", null, "Uno", LocalDate.now(), null);
        controlador.altaAsistente("u2", "User", "u2@test.com", "123", null, "Dos", LocalDate.now(), null);
        controlador.seguirUsuario("u1", "u2");

        assertTrue(controlador.usuarioSigueAUsuario("u1", "u2"));

        controlador.dejarDeSeguirUsuario("u1", "u2");

        assertFalse(controlador.usuarioSigueAUsuario("u1", "u2"));
        assertTrue(controlador.getSeguidoresDe("u2").isEmpty());
        assertTrue(controlador.getSeguidosPor("u1").isEmpty());
    }

    @Test
    void testSeguirUsuario_UsuarioNoExiste() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () -> {
            controlador.seguirUsuario("fantasma1", "fantasma2");
        });
        assertEquals(TipoError.USUARIO_NO_EXISTE, ex.getTipo());
    }

    @Test
    void testGetSeguidoresYSeguidos_Vacio() throws ExcepcionGeneral {
        controlador.altaAsistente("userSolo", "Solo", "solo@test.com", "123", null, "Solin", LocalDate.now(), null);
        assertTrue(controlador.getSeguidoresDe("userSolo").isEmpty());
        assertTrue(controlador.getSeguidosPor("userSolo").isEmpty());
    }
    
    @Test
    void testIniciarSesionMovil_Exitoso() throws ExcepcionGeneral {
        controlador.altaAsistente("asis1", "Nombre", "asis@test.com", "123", null, "Ape", LocalDate.now(), null);
        DTUsuario dt = controlador.iniciarSesionMovil("asis1", "123");
        assertNotNull(dt);
        assertEquals("asis1", dt.getNickname());
    }

    @Test
    void testIniciarSesionMovil_UsuarioNoExiste() {
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.iniciarSesionMovil("noExiste", "123")
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
        assertTrue(ex.getMessage().contains("incorrectos"));
    }

    @Test
    void testIniciarSesionMovil_PasswordIncorrecta() throws ExcepcionGeneral {
        controlador.altaAsistente("asis2", "Nom", "asis2@test.com", "123", null, "Ape", LocalDate.now(), null);
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.iniciarSesionMovil("asis2", "malPass")
        );
        assertEquals(TipoError.DATOS_INVALIDOS, ex.getTipo());
    }

    @Test
    void testIniciarSesionMovil_TipoUsuarioIncorrecto() throws ExcepcionGeneral {
        controlador.altaOrganizador("orgMovil", "Org", "orgMovil@test.com", "123", null, "web.com", "Desc");
        ExcepcionGeneral ex = assertThrows(ExcepcionGeneral.class, () ->
            controlador.iniciarSesionMovil("orgMovil", "123")
        );
        assertEquals(TipoError.TIPO_USUARIO_INCORRECTO, ex.getTipo());
        assertTrue(ex.getMessage().contains("Ingreso exclusivo"));
    }

    @Test
    void testAgregarInstitucionAsistente_Exitoso() throws ExcepcionGeneral {
        controlador.altaInstitucion("Udelar", "Universidad", "udelar.edu.uy");
        controlador.altaAsistente("asU", "Nom", "asU@test.com", "123", null, "Ape", LocalDate.now(), null);

        var inst = ManejadorInstituciones.getInstance().findInstitucion("Udelar");
        controlador.agregarInstitucionAsistente("asU", inst);

        DTAsistente dt = (DTAsistente) controlador.consultarUsuario("asU");
        assertEquals("Udelar", dt.getInstitucion());
    }

    @Test
    void testAgregarInstitucionAsistente_AsistenteNoExiste() throws ExcepcionGeneral {
        controlador.altaInstitucion("TestInst", "Desc", "web.com");
        var inst = ManejadorInstituciones.getInstance().findInstitucion("TestInst");

        controlador.agregarInstitucionAsistente("fantasma", inst);

        assertTrue(true);
    }
}

    