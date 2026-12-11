package dominio;

import util.Validador;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Scanner;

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

    // CONSTRUCTORES
    public Clima() {
        this(0, 18.0, 10.0, "Nublado");
    }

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

    private static String calcularSensacion(double temp) {
        if (temp < 12.0) return "Frío";
        if (temp > 22.0) return "Cálido";
        return "Templado";
    }

    // GETTERS Y SETTERS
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

    // CRUD CONTROLADO POR CONTADOR totalClasificaciones
    public boolean existeClasificacionSugerida(ClasificacionPrenda c) {
        if (c == null) return false;
        for (int i = 0; i < totalClasificaciones; i++) {
            if (clasificacionesSugeridas[i].equals(c)) {
                return true;
            }
        }
        return false;
    }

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

    // Sobrecarga: toma una ClasificacionPrenda que YA existe en la lista por su ID (sin crear otra)
    public boolean agregarClasificacionSugerida(ClasificacionPrenda[] listaExistente, int idClasificacion) {
        if (listaExistente == null) return false;
        for (ClasificacionPrenda existente : listaExistente) {
            if (existente != null && existente.getIdClasificacion() == idClasificacion) {
                return agregarClasificacionSugerida(existente);
            }
        }
        return false;
    }

    public ClasificacionPrenda consultarClasificacionSugerida(int indice) {
        if (indice >= 0 && indice < totalClasificaciones) {
            return clasificacionesSugeridas[indice];
        }
        return null;
    }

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

    // METODOS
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

    public boolean verificarLluvia() {
        return probabilidadLluvia > 50.0;
    }

    public boolean verificarLluvia(double umbral) {
        return probabilidadLluvia > umbral;
    }

    public boolean verificarLluvia(Clima otroClima) {
        if (otroClima == null) return verificarLluvia();
        return this.verificarLluvia() || otroClima.verificarLluvia();
    }

    public String obtenerClimaRegistrado() {
        String fecha = (fechaRegistro != null) ? fechaRegistro.format(FORMATO_FECHA) : "Sin fecha";
        return "Clima [" + fecha + "]: " + tipoClima + " | " + temperatura + "°C (" + sensacionTermica + ") | Lluvia: " + probabilidadLluvia + "%";
    }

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

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Clima clima)) return false;
        return idClima == clima.idClima
                && Double.compare(clima.temperatura, temperatura) == 0
                && Objects.equals(tipoClima, clima.tipoClima);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idClima, temperatura, tipoClima);
    }

    @Override
    public String toString() {
        return obtenerClimaRegistrado();
    }
}