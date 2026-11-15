package test;

import dominio.FotoPrenda;
import dominio.Prenda;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestPrenda {

    private Prenda prenda;

    @BeforeEach
    public void setUp() {
        // Objeto base para pruebas con datos correctos
        prenda = new Prenda(1, "Jean", "Azul", true, "Casual", "Templado");
    }

    // Tests de Constructores
    @Test
    public void testConstructorDefecto() {
        Prenda pDefecto = new Prenda();

        assertEquals(0, pDefecto.getIdPrenda());
        assertEquals("Nueva Prenda", pDefecto.getNombre());
        assertEquals("Blanco", pDefecto.getColor());
        assertTrue(pDefecto.isDisponibleLimpia());
        assertEquals("Casual", pDefecto.getOcasionUso());
        assertEquals("Templado", pDefecto.getTipoClimaIdeal());
        assertNull(pDefecto.getClasificacion());
        assertNull(pDefecto.getFoto());
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals(1, prenda.getIdPrenda());
        assertEquals("Jean", prenda.getNombre());
        assertEquals("Azul", prenda.getColor());
        assertTrue(prenda.isDisponibleLimpia());
        assertEquals("Casual", prenda.getOcasionUso());
        assertEquals("Templado", prenda.getTipoClimaIdeal());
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
        prenda.setOcasionUso("Oficina");
        assertEquals("Oficina", prenda.getOcasionUso());
    }

    @Test
    public void testSetTipoClimaIdealValido() {
        prenda.setTipoClimaIdeal("Frío");
        assertEquals("Frío", prenda.getTipoClimaIdeal());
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
        String ocasionAntes = prenda.getOcasionUso();
        String climaAntes = prenda.getTipoClimaIdeal();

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
        String nombreAntes = prenda.getNombre(); // "Jean"

        prenda.setNombre("Jean 123");
        assertEquals(nombreAntes, prenda.getNombre(), "El nombre no debió cambiar si contiene números");
    }

    @Test
    public void testSetColorInvalido() {
        String colorAntes = prenda.getColor(); // "Azul"

        prenda.setColor("Azul@");
        assertEquals(colorAntes, prenda.getColor(), "El color no debió cambiar si contiene caracteres especiales");
    }

    @Test
    public void testSetOcasionUsoInvalida() {
        String ocasionAntes = prenda.getOcasionUso(); // "Casual"

        prenda.setOcasionUso("Fiesta");
        assertEquals(ocasionAntes, prenda.getOcasionUso(), "La ocasión no debió cambiar si no está en el catálogo");
    }

    @Test
    public void testSetTipoClimaIdealInvalido() {
        String climaAntes = prenda.getTipoClimaIdeal(); // "Templado"

        prenda.setTipoClimaIdeal("Nieve");
        assertEquals(climaAntes, prenda.getTipoClimaIdeal(), "El clima no debió cambiar si no está en el catálogo");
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
        prenda.agregarFoto(f1);
        prenda.agregarFoto(f2);
        prenda.agregarFoto(null);

        assertEquals(2, prenda.getFotos().length);
        assertSame(f1, prenda.getFoto(), "La foto principal es la primera cargada");
    }
}