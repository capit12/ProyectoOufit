package test;

import dominio.NivelAbrigo;
import dominio.Outfit;
import dominio.Prenda;
import dominio.PrendaInferior;
import dominio.PrendaSuperior;
import dominio.SensacionTermica;
import dominio.TipoOcasion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class TestOutfit {

    private Outfit outfit;
    private final LocalDate martes = LocalDate.of(2026, 11, 17);

    @BeforeEach
    public void setUp() {
        outfit = new Outfit(1, martes, TipoOcasion.OFICINA, 4);
    }

    // Tests de Constructores
    @Test
    public void testConstructorDefecto() {
        Outfit oDefecto = new Outfit();

        assertEquals(0, oDefecto.getIdOutfit());
        assertNotNull(oDefecto.getFechaSugerencia());
        assertEquals(TipoOcasion.CASUAL, oDefecto.getOcasionEvento());
        assertEquals(3, oDefecto.getValoracion());
        assertEquals(0, oDefecto.getPrendas().length);
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals(1, outfit.getIdOutfit());
        assertEquals(martes, outfit.getFechaSugerencia());
        assertEquals(TipoOcasion.OFICINA, outfit.getOcasionEvento());
        assertEquals(4, outfit.getValoracion());
    }

    // Tests de Setters y Getters
    @Test
    public void testSetIdOutfit() {
        outfit.setIdOutfit(10);
        assertEquals(10, outfit.getIdOutfit());
    }

    @Test
    public void testSetFechaSugerenciaYDiaSemana() {
        assertEquals("Martes", outfit.getDiaSemana());

        outfit.setFechaSugerencia(LocalDate.of(2026, 11, 20));
        assertEquals("Viernes", outfit.getDiaSemana());

        outfit.setFechaSugerencia(null);
        assertEquals(LocalDate.of(2026, 11, 20), outfit.getFechaSugerencia(), "Una fecha nula no debe reemplazar la anterior");
    }

    @Test
    public void testSetOcasionEvento() {
        outfit.setOcasionEvento(TipoOcasion.DEPORTE);
        assertEquals(TipoOcasion.DEPORTE, outfit.getOcasionEvento());

        outfit.setOcasionEvento(null);
        assertEquals(TipoOcasion.DEPORTE, outfit.getOcasionEvento());
    }

    @Test
    public void testSetValoracion() {
        outfit.setValoracion(3);
        assertEquals(3, outfit.getValoracion());
    }

    @Test
    public void testValidacionesRangosYNulos() {
        int idAntes = outfit.getIdOutfit();
        int valAntes = outfit.getValoracion();

        outfit.setIdOutfit(-5);
        outfit.setValoracion(0);
        outfit.setValoracion(6);
        outfit.valorarOutfit(10);
        outfit.setPrendas(null);

        assertEquals(idAntes, outfit.getIdOutfit(), "No debe aceptar IDs negativos");
        assertEquals(valAntes, outfit.getValoracion(), "La valoración debe mantenerse entre 1 y 5");
        assertNotNull(outfit.getPrendas());
    }

    // Agregación Outfit - Prenda
    @Test
    public void testAgregarPrendas() {
        Prenda camisa = new PrendaSuperior(1, "Camisa", "Azul", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Larga", NivelAbrigo.LIGERO);
        outfit.agregarPrenda(camisa);
        outfit.agregarPrenda(null);

        assertEquals(1, outfit.getPrendas().length);
        assertSame(camisa, outfit.getPrendas()[0]);
    }

    @Test
    public void testReemplazarPrendaDelMismoTipo() {
        Prenda camisa = new PrendaSuperior(1, "Camisa", "Azul", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Larga", NivelAbrigo.LIGERO);
        Prenda pantalon = new PrendaInferior(2, "Pantalon", "Negro", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Recto", "Largo");
        Prenda blusa = new PrendaSuperior(3, "Blusa", "Blanco", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Corta", NivelAbrigo.LIGERO);
        outfit.agregarPrenda(camisa);
        outfit.agregarPrenda(pantalon);

        outfit.reemplazarPrenda(blusa);

        assertEquals(2, outfit.getPrendas().length, "Debe reemplazar, no agregar, si ya había una superior");
        assertSame(blusa, outfit.getPrendas()[0]);
    }

    @Test
    public void testReemplazarPrendaDeTipoNuevoLaAgrega() {
        Prenda camisa = new PrendaSuperior(1, "Camisa", "Azul", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Larga", NivelAbrigo.LIGERO);
        outfit.agregarPrenda(camisa);

        outfit.reemplazarPrenda(new PrendaInferior(2, "Pantalon", "Negro", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Recto", "Largo"));

        assertEquals(2, outfit.getPrendas().length);
    }

    // Tests de Métodos de Acción
    @Test
    public void testValorarOutfit() {
        outfit.valorarOutfit(2);
        assertEquals(2, outfit.getValoracion(), "La valoración debería actualizarse a 2");
    }

    @Test
    public void testToStringIncluyeLasPrendas() {
        outfit.agregarPrenda(new PrendaSuperior(1, "Camisa", "Azul", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Larga", NivelAbrigo.LIGERO));
        assertTrue(outfit.toString().contains("Camisa"));
    }
}