package dominio;

import util.Validador;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class Clima {
    private int idClima;
    private double temperatura;
    private double probabilidadLluvia;
    private String tipoClima;
    private String sensacionTermica;
    private LocalDate fechaRegistro;
    private ClasificacionPrenda[] clasificacionesSugeridas;

    // CONSTRUCTORES
    public Clima() {
        this(0, 15.0, 20.0, "Despejado");
    }

    public Clima(int idClima, double temperatura, double probabilidadLluvia, String tipoClima) {
        super();
        this.idClima = (idClima >= 0) ? idClima : 0;
        this.temperatura = (!Double.isNaN(temperatura) && temperatura >= -50.0 && temperatura <= 60.0) ? temperatura : 15.0;
        this.probabilidadLluvia = (!Double.isNaN(probabilidadLluvia) && probabilidadLluvia >= 0.0 && probabilidadLluvia <= 100.0) ? probabilidadLluvia : 20.0;
        this.tipoClima = (tipoClima != null && Validador.validarCaracteres(tipoClima)) ? tipoClima.trim() : "Despejado";
        this.sensacionTermica = calcularSensacion(this.temperatura);
        this.fechaRegistro = LocalDate.now();
        this.clasificacionesSugeridas = new ClasificacionPrenda[0];
    }

    private static String calcularSensacion(double temperatura) {
        if (temperatura < 12.0) return "Frío";
        if (temperatura > 22.0) return "Cálido";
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

    public void setSensacionTermica(String sensacionTermica) {
        if (sensacionTermica != null && Validador.validarClimaIdeal(sensacionTermica)) {
            this.sensacionTermica = sensacionTermica.trim();
        }
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        if (fechaRegistro != null) {
            this.fechaRegistro = fechaRegistro;
        }
    }

    public ClasificacionPrenda[] getClasificacionesSugeridas() {
        return Arrays.copyOf(clasificacionesSugeridas, clasificacionesSugeridas.length);
    }

    public void setClasificacionesSugeridas(ClasificacionPrenda[] clasificacionesSugeridas) {
        if (clasificacionesSugeridas != null) {
            this.clasificacionesSugeridas = Arrays.copyOf(clasificacionesSugeridas, clasificacionesSugeridas.length);
        }
    }

    // CRUD Y RELACIONES (1 A MUCHOS CON CLASIFICACIONPRENDA)
    public boolean existeClasificacionSugerida(ClasificacionPrenda clasificacion) {
        if (clasificacion == null) return false;
        for (ClasificacionPrenda c : clasificacionesSugeridas) {
            if (c != null && c.equals(clasificacion)) {
                return true;
            }
        }
        return false;
    }

    // Crear
    public void agregarClasificacionSugerida(ClasificacionPrenda clasificacion) {
        if (clasificacion != null && !existeClasificacionSugerida(clasificacion)) {
            clasificacionesSugeridas = Arrays.copyOf(clasificacionesSugeridas, clasificacionesSugeridas.length + 1);
            clasificacionesSugeridas[clasificacionesSugeridas.length - 1] = clasificacion;
        }
    }

    public void agregarClasificacionSugerida(int id, String categoria, String subcategoria) {
        agregarClasificacionSugerida(new ClasificacionPrenda(id, categoria, subcategoria));
    }

    // Consultar
    public ClasificacionPrenda consultarClasificacionSugerida(int indice) {
        if (indice >= 0 && indice < clasificacionesSugeridas.length) {
            return clasificacionesSugeridas[indice];
        }
        return null;
    }

    public ClasificacionPrenda consultarClasificacionSugerida(ClasificacionPrenda buscada) {
        if (buscada == null) return null;
        for (ClasificacionPrenda c : clasificacionesSugeridas) {
            if (c != null && c.equals(buscada)) {
                return c;
            }
        }
        return null;
    }

    // Editar
    public boolean editarClasificacionSugerida(int indice, ClasificacionPrenda nueva) {
        if (indice < 0 || indice >= clasificacionesSugeridas.length || nueva == null) {
            return false;
        }
        if (!clasificacionesSugeridas[indice].equals(nueva) && existeClasificacionSugerida(nueva)) {
            return false;
        }
        clasificacionesSugeridas[indice] = nueva;
        return true;
    }

    public boolean editarClasificacionSugerida(ClasificacionPrenda actual, ClasificacionPrenda nueva) {
        if (actual == null || nueva == null) return false;
        for (int i = 0; i < clasificacionesSugeridas.length; i++) {
            if (clasificacionesSugeridas[i] != null && clasificacionesSugeridas[i].equals(actual)) {
                return editarClasificacionSugerida(i, nueva);
            }
        }
        return false;
    }

    // Eliminar
    public ClasificacionPrenda eliminarClasificacionSugerida(int indice) {
        if (indice < 0 || indice >= clasificacionesSugeridas.length) {
            return null;
        }
        ClasificacionPrenda eliminada = clasificacionesSugeridas[indice];
        ClasificacionPrenda[] nuevo = new ClasificacionPrenda[clasificacionesSugeridas.length - 1];
        for (int i = 0, j = 0; i < clasificacionesSugeridas.length; i++) {
            if (i != indice) {
                nuevo[j++] = clasificacionesSugeridas[i];
            }
        }
        clasificacionesSugeridas = nuevo;
        return eliminada;
    }

    public boolean eliminarClasificacionSugerida(ClasificacionPrenda clasificacion) {
        if (clasificacion == null) return false;
        for (int i = 0; i < clasificacionesSugeridas.length; i++) {
            if (clasificacionesSugeridas[i] != null && clasificacionesSugeridas[i].equals(clasificacion)) {
                eliminarClasificacionSugerida(i);
                return true;
            }
        }
        return false;
    }

    // METODOS
    public void ingresarClimaManual(Scanner sc) {
        if (sc == null) return;

        System.out.println("\n--- INGRESO MANUAL DEL CLIMA ---");

        while (true) {
            System.out.print("Ingrese la temperatura en °C (-50 a 60): ");
            String entradaTemp = sc.nextLine().trim().replace(",", ".");
            try {
                double temp = Double.parseDouble(entradaTemp);
                if (!Double.isNaN(temp) && temp >= -50.0 && temp <= 60.0) {
                    setTemperatura(temp);
                    break;
                }
                System.out.println("[ERROR]: La temperatura debe estar entre -50 °C y 60 °C.");
            } catch (NumberFormatException e) {
                System.out.println("[ERROR]: Ingrese un número válido para la temperatura.");
            }
        }

        while (true) {
            System.out.print("Ingrese la probabilidad de lluvia en % (0 a 100): ");
            String entradaLluvia = sc.nextLine().trim().replace(",", ".");
            try {
                double lluvia = Double.parseDouble(entradaLluvia);
                if (!Double.isNaN(lluvia) && lluvia >= 0.0 && lluvia <= 100.0) {
                    setProbabilidadLluvia(lluvia);
                    break;
                }
                System.out.println("[ERROR]: La probabilidad debe estar entre 0% y 100%.");
            } catch (NumberFormatException e) {
                System.out.println("[ERROR]: Ingrese un número válido para la probabilidad.");
            }
        }

        while (true) {
            System.out.print("Ingrese el tipo de clima (ej. Despejado, Nublado, Lluvioso, Soleado): ");
            String entradaTipo = sc.nextLine().trim();
            if (Validador.validarCaracteres(entradaTipo)) {
                setTipoClima(entradaTipo);
                break;
            }
            System.out.println("[ERROR]: Tipo de clima inválido. Use solo letras y espacios.");
        }

        this.fechaRegistro = LocalDate.now();
        System.out.println("[RESULTADO]: Clima registrado manualmente -> " + obtenerClimaRegistrado());
    }

    public void consultarPronostico() {
        System.out.println("[RESULTADO]: Datos meteorológicos sincronizados.");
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

    public void registrarClima() {
        this.fechaRegistro = LocalDate.now();
        System.out.println("[RESULTADO]: Clima registrado el " + fechaRegistro.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + ".");
    }

    public void actualizarClima() {
        System.out.println("[RESULTADO]: Datos del clima actualizados.");
    }

    public void actualizarClima(Clima referencia) {
        if (referencia != null) {
            setTemperatura(referencia.getTemperatura());
            setProbabilidadLluvia(referencia.getProbabilidadLluvia());
            setTipoClima(referencia.getTipoClima());
            setFechaRegistro(referencia.getFechaRegistro());
        }
    }

    public void eliminarClima() {
        System.out.println("[RESULTADO]: Registro de clima eliminado.");
    }

    public String obtenerClimaRegistrado() {
        String fechaTexto = (fechaRegistro != null)
                ? fechaRegistro.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                : "sin fecha";
        return "Clima #" + idClima + ": " + tipoClima + ", " + temperatura + " °C, lluvia " + probabilidadLluvia
                + "%, sensación " + sensacionTermica + " (registrado el " + fechaTexto + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Clima clima)) return false;
        return idClima == clima.idClima && Double.compare(temperatura, clima.temperatura) == 0 && Double.compare(probabilidadLluvia, clima.probabilidadLluvia) == 0 && Objects.equals(tipoClima, clima.tipoClima) && Objects.equals(sensacionTermica, clima.sensacionTermica) && Objects.equals(fechaRegistro, clima.fechaRegistro) && Objects.deepEquals(clasificacionesSugeridas, clima.clasificacionesSugeridas);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idClima, temperatura, probabilidadLluvia, tipoClima, sensacionTermica, fechaRegistro, Arrays.hashCode(clasificacionesSugeridas));
    }

    @Override
    public String toString() {
        return "Clima{" +
                "idClima=" + idClima +
                ", temperatura=" + temperatura +
                ", probabilidadLluvia=" + probabilidadLluvia +
                ", tipoClima='" + tipoClima + '\'' +
                ", sensacionTermica='" + sensacionTermica + '\'' +
                ", fechaRegistro=" + fechaRegistro +
                ", totalClasificaciones=" + clasificacionesSugeridas.length +
                '}';
    }
}