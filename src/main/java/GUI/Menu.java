package GUI;

import dominio.*;
import java.util.Scanner;

public class Menu {
    private Scanner sn = new Scanner(System.in);

    private Usuario usuarioActual = new Usuario(1, "Demo", "demo@uce.edu.ec", "123");
    private Clima climaActual = new Clima();
    private Actividad actividadActual = new Actividad();
    private GestorOutfit gestor;

    public Menu() {
        // El armario pertenece al perfil del usuario (composición Perfil - Armario)
        usuarioActual.setPerfil(new PerfilUsuario(1, "Casual", "M", "Quito"));
        gestor = new GestorOutfit(usuarioActual);
        usuarioActual.agregarClima(climaActual);
        gestor.agregarClima(climaActual);
    }

    public void mostrarMenuPrincipal() {
        int opcion;
        do {
            System.out.println("        ASISTENTE INTELIGENTE DE OUTFITS SEMANALES      ");
            System.out.println("               MENÚ PRINCIPAL - NIVEL 0                \n");

            System.out.println("1. [Módulo H1] Gestionar Cuenta de Usuario");
            System.out.println("2. [Módulo H2] Añadir Pronóstico del Clima");
            System.out.println("3. [Módulo H3] Gestionar Prenda (Armario Virtual)");
            System.out.println("4. [Módulo H4] Gestionar Recomendación Semanal");
            System.out.println("5. [Módulo H5] Gestionar Calendario de Actividades");
            System.out.println("6. Cerrar Sesión y Salir del Programa");
            System.out.print("Seleccione una opción de nivel 0: ");
            opcion = sn.nextInt(); sn.nextLine();

            switch(opcion) {
                case 1:
                    usuarioActual = FormulariosDatos.formularioGestionarCuenta();
                    usuarioActual.agregarClima(climaActual);
                    for (Actividad a : gestor.getActividades()) usuarioActual.agregarActividad(a);
                    gestor.setUsuario(usuarioActual);
                    SubMenu.mostrarSubMenuCuenta(usuarioActual);
                    break;
                case 2: SubMenu.mostrarSubMenuClima(climaActual); break;
                case 3: SubMenu.mostrarSubMenuPrendas(usuarioActual.getPerfil().getArmario()); break;
                case 4: SubMenu.mostrarSubMenuOutfits(gestor, actividadActual); break;
                case 5:
                    actividadActual = FormulariosDatos.formularioGestionarCalendario();
                    usuarioActual.agregarActividad(actividadActual);
                    gestor.agregarActividad(actividadActual);
                    SubMenu.mostrarSubMenuCalendario(actividadActual);
                    break;
                case 6: System.out.println("\n[SISTEMA]: Aplicación cerrada limpiamente."); break;
            }
        } while(opcion != 6);
    }
}