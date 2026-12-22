package test;

import dominio.NivelAbrigo;
import dominio.Prenda;
import dominio.PrendaInferior;
import dominio.PrendaSuperior;
import dominio.SensacionTermica;
import dominio.TipoOcasion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestPrendaInferior {

    private PrendaInferior pantalon;

    @BeforeEach
    public void setUp() {
        pantalon = new PrendaInferior(1, "Pantalon", "Negro", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Recto", "Largo");
    }

    @Test
    public void testConstructorDefecto() {
        PrendaInferior pDefecto = new PrendaInferior();

        assertEquals("Recto", pDefecto.getCorte());
        assertEquals("Largo", pDefecto.getLargo());
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals("Pantalon", pantalon.getNombre());
        assertEquals("Recto", pantalon.getCorte());
        assertEquals("Largo", pantalon.getLargo());
        assertTrue(pantalon instanceof Prenda);
    }

    @Test
    public void testSetters() {
        pantalon.setCorte("Slim");
        pantalon.setLargo("Corto");
        assertEquals("Slim", pantalon.getCorte());
        assertEquals("Corto", pantalon.getLargo());

        pantalon.setCorte("Slim 2");
        pantalon.setLargo("");
        assertEquals("Slim", pantalon.getCorte());
        assertEquals("Corto", pantalon.getLargo());
    }

    @Test
    public void testValidacionesNulosEIdNegativo() {
        int idAntes = pantalon.getIdPrenda();
        String corteAntes = pantalon.getCorte();
        String largoAntes = pantalon.getLargo();

        pantalon.setIdPrenda(-1);
        pantalon.setCorte(null);
        pantalon.setLargo(null);

        assertEquals(idAntes, pantalon.getIdPrenda(), "No debe aceptar IDs negativos");
        assertEquals(corteAntes, pantalon.getCorte(), "El corte no debe cambiar con null");
        assertEquals(largoAntes, pantalon.getLargo(), "El largo no debe cambiar con null");
    }

    @Test
    public void testVerificarCombinacionSuperiorValida() {
        PrendaSuperior camisa = new PrendaSuperior(2, "Camisa", "Blanco", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Larga", NivelAbrigo.LIGERO);
        assertTrue(pantalon.verificarCombinacionSuperior(camisa));
    }

    @Test
    public void testVerificarCombinacionSuperiorOcasionDistinta() {
        PrendaSuperior camiseta = new PrendaSuperior(2, "Camiseta", "Rojo", true, TipoOcasion.DEPORTE, SensacionTermica.TEMPLADO, "Corta", NivelAbrigo.LIGERO);
        assertFalse(pantalon.verificarCombinacionSuperior(camiseta));
    }

    @Test
    public void testVerificarCombinacionSuperiorPrendaSucia() {
        PrendaSuperior camisa = new PrendaSuperior(2, "Camisa", "Blanco", false, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Larga", NivelAbrigo.LIGERO);
        assertFalse(pantalon.verificarCombinacionSuperior(camisa));
        assertFalse(pantalon.verificarCombinacionSuperior(null));
    }
}