package test;

import dominio.Calzado;
import dominio.Prenda;
import dominio.SensacionTermica;
import dominio.TipoOcasion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestCalzado {

    private Calzado calzado;

    @BeforeEach
    public void setUp() {
        calzado = new Calzado(1, "Bota", "Negro", true, TipoOcasion.CASUAL, SensacionTermica.FRIO, "Goma", true);
    }

    @Test
    public void testConstructorDefecto() {
        Calzado cDefecto = new Calzado();

        assertEquals("Goma", cDefecto.getTipoSuela());
        assertFalse(cDefecto.isImpermeable());
        assertEquals("Nueva Prenda", cDefecto.getNombre(), "Hereda los valores por defecto de Prenda");
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals(1, calzado.getIdPrenda());
        assertEquals("Bota", calzado.getNombre());
        assertEquals("Goma", calzado.getTipoSuela());
        assertTrue(calzado.isImpermeable());
    }

    @Test
    public void testEsUnaPrenda() {
        assertTrue(calzado instanceof Prenda);
    }

    @Test
    public void testSetTipoSuela() {
        calzado.setTipoSuela("Cuero");
        assertEquals("Cuero", calzado.getTipoSuela());

        calzado.setTipoSuela("Suela 2"); // contiene números
        assertEquals("Cuero", calzado.getTipoSuela());

        calzado.setTipoSuela(null); // no debe aceptar null
        assertEquals("Cuero", calzado.getTipoSuela());
    }

    @Test
    public void testSetIdNegativo() {
        int idAntes = calzado.getIdPrenda();
        calzado.setIdPrenda(-1);
        assertEquals(idAntes, calzado.getIdPrenda(), "No debe aceptar IDs negativos");
    }

    @Test
    public void testEsAptoParaLluvia() {
        assertTrue(calzado.esAptoParaLluvia());
        calzado.setImpermeable(false);
        assertFalse(calzado.esAptoParaLluvia());
    }
}