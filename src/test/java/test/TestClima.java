package test;

import java.time.LocalDate;
import dominio.ClasificacionPrenda;
import dominio.Clima;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestClima {

    private Clima clima;

    @BeforeEach
    public void setUp() {
        // Inicializamos un clima lluvioso antes de cada prueba
        clima = new Clima(1, 12.5, 80.0, "Lluvia");
    }

    // Tests de Constructores
    @Test
    public void testConstructorDefecto() {
        Clima cDefecto = new Clima();

        assertEquals(0, cDefecto.getIdClima());
        assertEquals(15.0, cDefecto.getTemperatura(), 0.001); // Se usa delta para los double
        assertEquals(20.0, cDefecto.getProbabilidadLluvia(), 0.001);
        assertEquals("Despejado", cDefecto.getTipoClima());
    }

    @Test
    public void testConstructorParametrizado() {
        assertEquals(1, clima.getIdClima());
        assertEquals(12.5, clima.getTemperatura(), 0.001);
        assertEquals(80.0, clima.getProbabilidadLluvia(), 0.001);
        assertEquals("Lluvia", clima.getTipoClima());
    }

    // Tests de Setters
    @Test
    public void testSetIdClima() {
        clima.setIdClima(5);
        assertEquals(5, clima.getIdClima());
    }

    @Test
    public void testSetTemperatura() {
        clima.setTemperatura(22.4);
        assertEquals(22.4, clima.getTemperatura(), 0.001);
    }

    @Test
    public void testSetProbabilidadLluvia() {
        clima.setProbabilidadLluvia(10.5);
        assertEquals(10.5, clima.getProbabilidadLluvia(), 0.001);
    }

    @Test
    public void testSetTipoClima() {
        clima.setTipoClima("Nublado");
        assertEquals("Nublado", clima.getTipoClima());
    }

    @Test
    public void testValidacionesRangosYNulos() {
        int idAntes = clima.getIdClima();
        double tempAntes = clima.getTemperatura();
        double lluviaAntes = clima.getProbabilidadLluvia();
        String tipoAntes = clima.getTipoClima();

        clima.setIdClima(-1);
        clima.setTemperatura(95.0);
        clima.setTemperatura(Double.NaN);
        clima.setProbabilidadLluvia(150.0);
        clima.setProbabilidadLluvia(-5.0);
        clima.setTipoClima("Lluvia 123");
        clima.setTipoClima(null);
        clima.setSensacionTermica(null);
        clima.setClasificacionesSugeridas(null);

        assertEquals(idAntes, clima.getIdClima(), "No debe aceptar IDs negativos");
        assertEquals(tempAntes, clima.getTemperatura(), 0.001, "No debe aceptar temperaturas fuera de rango ni NaN");
        assertEquals(lluviaAntes, clima.getProbabilidadLluvia(), 0.001, "No debe aceptar probabilidades fuera de 0..100");
        assertEquals(tipoAntes, clima.getTipoClima(), "No debe aceptar tipos inválidos ni null");
        assertNotNull(clima.getClasificacionesSugeridas());
    }

    // Tests de Lógica de Negocio y Límites
    @Test
    public void testVerificarLluviaTrue() {
        // El clima del setUp tiene 80.0 de probabilidad, debe retornar true
        assertTrue(clima.verificarLluvia(), "Debe retornar true si la probabilidad es mayor a 50%");
    }

    @Test
    public void testVerificarLluviaFalse() {
        // Límite exacto: no debe llover si es exactamente 50.0
        clima.setProbabilidadLluvia(50.0);
        assertFalse(clima.verificarLluvia(), "Debe retornar false si la probabilidad es exactamente 50%");

        // Menor al límite
        clima.setProbabilidadLluvia(49.9);
        assertFalse(clima.verificarLluvia(), "Debe retornar false si la probabilidad es menor a 50%");
    }

    @Test
    public void testConsultarPronostico() {
        // Verificamos que el metodo de consola se ejecute sin errores (no lance excepciones)
        assertDoesNotThrow(() -> clima.consultarPronostico());
    }

    // Tests de atributos y métodos del diagrama
    @Test
    public void testSensacionTermicaSeCalculaConLaTemperatura() {
        assertEquals("Templado", clima.getSensacionTermica()); // 12.5 °C
        clima.setTemperatura(5.0);
        assertEquals("Frío", clima.getSensacionTermica());
        clima.setTemperatura(30.0);
        assertEquals("Cálido", clima.getSensacionTermica());
    }

    @Test
    public void testSetSensacionTermica() {
        clima.setSensacionTermica("Frío");
        assertEquals("Frío", clima.getSensacionTermica());

        clima.setSensacionTermica("Helado"); // no pertenece al catálogo
        assertEquals("Frío", clima.getSensacionTermica());
    }

    @Test
    public void testFechaRegistro() {
        assertNotNull(clima.getFechaRegistro());
        LocalDate fecha = LocalDate.of(2026, 11, 14);
        clima.setFechaRegistro(fecha);
        assertEquals(fecha, clima.getFechaRegistro());

        clima.setFechaRegistro(null);
        assertEquals(fecha, clima.getFechaRegistro(), "Una fecha nula no debe reemplazar la anterior");
    }

    @Test
    public void testClasificacionesSugeridas() {
        assertEquals(0, clima.getClasificacionesSugeridas().length);
        clima.agregarClasificacionSugerida(new ClasificacionPrenda(1, "Chaqueta", "Impermeable"));
        clima.agregarClasificacionSugerida(null);
        assertEquals(1, clima.getClasificacionesSugeridas().length);
    }

    @Test
    public void testObtenerClimaRegistrado() {
        String texto = clima.obtenerClimaRegistrado();
        assertTrue(texto.contains("Lluvia"));
        assertTrue(texto.contains("12.5"));
        assertTrue(texto.contains("Templado"));
    }

    @Test
    public void testMetodosDeRegistroNoFallan() {
        assertDoesNotThrow(() -> clima.registrarClima());
        assertDoesNotThrow(() -> clima.actualizarClima());
        assertDoesNotThrow(() -> clima.eliminarClima());
    }
}