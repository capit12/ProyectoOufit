package GUI;

import dominio.*;
import util.Validador;
import java.util.Scanner;

public class SubMenu {
    private static Scanner sn = new Scanner(System.in);

    /** Lee una opción numérica de forma segura evitando errores si el usuario escribe texto. */
    private static int leerOpcion() {
        try {
            return Integer.parseInt(sn.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void mostrarSubMenuCuenta(Usuario usuario) {
        if (usuario == null) return;
        int op;
        do {
            System.out.println("\n--> SUBMENÚ CONSOLA NIVEL 1: CUENTA [H1]");
            System.out.println("1. [Caso H1.1] Registrar Cuenta");
            System.out.println("2. [Caso H1.2] Actualizar Perfil de Estilo");
            System.out.println("3. [Caso H1.3] Eliminar Cuenta Permanente");
            System.out.println("4. <-- Regresar al Menú Principal (Nivel 0)");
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
            System.out.println("1. [Caso H2.1] Consultar Pronóstico");
            System.out.println("2. [Caso H2.2] Registrar Clima Manualmente");
            System.out.println("3. Ver Clima Registrado");
            System.out.println("4. <-- Regresar al Menú Principal (Nivel 0)");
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
            System.out.println("1. [Caso H3.1] Registrar y Clasificar Prenda");
            System.out.println("2. Ver Catálogo del Armario Virtual");
            System.out.println("3. [Caso H3.2] Modificar Disponibilidad");
            System.out.println("4. [Caso H3.3] Eliminar Prenda");
            System.out.println("5. Buscar Prenda por Patrón (regex)");
            System.out.println("6. Analizar prendas faltantes");
            System.out.println("7. <-- Regresar al Menú Principal (Nivel 0)");
            System.out.print("Seleccione opción: ");
            op = leerOpcion();

            switch (op) {
                case 1:
                    Prenda nuevaPrenda = FormulariosDatos.formularioGestionarPrenda();
                    miArmario.agregarPrenda(nuevaPrenda);
                    nuevaPrenda.crearPrenda();
                    break;
                case 2:
                    System.out.println("\n--- LISTADO DE PRENDAS ---");
                    System.out.println(miArmario.consultarInventario());
                    break;
                case 3:
                    if (miArmario.estaVacio()) {
                        System.out.println("Sin elementos.");
                        break;
                    }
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
                    if (!miArmario.estaVacio()) miArmario.eliminarPrenda(0).eliminarPrenda();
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
                    for (Prenda e : encontradas) {
                        System.out.println("- ID: " + e.getIdPrenda() + " | " + e.getNombre() + " (" + e.getColor() + ")");
                    }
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
            System.out.println("1. [Caso H4.1] Generar Sugerencia");
            System.out.println("2. [Caso H4.2] Modificar Sugerencia");
            System.out.println("3. [Caso H4.3] Valorar Planificación");
            System.out.println("4. Ver prendas filtradas por clima");
            System.out.println("5. <-- Regresar al Menú Principal (Nivel 0)");
            System.out.print("Seleccione opción: ");
            op = leerOpcion();

            switch (op) {
                case 1:
                    Outfit generado = gestor.generarOutfit(actividad);
                    if (generado != null) System.out.println(generado);
                    break;
                case 2:
                    if (gestor.getUltimoOutfit() == null) {
                        System.out.println("[ERROR]: Primero genere una sugerencia.");
                        break;
                    }
                    System.out.print("Ingrese el ID de la prenda nueva del armario: ");
                    String idTxt = sn.nextLine().trim();
                    Armario armario = (gestor.getUsuario() != null && gestor.getUsuario().getPerfil() != null)
                            ? gestor.getUsuario().getPerfil().getArmario()
                            : null;
                    Prenda nueva = (armario != null && Validador.validarEnteroPositivo(idTxt))
                            ? armario.buscarPrendaPorId(Integer.parseInt(idTxt))
                            : null;
                    if (nueva == null) {
                        System.out.println("[ERROR]: No existe una prenda con ese ID.");
                    } else {
                        gestor.modificarSugerencia(nueva);
                        System.out.println(gestor.getUltimoOutfit());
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
                    System.out.println(gestor.filtrarPrendasPorClima());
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
            System.out.println("1. [Caso H5.1] Sincronizar Actividad");
            System.out.println("2. [Caso H5.2] Modificar Compromiso");
            System.out.println("3. [Caso H5.3] Eliminar Actividad");
            System.out.println("4. <-- Regresar al Menú Principal (Nivel 0)");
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