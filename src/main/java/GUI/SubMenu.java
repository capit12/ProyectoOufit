package GUI;

import dominio.*;
import util.Validador;
import java.util.Scanner;

public class SubMenu {
    private static Scanner sn = new Scanner(System.in);

    /* Lee una opción numérica de forma segura evitando errores si el usuario escribe texto. */
    private static int leerOpcion() {
        try {
            return Integer.parseInt(sn.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /* Imprime en consola una tabla formateada con los datos y detalles específicos de cada prenda */
    public static void mostrarTablaPrendas(Prenda[] prendas) {
        if (prendas == null || prendas.length == 0) {
            System.out.println("[AVISO]: No hay prendas registradas para mostrar.");
            return;
        }

        String linea = "+----+------+------------------+---------------+------------+------------+------------+------------+-------------------------------+";
        System.out.println(linea);
        System.out.printf("| %-2s | %-4s | %-16s | %-13s | %-10s | %-10s | %-10s | %-10s | %-29s |%n",
                "N°", "ID", "Nombre", "Tipo", "Color", "Estado", "Ocasión", "Clima", "Detalle Específico");
        System.out.println(linea);

        int contador = 1;
        for (Prenda p : prendas) {
            if (p == null) continue;

            String tipo;
            String detalle;

            if (p instanceof PrendaSuperior sup) {
                tipo = "Superior";
                detalle = "Manga: " + sup.getTipoManga() + " | Abrigo: " + sup.getNivelAbrigo();
            } else if (p instanceof PrendaInferior inf) {
                tipo = "Inferior";
                detalle = "Corte: " + inf.getCorte() + " | Largo: " + inf.getLargo();
            } else if (p instanceof Calzado cal) {
                tipo = "Calzado";
                detalle = "Suela: " + cal.getTipoSuela() + (cal.isImpermeable() ? " | Impermeable" : " | No imp.");
            } else {
                tipo = "General";
                detalle = (p.getClasificacion() != null) ? p.getClasificacion().toString() : "Sin detalle";
            }

            String estado = p.isDisponibleLimpia() ? "Limpia" : "Sucia";

            System.out.printf("| %-2d | %-4d | %-16s | %-13s | %-10s | %-10s | %-10s | %-10s | %-29s |%n",
                    contador++,
                    p.getIdPrenda(),
                    acortar(p.getNombre(), 16),
                    tipo,
                    acortar(p.getColor(), 10),
                    estado,
                    acortar(String.valueOf(p.getOcasionUso()), 10),
                    acortar(String.valueOf(p.getTipoClimaIdeal()), 10),
                    acortar(detalle, 29));
        }
        System.out.println(linea);
    }

    /* Muestra la cabecera de un outfit y la tabla con las prendas que lo componen */
    public static void mostrarTablaOutfit(Outfit outfit) {
        if (outfit == null) {
            System.out.println("[AVISO]: No hay prendas compatibles para generar un outfit.");
            return;
        }
        System.out.println("\n=== OUTFIT #" + outfit.getIdOutfit()
                + " | Día: " + outfit.getDiaSemana()
                + " (" + outfit.getFechaSugerencia() + ")"
                + " | Ocasión: " + outfit.getOcasionEvento()
                + " | Valoración: " + outfit.getValoracion() + "/5 ===");
        mostrarTablaPrendas(outfit.getPrendas());
    }

    private static String acortar(String texto, int max) {
        if (texto == null) return "";
        return (texto.length() <= max) ? texto : texto.substring(0, max - 2) + "..";
    }

    public static void mostrarSubMenuCuenta(Usuario usuario) {
        if (usuario == null) return;
        int op;
        do {
            System.out.println("\n--> SUBMENÚ CONSOLA NIVEL 1: CUENTA [H1]");
            System.out.println("1.  Registrar Cuenta");
            System.out.println("2.  Actualizar Perfil de Estilo");
            System.out.println("3.  Eliminar Cuenta Permanente");
            System.out.println("4. <-- Regresar al Menú Principal ");
            System.out.print("Seleccione opción: ");
            op = leerOpcion();

            switch (op) {
                case 1:
                    usuario.crearCuenta();
                    break;
                case 2:
                    if (usuario.getPerfil() != null) usuario.getPerfil().actualizarPerfil();
                    else System.out.println("Alerta: Sin perfil adjunto.");
                    break;
                case 3:
                    usuario.eliminarCuenta();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("[ERROR]: Opción no válida. Seleccione del 1 al 4.");
            }
        } while (op != 4);
    }

    public static void mostrarSubMenuClima(Clima clima) {
        if (clima == null) return;
        int op;
        do {
            System.out.println("\n--> SUBMENÚ CONSOLA NIVEL 1: CLIMA [H2]");
            System.out.println("1.  Consultar Pronóstico");
            System.out.println("2.  Registrar Clima Manualmente");
            System.out.println("3.  Ver Clima Registrado");
            System.out.println("4. <-- Regresar al Menú Principal ");
            System.out.print("Seleccione opción: ");
            op = leerOpcion();

            switch (op) {
                case 1:
                    clima.consultarPronostico();
                    break;
                case 2:
                    FormulariosDatos.formularioGestionarClima(clima);
                    break;
                case 3:
                    System.out.println(clima.obtenerClimaRegistrado());
                    break;
                case 4:
                    break;
                default:
                    System.out.println("[ERROR]: Opción no válida. Seleccione del 1 al 4.");
            }
        } while (op != 4);
    }

    public static void mostrarSubMenuPrendas(Armario miArmario) {
        if (miArmario == null) return;
        int op;
        do {
            System.out.println("\n--> SUBMENÚ CONSOLA NIVEL 1: PRENDAS [H3]");
            System.out.println("1. Registrar y Clasificar Prenda");
            System.out.println("2. Ver Catálogo del Armario Virtual");
            System.out.println("3. Modificar Disponibilidad");
            System.out.println("4. Eliminar Prenda");
            System.out.println("5. Buscar Prenda por Patrón (regex)");
            System.out.println("6. Analizar prendas faltantes");
            System.out.println("7. <-- Regresar al Menú Principal ");
            System.out.print("Seleccione opción: ");
            op = leerOpcion();

            switch (op) {
                case 1:
                    Prenda nuevaPrenda = FormulariosDatos.formularioGestionarPrenda();
                    miArmario.agregar(nuevaPrenda);
                    nuevaPrenda.crearPrenda();
                    break;
                case 2:
                    System.out.println("\n--- ARMARIO: " + miArmario.getNombreArmario().toUpperCase()
                            + " (Total: " + miArmario.getTotalPrendas() + ") ---");
                    mostrarTablaPrendas(miArmario.listar());
                    break;
                case 3:
                    if (miArmario.estaVacio()) {
                        System.out.println("Sin elementos.");
                        break;
                    }
                    mostrarTablaPrendas(miArmario.listar());
                    System.out.print("Ingrese el ID de la prenda: ");
                    String idTxt = sn.nextLine().trim();
                    Prenda p = Validador.validarEnteroPositivo(idTxt) ? miArmario.buscarPrendaPorId(Integer.parseInt(idTxt)) : null;
                    if (p == null) {
                        System.out.println("[ERROR]: No existe una prenda con ese ID.");
                    } else {
                        p.cambiarDisponibilidad(!p.isDisponibleLimpia());
                    }
                    break;
                case 4:
                    if (!miArmario.estaVacio()) miArmario.eliminar(0).eliminarPrenda();
                    else System.out.println("Sin elementos.");
                    break;
                case 5:
                    System.out.print("Ingrese el patrón a buscar en nombre o color (ej. ^ca.* o azul|negro): ");
                    String patron = sn.nextLine().trim();
                    if (!Validador.esRegexValido(patron)) {
                        System.out.println("[ERROR]: Expresión regular inválida.");
                        break;
                    }
                    Prenda[] encontradas = miArmario.buscarPrendasPorPatron(patron);
                    System.out.println("Coincidencias: " + encontradas.length);
                    mostrarTablaPrendas(encontradas);
                    break;
                case 6:
                    System.out.println(miArmario.analizarFaltantes());
                    break;
                case 7:
                    break;
                default:
                    System.out.println("[ERROR]: Opción no válida. Seleccione del 1 al 7.");
            }
        } while (op != 7);
    }

    public static void mostrarSubMenuOutfits(GestorOutfit gestor, Actividad actividad) {
        if (gestor == null) return;
        int op;
        do {
            System.out.println("\n--> SUBMENÚ CONSOLA NIVEL 1: OUTFITS [H4]");
            System.out.println("1. Generar Sugerencia");
            System.out.println("2. Modificar Sugerencia");
            System.out.println("3. Valorar Planificación");
            System.out.println("4. Ver prendas filtradas por clima");
            System.out.println("5. <-- Regresar al Menú Principal ");
            System.out.print("Seleccione opción: ");
            op = leerOpcion();

            switch (op) {
                case 1:
                    Outfit generado = gestor.generarOutfit(actividad);
                    mostrarTablaOutfit(generado);
                    break;
                case 2:
                    if (gestor.getUltimoOutfit() == null) {
                        System.out.println("[ERROR]: Primero genere una sugerencia.");
                        break;
                    }
                    Armario armario = (gestor.getUsuario() != null && gestor.getUsuario().getPerfil() != null)
                            ? gestor.getUsuario().getPerfil().getArmario()
                            : null;
                    if (armario != null) {
                        mostrarTablaPrendas(armario.listar());
                    }
                    System.out.print("Ingrese el ID de la prenda nueva del armario: ");
                    String idTxt = sn.nextLine().trim();
                    Prenda nueva = (armario != null && Validador.validarEnteroPositivo(idTxt))
                            ? armario.buscarPrendaPorId(Integer.parseInt(idTxt))
                            : null;
                    if (nueva == null) {
                        System.out.println("[ERROR]: No existe una prenda con ese ID.");
                    } else {
                        gestor.modificarSugerencia(nueva);
                        mostrarTablaOutfit(gestor.getUltimoOutfit());
                    }
                    break;
                case 3:
                    if (gestor.getUltimoOutfit() == null) {
                        System.out.println("[ERROR]: Primero genere una sugerencia.");
                        break;
                    }
                    System.out.print("Ingrese valoración (1-5): ");
                    String ptsTxt = sn.nextLine().trim();
                    if (Validador.validarValoracion(ptsTxt)) {
                        gestor.getUltimoOutfit().valorarOutfit(Integer.parseInt(ptsTxt));
                    } else {
                        System.out.println("[ERROR]: La valoración debe ser un entero entre 1 y 5.");
                    }
                    break;
                case 4:
                    System.out.println("\n--- PRENDAS APTAS PARA CLIMA " + gestor.getCriterioClima()
                            + " (" + gestor.getTipoDeClima() + ") ---");
                    mostrarTablaPrendas(gestor.prendasPorClima());
                    break;
                case 5:
                    break;
                default:
                    System.out.println("[ERROR]: Opción no válida. Seleccione del 1 al 5.");
            }
        } while (op != 5);
    }

    public static void mostrarSubMenuCalendario(Actividad actividad) {
        if (actividad == null) return;
        int op;
        do {
            System.out.println("\n--> SUBMENÚ CONSOLA NIVEL 1: CALENDARIO [H5]");
            System.out.println("1.  Sincronizar Actividad");
            System.out.println("2.  Modificar Compromiso");
            System.out.println("3.  Eliminar Actividad");
            System.out.println("4. <-- Regresar al Menú Principal ");
            System.out.print("Seleccione opción: ");
            op = leerOpcion();

            switch (op) {
                case 1:
                    actividad.registrarActividad();
                    break;
                case 2:
                    actividad.modificarActividad();
                    break;
                case 3:
                    actividad.eliminarActividad();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("[ERROR]: Opción no válida. Seleccione del 1 al 4.");
            }
        } while (op != 4);
    }
}