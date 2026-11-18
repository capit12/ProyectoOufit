package test;

import dominio.ClasificacionPrenda;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestClasificacionPrenda {

    private ClasificacionPrenda clasificacion;

    @BeforeEach
    public void setUp() {
        // Configuramos una clasificación válida antes de cada prueba
        clasificacion = new ClasificacionPrenda(1, "Camisa", "Manga Larga");
    }

    // Tests de Constructores
    @Test
    public void testConstructorDefecto() {
        ClasificacionPrenda cDefecto = new ClasificacionPrenda();

        assertEquals(0, cDefecto.getIdClasificacion());
        assertEquals("General", cDefecto.getCategoria());
        assertEquals("General", cDefecto.getSubcategoria());
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals(1, clasificacion.getIdClasificacion());
        assertEquals("Camisa", clasificacion.getCategoria());
        assertEquals("Manga Larga", clasificacion.getSubcategoria());
    }

    // Tests de Setters (Caminos Felices)
    @Test
    public void testSetIdClasificacion() {
        clasificacion.setIdClasificacion(10);
        assertEquals(10, clasificacion.getIdClasificacion());
    }

    @Test
    public void testSetCategoriaValida() {
        clasificacion.setCategoria("Pantalón"); // Acepta tildes gracias al Validador
        assertEquals("Pantalón", clasificacion.getCategoria());
    }

    @Test
    public void testSetSubcategoriaValida() {
        clasificacion.setSubcategoria("Vaquero");
        assertEquals("Vaquero", clasificacion.getSubcategoria());
    }

    // Tests de Validadores (Caminos Tristes y Nulos)
    @Test
    public void testSetIdClasificacionNegativo() {
        int idAntes = clasificacion.getIdClasificacion();
        clasificacion.setIdClasificacion(-1);
        assertEquals(idAntes, clasificacion.getIdClasificacion(), "El ID no debe aceptar valores negativos");
    }

    @Test
    public void testSetCategoriaInvalida() {
        String categoriaAntes = clasificacion.getCategoria(); // "Camisa"

        clasificacion.setCategoria("Pantalón 123");
        assertEquals(categoriaAntes, clasificacion.getCategoria(), "La categoría no debió cambiar si contiene números");

        clasificacion.setCategoria(null);
        assertEquals(categoriaAntes, clasificacion.getCategoria(), "La categoría no debe cambiar con null");
    }

    @Test
    public void testSetSubcategoriaInvalida() {
        String subcategoriaAntes = clasificacion.getSubcategoria(); // "Manga Larga"

        clasificacion.setSubcategoria("Vaquero@");
        assertEquals(subcategoriaAntes, clasificacion.getSubcategoria(), "La subcategoría no debió cambiar si es inválida");

        clasificacion.setSubcategoria(null);
        assertEquals(subcategoriaAntes, clasificacion.getSubcategoria(), "La subcategoría no debe cambiar con null");
    }

    // Tests de Métodos Especiales
    @Test
    public void testToString() {
        // Verifica que el formato devuelto por toString sea exactamente "Categoría / Subcategoría"
        String resultadoEsperado = "Camisa / Manga Larga";
        assertEquals(resultadoEsperado, clasificacion.toString());
    }

    // Tests de Métodos del diagrama
    @Test
    public void testClasificarAutomatico() {
        assertEquals("Superior", clasificacion.clasificarAutomatico()); // Camisa / Manga Larga
        assertEquals("Inferior", new ClasificacionPrenda(2, "Pantalon", "Jean").clasificarAutomatico());
        assertEquals("Calzado", new ClasificacionPrenda(3, "Zapatilla", "Deportiva").clasificarAutomatico());
        assertEquals("Otro", new ClasificacionPrenda(4, "Bufanda", "Lana").clasificarAutomatico());
    }

    @Test
    public void testAsignarCategoria() {
        clasificacion.asignarCategoria("Chaqueta");
        assertEquals("Chaqueta", clasificacion.getCategoria());

        clasificacion.asignarCategoria("Chaqueta 2"); // contiene números
        assertEquals("Chaqueta", clasificacion.getCategoria(), "La categoría inválida no debe asignarse");

        clasificacion.asignarCategoria((String) null);
        assertEquals("Chaqueta", clasificacion.getCategoria(), "La categoría nula no debe asignarse");

        clasificacion.asignarCategoria((ClasificacionPrenda) null);
        assertEquals("Chaqueta", clasificacion.getCategoria(), "La referencia nula no debe alterar la categoría");
    }
}