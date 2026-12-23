package test;

import dominio.Armario;
import dominio.Calzado;
import dominio.NivelAbrigo;
import dominio.Prenda;
import dominio.PrendaInferior;
import dominio.PrendaSuperior;
import dominio.SensacionTermica;
import dominio.TipoOcasion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestArmario {

    private Armario armario;
    private Prenda prenda1;
    private Prenda prenda2;
    private Prenda prenda3;

    @BeforeEach
    public void setUp() {
        // Inicializamos el armario y algunas prendas usando subclases y enums
        armario = new Armario(1, "Armario Principal");

        prenda1 = new PrendaSuperior(1, "Camisa", "Azul", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Larga", NivelAbrigo.LIGERO);
        prenda2 = new PrendaInferior(2, "Jean", "Negro", true, TipoOcasion.CASUAL, SensacionTermica.FRIO, "Recto", "Largo");
        prenda3 = new PrendaSuperior(3, "Camiseta", "Blanco", true, TipoOcasion.DEPORTE, SensacionTermica.CALIDO, "Corta", NivelAbrigo.LIGERO);

        // Llenamos el armario base con el metodo de IGestionable<Prenda>
        armario.agregar(prenda1);
        armario.agregar(prenda2);
        armario.agregar(prenda3);
    }

    // Tests de Constructores
    @Test
    public void testConstructorDefecto() {
        Armario aDefecto = new Armario();

        assertEquals(0, aDefecto.getIdArmario());
        assertEquals("Mi Armario", aDefecto.getNombreArmario());
        assertEquals(0, aDefecto.getTotalPrendas());
        assertTrue(aDefecto.estaVacio(), "El armario por defecto debería estar vacío");
    }

    @Test
    public void testConstructorParametrizado() {
        // Probamos un armario nuevo sin llenarlo aún
        Armario aParametrizado = new Armario(2, "Armario de Verano");

        assertEquals(2, aParametrizado.getIdArmario());
        assertEquals("Armario de Verano", aParametrizado.getNombreArmario());
        assertEquals(0, aParametrizado.getTotalPrendas());
    }

    // Tests de Setters (Caminos Felices y Tristes)
    @Test
    public void testSetNombreArmarioValido() {
        armario.setNombreArmario("Armario Deportivo");
        assertEquals("Armario Deportivo", armario.getNombreArmario());
    }

    @Test
    public void testSetNombreArmarioInvalido() {
        String nombreAntes = armario.getNombreArmario();
        armario.setNombreArmario("123 Armario"); // Contiene números, el validador lo rechaza
        assertEquals(nombreAntes, armario.getNombreArmario(), "El nombre no debió cambiar");
    }

    @Test
    public void testSetPrendas() {
        Prenda[] nuevaLista = {prenda1};

        armario.setPrendas(nuevaLista);

        assertEquals(1, armario.getPrendas().length);
        assertEquals(1, armario.getTotalPrendas(), "El total de prendas debe actualizarse al usar setPrendas");
    }

    @Test
    public void testValidacionesNulosEIdNegativo() {
        int idAntes = armario.getIdArmario();
        String nombreAntes = armario.getNombreArmario();
        int totalAntes = armario.getTotalPrendas();

        armario.setIdArmario(-5);
        armario.setNombreArmario(null);
        armario.setPrendas(null);
        armario.agregar(null);

        assertEquals(idAntes, armario.getIdArmario(), "El ID no debe aceptar negativos");
        assertEquals(nombreAntes, armario.getNombreArmario(), "El nombre no debe cambiar con null");
        assertEquals(totalAntes, armario.getTotalPrendas(), "Ni setPrendas(null) ni agregar(null) deben alterar el total");
    }

    // Tests de Lógica de Listas
    @Test
    public void testAgregarPrenda() {
        Prenda prenda4 = new PrendaSuperior(4, "Chaqueta", "Gris", true, TipoOcasion.CASUAL, SensacionTermica.FRIO, "Larga", NivelAbrigo.ALTO);
        assertTrue(armario.agregar(prenda4));
        assertFalse(armario.agregar(prenda4));


        assertEquals(4, armario.getPrendas().length);
        assertEquals(4, armario.getTotalPrendas());
    }

    @Test
    public void testEliminarPrenda() {
        // Eliminamos el elemento en el índice 0 (que es la Camisa Azul)
        Prenda eliminada = armario.eliminar(0);

        assertEquals("Camisa", eliminada.getNombre());
        assertEquals(2, armario.getPrendas().length);
        assertEquals(2, armario.getTotalPrendas());
    }

    @Test
    public void testEstaVacio() {
        assertFalse(armario.estaVacio());

        armario.eliminar(2);
        armario.eliminar(1);
        armario.eliminar(0);

        assertTrue(armario.estaVacio(), "El armario debería estar vacío tras eliminar todo");
    }

    // Tests de Búsqueda por Patrón (Regex)
    @Test
    public void testBuscarPrendasPorPatronColor() {
        // Debe encontrar "Azul" o "Negro"
        Prenda[] resultados = armario.buscarPrendasPorPatron("azul|negro");
        assertEquals(2, resultados.length);
    }

    @Test
    public void testBuscarPrendasPorPatronNombre() {
        // Busca palabras que empiecen por "ca" (Camisa, Camiseta)
        Prenda[] resultados = armario.buscarPrendasPorPatron("^ca.*");
        assertEquals(2, resultados.length);
    }

    @Test
    public void testBuscarPrendasPorPatronSinResultados() {
        Prenda[] resultados = armario.buscarPrendasPorPatron("Rojo");
        assertEquals(0, resultados.length);
    }

    @Test
    public void testBuscarPrendasPorPatronInvalido() {
        // Un patrón regex mal formado como "[" debería ser manejado por el Validador
        // y devolver 0 coincidencias en lugar de romper el programa.
        Prenda[] resultados = armario.buscarPrendasPorPatron("[");
        assertEquals(0, resultados.length);
    }

    // Métodos del diagrama: consultarInventario y analizarFaltantes
    @Test
    public void testBuscarPrendaPorId() {
        assertSame(prenda2, armario.buscarPrendaPorId(2));
        assertNull(armario.buscarPrendaPorId(99));
    }

    @Test
    public void testConsultarInventario() {
        String inventario = armario.consultarInventario();
        assertTrue(inventario.contains("Total de prendas: 3"));
        assertTrue(inventario.contains("Camisa"));
        assertTrue(inventario.contains("Jean"));
    }

    @Test
    public void testConsultarInventarioVacio() {
        assertTrue(new Armario().consultarInventario().contains("Armario vacío"));
    }

    @Test
    public void testAnalizarFaltantesArmarioVacio() {
        String resultado = new Armario().analizarFaltantes();
        assertTrue(resultado.contains("prenda superior"));
        assertTrue(resultado.contains("prenda inferior"));
        assertTrue(resultado.contains("calzado"));
    }

    @Test
    public void testAnalizarFaltantesArmarioCompleto() {
        Armario completo = new Armario(5, "Completo");
        completo.agregar(new PrendaSuperior(1, "Camisa", "Azul", true, TipoOcasion.OFICINA, SensacionTermica.TEMPLADO, "Larga", NivelAbrigo.MEDIO));
        completo.agregar(new PrendaInferior(2, "Pantalon", "Negro", true, TipoOcasion.CASUAL, SensacionTermica.TEMPLADO, "Recto", "Largo"));
        completo.agregar(new Calzado(3, "Zapatilla", "Blanco", true, TipoOcasion.DEPORTE, SensacionTermica.TEMPLADO, "Goma", false));
        assertEquals("No faltan prendas esenciales en el armario.", completo.analizarFaltantes());
    }
}