package concesionaria.presentacion;


/**
 * ESTUDIO TFI - ÍTEMS 2, 8
 * Capa de presentación: main es el punto de entrada. Coordina la ejecución y navegación del menú.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 3.1
 */
public class Main {

    /**
     * Método principal que inicia el sistema de gestión de la concesionaria.
     *
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    // ESTUDIO TFI - ÍTEM 8: punto de entrada; static permite invocar sin instancia y void indica que no devuelve valor.
    public static void main(String[] args) {
        MenuConsola menu = new MenuConsola();
        menu.cargarInventario();

        int opcion = -1;
        do {
            menu.mostrarMenuPrincipal();
            opcion = menu.leerOpcionPrincipal();

            switch (opcion) {
                case 1:
                    menu.registrarVehiculo();
                    break;
                case 2:
                    menu.gestionarCatalogo();
                    break;
                case 3:
                    menu.listarInventarioCompleto();
                    break;
                case 4:
                    menu.listarPorCategoria();
                    break;
                case 5:
                    menu.listarPorEstado();
                    break;
                case 6:
                    menu.buscarPorPatente();
                    break;
                case 7:
                    menu.venderVehiculo();
                    break;
                case 8:
                    menu.modificarVehiculo();
                    break;
                case 9:
                    menu.enviarATaller();
                    break;
                case 0:
                    menu.guardarYSalir();
                    break;
                default:
                    System.out.println("Opción inválida. Ingrese un número del 0 al 9.");
                    break;
            }
        } while (opcion != 0);
    }
}
