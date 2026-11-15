package test;

import dominio.Prenda;
import dominio.PrendaSuperior;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestPrendaSuperior {

    private PrendaSuperior chaqueta;

    @BeforeEach
    public void setUp() {
        chaqueta = new PrendaSuperior(1, "Chaqueta", "Gris", true, "Casual", "Frío", "Larga", "Alto");
    }

    @Test
    public void testConstructorDefecto() {
        PrendaSuperior pDefecto = new PrendaSuperior();

        assertEquals("Corta", pDefecto.getTipoManga());
        assertEquals("Ligero", pDefecto.getNivelAbrigo());
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals("Chaqueta", chaqueta.getNombre());
        assertEquals("Larga", chaqueta.getTipoManga());
        assertEquals("Alto", chaqueta.getNivelAbrigo());
        assertTrue(chaqueta instanceof Prenda);
    }

    @Test
    public void testSetTipoManga() {
        chaqueta.setTipoManga("Sin manga");
        assertEquals("Sin manga", chaqueta.getTipoManga());

        chaqueta.setTipoManga("Manga 3/4"); // contiene números y símbolos
        assertEquals("Sin manga", chaqueta.getTipoManga());
    }

    @Test
    public void testSetNivelAbrigo() {
        chaqueta.setNivelAbrigo("Medio");
        assertEquals("Medio", chaqueta.getNivelAbrigo());

        chaqueta.setNivelAbrigo("Extremo"); // fuera del catálogo
        assertEquals("Medio", chaqueta.getNivelAbrigo());
    }

    @Test
    public void testValidacionesNulosEIdNegativo() {
        int idAntes = chaqueta.getIdPrenda();
        String mangaAntes = chaqueta.getTipoManga();
        String abrigoAntes = chaqueta.getNivelAbrigo();

        chaqueta.setIdPrenda(-1);
        chaqueta.setTipoManga(null);
        chaqueta.setNivelAbrigo(null);

        assertEquals(idAntes, chaqueta.getIdPrenda(), "No debe aceptar IDs negativos");
        assertEquals(mangaAntes, chaqueta.getTipoManga(), "El tipo de manga no debe cambiar con null");
        assertEquals(abrigoAntes, chaqueta.getNivelAbrigo(), "El nivel de abrigo no debe cambiar con null");
    }

    @Test
    public void testEvaluarCapas() {
        assertTrue(chaqueta.evaluarCapas()); // Alto
        chaqueta.setNivelAbrigo("Medio");
        assertTrue(chaqueta.evaluarCapas());
        chaqueta.setNivelAbrigo("Ligero");
        assertFalse(chaqueta.evaluarCapas());
    }
}