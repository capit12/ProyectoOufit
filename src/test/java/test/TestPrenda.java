package test;

import dominio.FotoPrenda;
import dominio.Prenda;
import dominio.PrendaInferior;
import dominio.SensacionTermica;
import dominio.TipoOcasion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestPrenda {

    private Prenda prenda;

    @BeforeEach
    public void setUp() {
        // Prenda es abstracta; se instancia una subclase para probar sus métodos base
        prenda = new PrendaInferior(1, "Jean", "Azul", true, TipoOcasion.CASUAL, SensacionTermica.TEMPLADO, "Recto", "Largo");
    }

    // Tests de Constructores
    @Test
    public void testConstructorDefecto() {
        Prenda pDefecto = new PrendaInferior();

        assertTrue(pDefecto.getIdPrenda() >= 1000 && pDefecto.getIdPrenda() <= 9999,
                "El ID generado automáticamente debe estar entre 1000 y 9999");
        assertEquals("Nueva Prenda", pDefecto.getNombre());
        assertEquals("Blanco", pDefecto.getColor());
        assertTrue(pDefecto.isDisponibleLimpia());
        assertEquals(TipoOcasion.CASUAL, pDefecto.getOcasionUso());
        assertEquals(SensacionTermica.TEMPLADO, pDefecto.getTipoClimaIdeal());
        assertNull(pDefecto.getClasificacion());
        assertNull(pDefecto.getFoto());
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals(1, prenda.getIdPrenda());
        assertEquals("Jean", prenda.getNombre());
        assertEquals("Azul", prenda.getColor());
        assertTrue(prenda.isDisponibleLimpia());
        assertEquals(TipoOcasion.CASUAL, prenda.getOcasionUso());
        assertEquals(SensacionTermica.TEMPLADO, prenda.getTipoClimaIdeal());
    }

    // Tests de Setters (Caminos Felices)
    @Test
    public void testSetNombreValido() {
        prenda.setNombre("Camiseta Polo");
        assertEquals("Camiseta Polo", prenda.getNombre());
    }

    @Test
    public void testSetColorValido() {
        prenda.setColor("Negro");
        assertEquals("Negro", prenda.getColor());
    }

    @Test
    public void testSetOcasionUsoValido() {
        prenda.setOcasionUso(TipoOcasion.OFICINA);
        assertEquals(TipoOcasion.OFICINA, prenda.getOcasionUso());
    }

    @Test
    public void testSetTipoClimaIdealValido() {
        prenda.setTipoClimaIdeal(SensacionTermica.FRIO);
        assertEquals(SensacionTermica.FRIO, prenda.getTipoClimaIdeal());
    }

    @Test
    public void testSetDisponibleLimpia() {
        prenda.setDisponibleLimpia(false);
        assertFalse(prenda.isDisponibleLimpia());
    }

    // Tests de Validadores (Caminos Tristes y Nulos)
    @Test
    public void testValidacionesNulosEIdNegativo() {
        int idAntes = prenda.getIdPrenda();
        String nombreAntes = prenda.getNombre();
        String colorAntes = prenda.getColor();
        TipoOcasion ocasionAntes = prenda.getOcasionUso();
        SensacionTermica climaAntes = prenda.getTipoClimaIdeal();

        prenda.setIdPrenda(-1);
        prenda.setNombre(null);
        prenda.setColor(null);
        prenda.setOcasionUso(null);
        prenda.setTipoClimaIdeal(null);
        prenda.setClasificacion(null);
        prenda.setFotos(null);

        assertEquals(idAntes, prenda.getIdPrenda(), "No debe aceptar IDs negativos");
        assertEquals(nombreAntes, prenda.getNombre(), "El nombre no debe cambiar con null");
        assertEquals(colorAntes, prenda.getColor(), "El color no debe cambiar con null");
        assertEquals(ocasionAntes, prenda.getOcasionUso(), "La ocasión no debe cambiar con null");
        assertEquals(climaAntes, prenda.getTipoClimaIdeal(), "El clima ideal no debe cambiar con null");
        assertNull(prenda.getClasificacion());
        assertNotNull(prenda.getFotos());
    }

    @Test
    public void testSetNombreInvalido() {
        String nombreAntes = prenda.getNombre();
        prenda.setNombre("Jean 123");
        assertEquals(nombreAntes, prenda.getNombre(), "El nombre no debió cambiar si contiene números");
    }

    @Test
    public void testSetColorInvalido() {
        String colorAntes = prenda.getColor();
        prenda.setColor("Azul@");
        assertEquals(colorAntes, prenda.getColor(), "El color no debió cambiar si contiene caracteres especiales");
    }

    // Tests de Métodos de Acción
    @Test
    public void testMetodosConsolaNoFallan() {
        assertDoesNotThrow(() -> prenda.crearPrenda(), "crearPrenda no debe lanzar excepciones");
        assertDoesNotThrow(() -> prenda.actualizarPrenda(), "actualizarPrenda no debe lanzar excepciones");
        assertDoesNotThrow(() -> prenda.eliminarPrenda(), "eliminarPrenda no debe lanzar excepciones");
    }

    // Tests de métodos y relaciones del diagrama
    @Test
    public void testCambiarDisponibilidad() {
        prenda.cambiarDisponibilidad(false);
        assertFalse(prenda.isDisponibleLimpia());
        prenda.cambiarDisponibilidad(true);
        assertTrue(prenda.isDisponibleLimpia());
    }

    @Test
    public void testFotosDeLaPrenda() {
        assertEquals(0, prenda.getFotos().length);
        assertNull(prenda.getFoto());

        FotoPrenda f1 = new FotoPrenda(1, "fotos/jean_frente.png", false);
        FotoPrenda f2 = new FotoPrenda(2, "fotos/jean_atras.png", false);
        prenda.agregar(f1);
        prenda.agregar(f2);
        prenda.agregar(null);

        assertEquals(2, prenda.getFotos().length);
        assertSame(f1, prenda.getFoto(), "La foto principal es la primera cargada");
    }
}