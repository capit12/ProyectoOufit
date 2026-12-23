package GUI;

import dominio.*;
import java.util.Scanner;

public class Menu {
    private Scanner sn = new Scanner(System.in);

    private Usuario usuarioActual = new Usuario(1, "Demo", "demo@uce.edu.ec", "1234");
    private Clima climaActual = new Clima();
    private Actividad actividadActual = new Actividad();
    private GestorOutfit gestor;

    public Menu() {
        // El armario pertenece al perfil del usuario (composición Perfil - Armario)
        usuarioActual.setPerfil(new PerfilUsuario(1, "Casual", Talla.M));
        gestor = new GestorOutfit(usuarioActual);
        usuarioActual.agregarClima(climaActual);
        gestor.agregarClima(climaActual);

        // Prenda inicial con ID 0 para no alterar el resto del proyecto
        Armario armario = usuarioActual.getPerfil().getArmario();
        Prenda camisaDemo = new PrendaSuperior(
                0,
                "Camisa Blanca",
                "Blanco",
                true,
                TipoOcasion.CASUAL,
                SensacionTermica.TEMPLADO,
                "Larga",
                NivelAbrigo.LIGERO
        );
        armario.agregar(camisaDemo);
    }

    public void mostrarMenuPrincipal() {
        int opcion = -1;
        do {
            System.out.println("\n        ASISTENTE INTELIGENTE DE OUTFITS SEMANALES      ");
            System.out.println("               MENÚ PRINCIPAL                 \n");

            System.out.println("1. [H1] Gestionar Cuenta de Usuario");
            System.out.println("2. [H2] Añadir Pronóstico del Clima");
            System.out.println("3. [H3] Gestionar Prenda (Armario Virtual)");
            System.out.println("4. [H4] Gestionar Recomendación Semanal");
            System.out.println("5. [H5] Gestionar Calendario de Actividades");
            System.out.println("6. Cerrar Sesión y Salir del Programa");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(sn.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[ERROR]: Ingrese un número válido del 1 al 6.");
                opcion = -1;
                continue;
            }

            switch (opcion) {
                case 1:
                    usuarioActual = FormulariosDatos.formularioGestionarCuenta();
                    usuarioActual.agregarClima(climaActual);
                    for (Actividad a : gestor.getActividades())
                        usuarioActual.agregarActividad(a);
                    gestor.setUsuario(usuarioActual);
                    SubMenu.mostrarSubMenuCuenta(usuarioActual);
                    break;
                case 2:
                    SubMenu.mostrarSubMenuClima(climaActual);
                    if (climaActual.getSensacionTermica() != null) {
                        gestor.setCriterioClima(climaActual.getSensacionTermica());
                    }
                    break;
                case 3:
                    if (usuarioActual.getPerfil() != null && usuarioActual.getPerfil().getArmario() != null) {
                        SubMenu.mostrarSubMenuPrendas(usuarioActual.getPerfil().getArmario());
                    }
                    break;
                case 4:
                    SubMenu.mostrarSubMenuOutfits(gestor, actividadActual);
                    break;
                case 5:
                    actividadActual = FormulariosDatos.formularioGestionarCalendario();
                    usuarioActual.agregarActividad(actividadActual);
                    gestor.agregarActividad(actividadActual);
                    SubMenu.mostrarSubMenuCalendario(actividadActual);
                    break;
                case 6:
                    System.out.println("\n[SISTEMA]: Aplicación cerrada limpiamente.");
                    break;
                default:
                    System.out.println("[ERROR]: Opción no válida. Seleccione del 1 al 6.");
            }
        } while (opcion != 6);
    }
}