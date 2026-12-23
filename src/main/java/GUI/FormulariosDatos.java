package GUI;

import dominio.*;
import util.Validador;
import java.text.Normalizer;
import java.util.Scanner;
import java.util.function.Predicate;

/*
- Clase FormulariosDatos:
- Muestra los formularios por consola para registrar cuentas, clima,
- prendas y actividades, validando cada entrada y convirtiéndola a los enums del dominio.
 */
public class FormulariosDatos {
    private static Scanner sn = new Scanner(System.in);
    int id = 0; // Prenda le asignará un ID aleatorio entre 1000 y 9999

    /* Repite la pregunta hasta que el texto cumpla la validación (regex) indicada */
    private static String leerValidado(String mensaje, Predicate<String> validador, String error) {
        String texto;
        while (true) {
            System.out.print(mensaje);
            texto = sn.nextLine().trim();
            if (validador.test(texto)) return texto;
            System.out.println("[ERROR]: " + error);
        }
    }

    /* Quita tildes y pasa a mayúsculas para convertir textos como "Frío" o "Cálido" al enum */
    private static String normalizarEnum(String texto) {
        return Normalizer.normalize(texto.trim(), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toUpperCase();
    }

    /* Pide los datos por consola y crea un Usuario junto con su PerfilUsuario */
    public static Usuario formularioGestionarCuenta() {
        System.out.println("\n---  REGISTRO DE CUENTA ---");

        int id = Integer.parseInt(leerValidado("Ingrese ID de Usuario (Solo números enteros): ",
                Validador::validarEnteroPositivo, "El ID debe ser un entero positivo."));

        String nombre = leerValidado("Ingrese Nombre de Usuario (Solo letras): ",
                Validador::validarCaracteres, "Use solo letras y espacios.");

        String correo = leerValidado("Ingrese Correo Electrónico (ejemplo@uce.edu.ec): ",
                Validador::validarCorreo, "Correo con formato inválido.");

        String contrasenia = leerValidado("Ingrese Contraseña de Seguridad (mín. 4 caracteres, sin espacios): ",
                Validador::validarContrasenia, "Contraseña inválida.");

        Usuario nuevoUsuario = new Usuario(id, nombre, correo, contrasenia);

        String estilo = leerValidado("Ingrese su Estilo Preferido (Casual/Formal): ",
                Validador::validarEstilo, "Elija Casual o Formal.");
        String tallaStr = leerValidado("Ingrese su Talla de Ropa (XS/S/M/L/XL): ",
                Validador::validarTalla, "Talla inválida.");
        Talla talla = Talla.valueOf(normalizarEnum(tallaStr));

        PerfilUsuario perfil = new PerfilUsuario(201, estilo, talla);
        nuevoUsuario.setPerfil(perfil);

        return nuevoUsuario;
    }

    /* Delega la carga manual del clima a la clase Clima */
    public static void formularioGestionarClima(Clima clima) {
        if (clima != null) {
            clima.ingresarClimaManual(sn);
        }
    }

    /* Pide los datos por consola y crea una PrendaSuperior, PrendaInferior o Calzado */
    public static Prenda formularioGestionarPrenda() {
        System.out.println("\n---  REGISTRO DE PRENDA ---");

        int id = Integer.parseInt(leerValidado("Ingrese ID de Prenda (Solo números enteros): ",
                Validador::validarEnteroPositivo, "El ID debe ser un entero positivo."));

        String tipo = leerValidado("Seleccione el Tipo de Prenda (Superior/Inferior/Calzado): ",
                Validador::validarTipoPrenda, "Elija Superior, Inferior o Calzado.");
        String nombre = leerValidado("Ingrese el Nombre de la Prenda (Solo letras): ",
                Validador::validarCaracteres, "Use solo letras y espacios.");
        String color = leerValidado("Ingrese el Color Dominante (Solo letras): ",
                Validador::validarCaracteres, "Use solo letras y espacios.");

        String ocasionStr = leerValidado("Seleccione Ocasión de Uso (Oficina/Casual/Deporte): ",
                Validador::validarOcasion, "Elija Oficina, Casual o Deporte.");
        TipoOcasion ocasion = TipoOcasion.valueOf(normalizarEnum(ocasionStr));

        String climaStr = leerValidado("Seleccione Tipo de Clima Ideal (Frío/Cálido/Templado): ",
                Validador::validarClimaIdeal, "Elija Frío, Cálido o Templado.");
        SensacionTermica climaIdeal = SensacionTermica.valueOf(normalizarEnum(climaStr));

        Prenda prenda;
        switch (tipo.toLowerCase()) {
            case "superior": {
                String manga = leerValidado("Ingrese el Tipo de Manga (ej. Larga, Corta): ",
                        Validador::validarCaracteres, "Use solo letras y espacios.");
                String abrigoStr = leerValidado("Ingrese el Nivel de Abrigo (Ligero/Medio/Alto): ",
                        Validador::validarNivelAbrigo, "Elija Ligero, Medio o Alto.");
                NivelAbrigo abrigo = NivelAbrigo.valueOf(normalizarEnum(abrigoStr));
                prenda = new PrendaSuperior(id, nombre, color, true, ocasion, climaIdeal, manga, abrigo);
                break;
            }
            case "inferior": {
                String corte = leerValidado("Ingrese el Corte (ej. Recto, Slim): ",
                        Validador::validarCaracteres, "Use solo letras y espacios.");
                String largo = leerValidado("Ingrese el Largo (ej. Corto, Largo): ",
                        Validador::validarCaracteres, "Use solo letras y espacios.");
                prenda = new PrendaInferior(id, nombre, color, true, ocasion, climaIdeal, corte, largo);
                break;
            }
            default: {
                String suela = leerValidado("Ingrese el Tipo de Suela (ej. Goma): ",
                        Validador::validarCaracteres, "Use solo letras y espacios.");
                String impermeable = leerValidado("¿Es impermeable? (Sí/No): ",
                        Validador::validarSiNo, "Responda Sí o No.");
                prenda = new Calzado(id, nombre, color, true, ocasion, climaIdeal, suela, Validador.esAfirmativo(impermeable));
            }
        }

        String categoria = leerValidado("Ingrese la Categoría de la prenda (ej. Camisa, Pantalón): ",
                Validador::validarCaracteres, "Use solo letras y espacios.");
        String subcategoria = leerValidado("Ingrese la Subcategoría (ej. Manga larga): ",
                Validador::validarCaracteres, "Use solo letras y espacios.");
        ClasificacionPrenda clasificacion = new ClasificacionPrenda(id, categoria, subcategoria);
        prenda.setClasificacion(clasificacion);
        System.out.println("[CLASIFICACIÓN AUTOMÁTICA]: según la categoría ingresada parece una prenda de tipo "
                + clasificacion.clasificarAutomatico() + ".");

        System.out.print("Ingrese la URL de la foto (.jpg/.jpeg/.png/.webp) o Enter para omitir: ");
        String url = sn.nextLine().trim();
        while (!url.isEmpty() && !Validador.validarUriImagen(url)) {
            System.out.println("[ERROR]: La URL debe terminar en .jpg, .jpeg, .png o .webp y no tener espacios.");
            System.out.print("Ingrese la URL de la foto o Enter para omitir: ");
            url = sn.nextLine().trim();
        }
        if (!url.isEmpty()) prenda.agregar(new FotoPrenda(id, url, false));

        return prenda;
    }

    /* Pide los datos por consola y crea una nueva Actividad */
    public static Actividad formularioGestionarCalendario() {
        System.out.println("\n---  REGISTRO DE ACTIVIDAD ---");

        int id = Integer.parseInt(leerValidado("Ingrese ID de Actividad (Solo números enteros): ",
                Validador::validarEnteroPositivo, "El ID debe ser un entero positivo."));

        String titulo = leerValidado("Ingrese el Título del Evento (Solo letras/espacios): ",
                Validador::validarCaracteres, "Use solo letras y espacios.");
        String fechaHora = leerValidado("Ingrese la Fecha y Hora del Compromiso (dd/MM/yyyy HH:mm o HH:mm): ",
                Validador::validarFechaHora, "Formato inválido. Ejemplo: 25/12/2026 18:30");
        String categoriaStr = leerValidado("Seleccione la Categoría (Oficina/Casual/Deporte): ",
                Validador::validarOcasion, "Elija Oficina, Casual o Deporte.");
        TipoOcasion categoria = TipoOcasion.valueOf(normalizarEnum(categoriaStr));

        return new Actividad(id, titulo, fechaHora, categoria);
    }
}