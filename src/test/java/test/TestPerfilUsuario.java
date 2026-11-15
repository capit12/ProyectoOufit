package test;

import dominio.PerfilUsuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestPerfilUsuario {

    private PerfilUsuario perfil;

    @BeforeEach
    public void setUp() {
        // Configuramos un perfil inicial válido antes de cada prueba (sin ubicación)
        perfil = new PerfilUsuario(1, "Formal", "L");
    }

    // Tests de Constructores
    @Test
    public void testConstructorDefecto() {
        PerfilUsuario pDefecto = new PerfilUsuario();

        assertEquals(0, pDefecto.getIdPerfil());
        assertEquals("Casual", pDefecto.getEstiloPreferido());
        assertEquals("M", pDefecto.getTalla());
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals(1, perfil.getIdPerfil());
        assertEquals("Formal", perfil.getEstiloPreferido());
        assertEquals("L", perfil.getTalla());
    }

    // Tests de Setters (Caminos Felices)
    @Test
    public void testSetIdPerfil() {
        perfil.setIdPerfil(5);
        assertEquals(5, perfil.getIdPerfil());
    }

    @Test
    public void testSetEstiloPreferidoValido() {
        perfil.setEstiloPreferido("Casual");
        assertEquals("Casual", perfil.getEstiloPreferido());
    }

    @Test
    public void testSetTallaValida() {
        // Probamos enviando una talla en minúscula
        perfil.setTalla("s");

        // Verificamos que se guarde correctamente y convertida a mayúscula
        assertEquals("S", perfil.getTalla(), "La talla debió guardarse en mayúsculas");
    }

    // Tests de Validadores (Caminos Tristes y Nulos)
    @Test
    public void testSetIdPerfilNegativo() {
        int idAntes = perfil.getIdPerfil();
        perfil.setIdPerfil(-2);
        assertEquals(idAntes, perfil.getIdPerfil(), "No debe aceptar IDs negativos");
    }

    @Test
    public void testSetEstiloPreferidoInvalido() {
        String estiloAntes = perfil.getEstiloPreferido(); // "Formal"

        perfil.setEstiloPreferido("Deportivo");
        assertEquals(estiloAntes, perfil.getEstiloPreferido(), "El estilo no debió cambiar");

        perfil.setEstiloPreferido(null);
        assertEquals(estiloAntes, perfil.getEstiloPreferido(), "El estilo no debe cambiar con null");
    }

    @Test
    public void testSetTallaInvalida() {
        String tallaAntes = perfil.getTalla(); // "L"

        perfil.setTalla("XXL");
        assertEquals(tallaAntes, perfil.getTalla(), "La talla no debió cambiar al ser inválida");

        perfil.setTalla(null);
        assertEquals(tallaAntes, perfil.getTalla(), "La talla no debe cambiar con null");
    }

    // Tests de Métodos de Acción
    @Test
    public void testMetodosConsolaNoFallan() {
        // Verificamos que los métodos que imprimen en consola se ejecuten sin lanzar excepciones
        assertDoesNotThrow(() -> perfil.actualizarPerfil(), "actualizarPerfil no debe fallar");
        assertDoesNotThrow(() -> perfil.guardarPreferencias(), "guardarPreferencias no debe fallar");
    }

    // Composición Perfil - Armario del diagrama
    @Test
    public void testPerfilTieneSuArmario() {
        assertNotNull(perfil.getArmario());
        assertTrue(perfil.getArmario().estaVacio());
        assertNotNull(new PerfilUsuario().getArmario());

        perfil.setArmario(null);
        assertNotNull(perfil.getArmario(), "setArmario(null) no debe borrar el armario existente");
    }
}
