package test;

import dominio.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestGestorOutfit {

    private GestorOutfit gestor;
    private Usuario usuario;
    private Armario armario;
    private Actividad reunion;

    @BeforeEach
    public void setUp() {
        usuario = new Usuario(1, "Pablo", "pablo@uce.edu.ec", "1234");
        usuario.setPerfil(new PerfilUsuario(1, "Formal", "M"));
        armario = usuario.getPerfil().getArmario();

        armario.agregarPrenda(new PrendaSuperior(1, "Camisa", "Blanco", true, "Oficina", "Templado", "Larga", "Ligero"));
        armario.agregarPrenda(new PrendaInferior(2, "Pantalon", "Negro", true, "Oficina", "Templado", "Recto", "Largo"));
        armario.agregarPrenda(new Calzado(3, "Zapato", "Negro", true, "Oficina", "Templado", "Cuero", false));
        armario.agregarPrenda(new Calzado(4, "Bota", "Cafe", true, "Oficina", "Templado", "Goma", true));
        armario.agregarPrenda(new PrendaSuperior(5, "Buso", "Gris", true, "Casual", "Frío", "Larga", "Alto"));

        gestor = new GestorOutfit(usuario);
        reunion = new Actividad(1, "Reunion", "09:00", "Oficina");
    }

    // Constructores y criterios
    @Test
    public void testConstructorDefecto() {
        GestorOutfit g = new GestorOutfit();
        assertEquals("Templado", g.getCriterioClima());
        assertEquals("Casual", g.getCriterioOcasion());
        assertFalse(g.isSugerenciaValida());
        assertNull(g.getUsuario());
        assertEquals(0, g.getOutfits().length);
    }

    @Test
    public void testSetCriteriosValidos() {
        gestor.setCriterioClima("Frío");
        gestor.setCriterioOcasion("Deporte");
        assertEquals("Frío", gestor.getCriterioClima());
        assertEquals("Deporte", gestor.getCriterioOcasion());
    }

    @Test
    public void testSetCriteriosInvalidosYNulos() {
        gestor.setCriterioClima("Nieve");
        gestor.setCriterioOcasion("Fiesta");
        gestor.setCriterioClima(null);
        gestor.setCriterioOcasion(null);
        gestor.setUsuario(null);

        assertEquals("Templado", gestor.getCriterioClima());
        assertEquals("Casual", gestor.getCriterioOcasion());
        assertSame(usuario, gestor.getUsuario(), "setUsuario(null) no debe borrar el usuario asignado");
    }

    // Relaciones con Clima y Actividad
    @Test
    public void testAgregarClimaActualizaElCriterio() {
        gestor.agregarClima(new Clima(1, 5.0, 10.0, "Nublado"));
        gestor.agregarClima(null);

        assertEquals(1, gestor.getClimas().length);
        assertEquals("Frío", gestor.getCriterioClima());
        assertSame(gestor.getClimas()[0], gestor.getClimaActual());
    }

    @Test
    public void testAgregarActividad() {
        gestor.agregarActividad(reunion);
        gestor.agregarActividad(null);
        assertEquals(1, gestor.getActividades().length);
    }

    // filtrarPrendasPorClima
    @Test
    public void testFiltrarPrendasPorClima() {
        String templado = gestor.filtrarPrendasPorClima();
        assertTrue(templado.contains("Camisa"));
        assertFalse(templado.contains("Buso"), "El buso es para clima frío");

        gestor.setCriterioClima("Frío");
        String frio = gestor.filtrarPrendasPorClima();
        assertTrue(frio.contains("Buso"));
        assertFalse(frio.contains("Camisa"));
    }

    @Test
    public void testFiltrarPrendasPorClimaIgnoraPrendasSucias() {
        armario.buscarPrendaPorId(1).setDisponibleLimpia(false);
        assertFalse(gestor.filtrarPrendasPorClima().contains("Camisa"));
    }

    @Test
    public void testFiltrarPrendasPorClimaSinResultados() {
        gestor.setCriterioClima("Cálido");
        assertTrue(gestor.filtrarPrendasPorClima().startsWith("No hay prendas"));
    }

    @Test
    public void testFiltrarSinUsuarioNoFalla() {
        GestorOutfit sinUsuario = new GestorOutfit();
        assertDoesNotThrow(() -> sinUsuario.filtrarPrendasPorClima());
    }

    // generarOutfit
    @Test
    public void testGenerarOutfit() {
        Outfit outfit = gestor.generarOutfit(reunion);

        assertNotNull(outfit);
        assertTrue(gestor.isSugerenciaValida());
        assertEquals("Oficina", outfit.getOcasionEvento());
        assertEquals(3, outfit.getPrendas().length, "Una superior, una inferior y un calzado");
        assertEquals(1, gestor.getOutfits().length);
        assertEquals(1, reunion.getOutfits().length, "El outfit queda asociado a la actividad");
        assertSame(outfit, gestor.getUltimoOutfit());
    }

    @Test
    public void testGenerarOutfitSinLluviaUsaElPrimerCalzado() {
        gestor.agregarClima(new Clima(1, 15.0, 10.0, "Despejado"));
        Outfit outfit = gestor.generarOutfit(reunion);
        assertEquals("Zapato", nombreDelCalzado(outfit));
    }

    @Test
    public void testGenerarOutfitConLluviaPrefiereCalzadoImpermeable() {
        gestor.agregarClima(new Clima(1, 15.0, 90.0, "Lluvia"));
        Outfit outfit = gestor.generarOutfit(reunion);
        assertEquals("Bota", nombreDelCalzado(outfit));
    }

    @Test
    public void testGenerarOutfitSinPrendasAdecuadas() {
        Actividad gimnasio = new Actividad(2, "Gimnasio", "18:00", "Deporte");
        assertNull(gestor.generarOutfit(gimnasio));
        assertFalse(gestor.isSugerenciaValida());
        assertEquals(0, gestor.getOutfits().length);
    }

    @Test
    public void testGenerarOutfitSinActividad() {
        assertNull(gestor.generarOutfit(null));
        assertFalse(gestor.isSugerenciaValida());
    }

    @Test
    public void testGenerarOutfitIgnoraPrendasSucias() {
        armario.buscarPrendaPorId(1).setDisponibleLimpia(false);
        Outfit outfit = gestor.generarOutfit(reunion);
        for (Prenda p : outfit.getPrendas()) {
            assertNotEquals("Camisa", p.getNombre());
        }
    }

    // modificarSugerencia
    @Test
    public void testModificarSugerenciaReemplazaPrendaDelMismoTipo() {
        gestor.generarOutfit(reunion);
        Prenda botaNueva = armario.buscarPrendaPorId(4);

        gestor.modificarSugerencia(botaNueva);

        assertTrue(gestor.isSugerenciaValida());
        assertTrue(contiene(gestor.getUltimoOutfit().getPrendas(), botaNueva));
        assertEquals(3, gestor.getUltimoOutfit().getPrendas().length);
    }

    @Test
    public void testModificarSugerenciaSinOutfitPrevio() {
        gestor.modificarSugerencia(armario.buscarPrendaPorId(1));
        assertFalse(gestor.isSugerenciaValida());
    }

    @Test
    public void testModificarSugerenciaConPrendaSucia() {
        gestor.generarOutfit(reunion);
        Prenda sucia = armario.buscarPrendaPorId(4);
        sucia.setDisponibleLimpia(false);

        gestor.modificarSugerencia(sucia);

        assertFalse(gestor.isSugerenciaValida());
        assertFalse(contiene(gestor.getUltimoOutfit().getPrendas(), sucia));
    }

    private boolean contiene(Prenda[] prendas, Prenda buscada) {
        for (Prenda p : prendas) {
            if (p == buscada) return true;
        }
        return false;
    }

    private String nombreDelCalzado(Outfit outfit) {
        for (Prenda p : outfit.getPrendas()) {
            if (p instanceof Calzado) return p.getNombre();
        }
        return null;
    }
}