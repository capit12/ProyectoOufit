package test;

import dominio.PerfilUsuario;
import dominio.Talla;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestPerfilUsuario {

    private PerfilUsuario perfil;

    @BeforeEach
    public void setUp() {
        perfil = new PerfilUsuario(1, "Formal", Talla.L);
    }

    // Tests de Constructores
    @Test
    public void testConstructorDefecto() {
        PerfilUsuario pDefecto = new PerfilUsuario();

        assertEquals(0, pDefecto.getIdPerfil());
        assertEquals("Casual", pDefecto.getEstiloPreferido());
        assertEquals(Talla.M, pDefecto.getTalla());
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals(1, perfil.getIdPerfil());
        assertEquals("Formal", perfil.getEstiloPreferido());
        assertEquals(Talla.L, perfil.getTalla());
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
        perfil.setTalla(Talla.S);
        assertEquals(Talla.S, perfil.getTalla());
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
        String estiloAntes = perfil.getEstiloPreferido();

        perfil.setEstiloPreferido("Deportivo");
        assertEquals(estiloAntes, perfil.getEstiloPreferido(), "El estilo no debió cambiar");

        perfil.setEstiloPreferido(null);
        assertEquals(estiloAntes, perfil.getEstiloPreferido(), "El estilo no debe cambiar con null");
    }

    @Test
    public void testSetTallaInvalida() {
        Talla tallaAntes = perfil.getTalla();

        perfil.setTalla(null);
        assertEquals(tallaAntes, perfil.getTalla(), "La talla no debe cambiar con null");
    }

    // Tests de Métodos de Acción
    @Test
    public void testMetodosConsolaNoFallan() {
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