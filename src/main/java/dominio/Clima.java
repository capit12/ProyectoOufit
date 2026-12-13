package dominio;

import util.Validador;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Scanner;

/*
 * Clase Clima:
 * Guarda los datos del estado del tiempo (temperatura, lluvia y tipo de clima)
 * para ayudar a decidir qué ropa es adecuada para el día.
 */
public class Clima {
    private static final int CAPACIDAD_INICIAL = 3;
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private int idClima;
    private double temperatura;
    private double probabilidadLluvia;
    private String tipoClima;
    private String sensacionTermica;
    private LocalDate fechaRegistro;
    private ClasificacionPrenda[] clasificacionesSugeridas;
    private int totalClasificaciones;

    /* Constructor vacío: clima templado y nublado por defecto */
    public Clima() {
        this(0, 18.0, 10.0, "Nublado");
    }

    /* Constructor con datos: valida temperatura y lluvia, y calcula si hace frío o calor */
    public Clima(int idClima, double temperatura, double probabilidadLluvia, String tipoClima) {
        this.idClima = (idClima >= 0) ? idClima : 0;
        this.temperatura = (!Double.isNaN(temperatura) && temperatura >= -50.0 && temperatura <= 60.0)
                ? temperatura : 18.0;
        this.probabilidadLluvia = (!Double.isNaN(probabilidadLluvia) && probabilidadLluvia >= 0.0 && probabilidadLluvia <= 100.0)
                ? probabilidadLluvia : 10.0;
        this.tipoClima = (tipoClima != null && Validador.validarCaracteres(tipoClima))
                ? tipoClima.trim() : "Nublado";
        this.sensacionTermica = calcularSensacion(this.temperatura);
        this.fechaRegistro = LocalDate.now();
        this.clasificacionesSugeridas = new ClasificacionPrenda[CAPACIDAD_INICIAL];
        this.totalClasificaciones = 0;
    }

    /* Clasifica la temperatura en Frío, Templado o Cálido */
    private static String calcularSensacion(double temp) {
        if (temp < 12.0) return "Frío";
        if (temp > 22.0) return "Cálido";
        return "Templado";
    }

    /* Getters y Setters */
    public int getIdClima() {
        return idClima;
    }

    public void setIdClima(int idClima) {
        if (idClima >= 0) {
            this.idClima = idClima;
        }
    }

    public double getTemperatura() {
        return temperatura;
    }

    /* Al cambiar la temperatura, recalcula automáticamente la sensación térmica */
    public void setTemperatura(double temperatura) {
        if (!Double.isNaN(temperatura) && temperatura >= -50.0 && temperatura <= 60.0) {
            this.temperatura = temperatura;
            this.sensacionTermica = calcularSensacion(temperatura);
        }
    }

    public double getProbabilidadLluvia() {
        return probabilidadLluvia;
    }

    public void setProbabilidadLluvia(double probabilidadLluvia) {
        if (!Double.isNaN(probabilidadLluvia) && probabilidadLluvia >= 0.0 && probabilidadLluvia <= 100.0) {
            this.probabilidadLluvia = probabilidadLluvia;
        }
    }

    public String getTipoClima() {
        return tipoClima;
    }

    public void setTipoClima(String tipoClima) {
        if (tipoClima != null && Validador.validarCaracteres(tipoClima)) {
            this.tipoClima = tipoClima.trim();
        }
    }

    public String getSensacionTermica() {
        return sensacionTermica;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        if (fechaRegistro != null) {
            this.fechaRegistro = fechaRegistro;
        }
    }

    public int getTotalClasificaciones() {
        return totalClasificaciones;
    }

    /* Devuelve solo las clasificaciones sugeridas reales sin espacios nulos */
    public ClasificacionPrenda[] getClasificacionesSugeridas() {
        ClasificacionPrenda[] copia = new ClasificacionPrenda[totalClasificaciones];
        System.arraycopy(clasificacionesSugeridas, 0, copia, 0, totalClasificaciones);
        return copia;
    }

    public void setClasificacionesSugeridas(ClasificacionPrenda[] nuevas) {
        if (nuevas != null) {
            int capacidad = Math.max(CAPACIDAD_INICIAL, nuevas.length);
            this.clasificacionesSugeridas = new ClasificacionPrenda[capacidad];
            this.totalClasificaciones = 0;
            for (ClasificacionPrenda c : nuevas) {
                if (c != null) {
                    this.clasificacionesSugeridas[totalClasificaciones++] = c;
                }
            }
        }
    }

    /* Revisa si una clasificación ya está sugerida para este clima */
    public boolean existeClasificacionSugerida(ClasificacionPrenda c) {
        if (c == null) return false;
        for (int i = 0; i < totalClasificaciones; i++) {
            if (clasificacionesSugeridas[i].equals(c)) {
                return true;
            }
        }
        return false;
    }

    /* Agrega una clasificación sugerida y amplía el arreglo si se llena */
    public boolean agregarClasificacionSugerida(ClasificacionPrenda c) {
        if (c == null || existeClasificacionSugerida(c)) {
            return false;
        }
        if (totalClasificaciones == clasificacionesSugeridas.length) {
            ClasificacionPrenda[] ampliado = new ClasificacionPrenda[clasificacionesSugeridas.length + CAPACIDAD_INICIAL];
            System.arraycopy(clasificacionesSugeridas, 0, ampliado, 0, totalClasificaciones);
            clasificacionesSugeridas = ampliado;
        }
        clasificacionesSugeridas[totalClasificaciones] = c;
        totalClasificaciones++;
        return true;
    }

    /* Busca una clasificación existente por ID y la asocia a este clima */
    public boolean agregarClasificacionSugerida(ClasificacionPrenda[] listaExistente, int idClasificacion) {
        if (listaExistente == null) return false;
        for (ClasificacionPrenda existente : listaExistente) {
            if (existente != null && existente.getIdClasificacion() == idClasificacion) {
                return agregarClasificacionSugerida(existente);
            }
        }
        return false;
    }

    /* Obtiene una clasificación sugerida por su posición */
    public ClasificacionPrenda consultarClasificacionSugerida(int indice) {
        if (indice >= 0 && indice < totalClasificaciones) {
            return clasificacionesSugeridas[indice];
        }
        return null;
    }

    /* Cambia una clasificación sugerida por otra nueva */
    public boolean editarClasificacionSugerida(int indice, ClasificacionPrenda nueva) {
        if (indice < 0 || indice >= totalClasificaciones || nueva == null) {
            return false;
        }
        if (!clasificacionesSugeridas[indice].equals(nueva) && existeClasificacionSugerida(nueva)) {
            return false;
        }
        clasificacionesSugeridas[indice] = nueva;
        return true;
    }

    /* Elimina una clasificación sugerida y acomoda las restantes */
    public ClasificacionPrenda eliminarClasificacionSugerida(int indice) {
        if (indice < 0 || indice >= totalClasificaciones) {
            return null;
        }
        ClasificacionPrenda eliminada = clasificacionesSugeridas[indice];
        int elementosAMover = totalClasificaciones - indice - 1;
        if (elementosAMover > 0) {
            System.arraycopy(clasificacionesSugeridas, indice + 1, clasificacionesSugeridas, indice, elementosAMover);
        }
        clasificacionesSugeridas[totalClasificaciones - 1] = null;
        totalClasificaciones--;
        return eliminada;
    }

    /* Pide al usuario por consola escribir la temperatura, probabilidad de lluvia y tipo de clima */
    public void ingresarClimaManual(Scanner sc) {
        if (sc == null) return;
        while (true) {
            System.out.print("Temperatura (°C): ");
            String txt = sc.nextLine().trim().replace(",", ".");
            try {
                double t = Double.parseDouble(txt);
                if (t >= -50.0 && t <= 60.0) {
                    setTemperatura(t);
                    break;
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("[ERROR]: Ingrese una temperatura válida (-50 a 60).");
        }
        while (true) {
            System.out.print("Probabilidad de lluvia (0-100): ");
            String txt = sc.nextLine().trim().replace(",", ".");
            try {
                double p = Double.parseDouble(txt);
                if (p >= 0.0 && p <= 100.0) {
                    setProbabilidadLluvia(p);
                    break;
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("[ERROR]: Ingrese un porcentaje válido (0 a 100).");
        }
        while (true) {
            System.out.print("Tipo de clima (Soleado/Nublado/Lluvioso): ");
            String tipo = sc.nextLine().trim();
            if (Validador.validarCaracteres(tipo)) {
                setTipoClima(tipo);
                break;
            }
            System.out.println("[ERROR]: Solo letras y espacios.");
        }
        this.fechaRegistro = LocalDate.now();
    }

    /* Devuelve true si la probabilidad de lluvia supera el 50% */
    public boolean verificarLluvia() {
        return probabilidadLluvia > 50.0;
    }

    /* Devuelve true si la lluvia supera un porcentaje personalizado */
    public boolean verificarLluvia(double umbral) {
        return probabilidadLluvia > umbral;
    }

    /* Devuelve true si este clima o el otro clima tienen alta probabilidad de lluvia */
    public boolean verificarLluvia(Clima otroClima) {
        if (otroClima == null) return verificarLluvia();
        return this.verificarLluvia() || otroClima.verificarLluvia();
    }

    /* Arma una cadena con la fecha, tipo de clima, grados y porcentaje de lluvia */
    public String obtenerClimaRegistrado() {
        String fecha = (fechaRegistro != null) ? fechaRegistro.format(FORMATO_FECHA) : "Sin fecha";
        return "Clima [" + fecha + "]: " + tipoClima + " | " + temperatura + "°C (" + sensacionTermica + ") | Lluvia: " + probabilidadLluvia + "%";
    }

    /* Imprime en pantalla el pronóstico registrado */
    public void consultarPronostico() {
        System.out.println("[PRONÓSTICO]: " + obtenerClimaRegistrado());
    }

    public void registrarClima() {
        System.out.println("[RESULTADO]: Clima registrado correctamente.");
    }

    public void actualizarClima() {
        System.out.println("[RESULTADO]: Datos meteorológicos actualizados.");
    }

    public void eliminarClima() {
        System.out.println("[RESULTADO]: Registro de clima eliminado.");
    }

    /* Dos climas son iguales si tienen la misma fecha, tipo, temperatura y lluvia */
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Clima clima)) return false;
        return Double.compare(clima.temperatura, temperatura) == 0
                && Double.compare(clima.probabilidadLluvia, probabilidadLluvia) == 0
                && Objects.equals(fechaRegistro, clima.fechaRegistro)
                && Objects.equals(tipoClima != null ? tipoClima.toLowerCase() : null,
                clima.tipoClima != null ? clima.tipoClima.toLowerCase() : null);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                fechaRegistro,
                tipoClima != null ? tipoClima.toLowerCase() : null,
                temperatura,
                probabilidadLluvia
        );
    }

    @Override
    public String toString() {
        return obtenerClimaRegistrado();
    }
}