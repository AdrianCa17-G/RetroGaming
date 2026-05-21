package principal;

import inventario.Inventario;
import videojuego.Videojuego;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        Inventario inventario = new Inventario();

        int opcion;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Agregar videojuego");
            System.out.println("2. Mostrar inventario");
            System.out.println("3. Buscar por plataforma");
            System.out.println("4. Guardar datos");
            System.out.println("5. Cargar datos");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Ingrese el titulo: ");
                    String titulo = leer.nextLine();

                    System.out.print("Ingrese la plataforma: ");
                    String plataforma = leer.nextLine();

                    System.out.print("Ingrese el año de lanzamiento: ");
                    int anio = leer.nextInt();

                    System.out.print("Ingrese el precio: ");
                    double precio = leer.nextDouble();
                    leer.nextLine();

                    Videojuego juego
                            = new Videojuego(titulo, plataforma, anio, precio);

                    inventario.agregarVideojuego(juego);

                    System.out.println("Videojuego agregado correctamente.");
                    break;

                case 2:

                    inventario.listarInventario();
                    break;

                case 3:

                    System.out.print("Ingrese la plataforma a buscar: ");
                    String buscar = leer.nextLine();

                    inventario.buscarPorPlataforma(buscar);
                    break;

                case 4:

                    inventario.guardarDatos("inventario.dat");
                    break;

                case 5:

                    inventario.cargarDatos("inventario.dat");
                    break;

                case 6:

                    System.out.println("Programa finalizado.");
                    break;

                default:

                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 6);

    }
}
