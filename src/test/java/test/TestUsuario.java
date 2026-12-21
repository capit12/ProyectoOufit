package test;

import dominio.Usuario;
import dominio.Clima;
import dominio.Actividad;
import dominio.TipoOcasion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestUsuario {

    private Usuario usuario;

    @BeforeEach
    public void setUp() {
        // Configuramos un usuario válido antes de cada prueba
        usuario = new Usuario(1, "Pablo Canchignia", "pablo@uce.edu.ec", "secreta123");
    }

    // Tests de Constructores
    @Test
    public void testConstructorDefecto() {
        Usuario uDefecto = new Usuario();

        assertEquals(0, uDefecto.getIdUsuario());
        assertEquals("Usuario", uDefecto.getNombre());
        assertEquals("correo.invalido@uce.edu.ec", uDefecto.getCorreoInstitucional());
        assertEquals("1234", uDefecto.getContrasenia());
        assertNull(uDefecto.getPerfil());
        assertNull(uDefecto.getClima());
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals(1, usuario.getIdUsuario());
        assertEquals("Pablo Canchignia", usuario.getNombre());
        assertEquals("pablo@uce.edu.ec", usuario.getCorreoInstitucional());
        assertEquals("secreta123", usuario.getContrasenia());
    }

    // Tests de Setters y Getters (Caminos Felices)
    @Test
    public void testSetIdUsuario() {
        usuario.setIdUsuario(99);
        assertEquals(99, usuario.getIdUsuario());
    }

    @Test
    public void testSetNombreValido() {
        usuario.setNombre("Esteban Lema");
        assertEquals("Esteban Lema", usuario.getNombre());
    }

    @Test
    public void testSetCorreoValido() {
        usuario.setCorreoInstitucional("nuevo@correo.com");
        assertEquals("nuevo@correo.com", usuario.getCorreoInstitucional());
    }

    @Test
    public void testSetContraseniaValida() {
        usuario.setContrasenia("nuevaPass456");
        assertEquals("nuevaPass456", usuario.getContrasenia());
    }

    // Tests de Validadores (Caminos Tristes)
    @Test
    public void testSetCorreoInvalido() {
        // Según la clase Usuario, un correo inválido se reemplaza por "correo.invalido@uce.edu.ec"
        usuario.setCorreoInstitucional("correo-sin-arroba");
        assertEquals("correo.invalido@uce.edu.ec", usuario.getCorreoInstitucional());
    }

    @Test
    public void testIniciarSesion() {
        assertTrue(usuario.iniciarSesion());
        assertTrue(usuario.iniciarSesion("pablo@uce.edu.ec", "secreta123"));
        assertFalse(usuario.iniciarSesion("pablo@uce.edu.ec", "incorrecta"));
    }

    // Relaciones del diagrama (Usuario - Actividad / Usuario - Clima)
    @Test
    public void testAgregarActividadYClima() {
        assertEquals(0, usuario.getActividades().length);
        assertNull(usuario.getClima());

        Clima clima = new Clima();
        assertTrue(usuario.agregarActividad(new Actividad(1, "Reunion", "09:00", TipoOcasion.OFICINA)));
        assertTrue(usuario.agregarClima(clima));
        assertFalse(usuario.agregarActividad(null));
        assertFalse(usuario.agregarClima(null));

        assertEquals(1, usuario.getActividades().length);
        assertSame(clima, usuario.getClima());
    }
}