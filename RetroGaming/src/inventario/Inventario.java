package inventario;

import videojuego.Videojuego;
import java.util.ArrayList;
import java.io.*;

public class Inventario implements Serializable {

    private ArrayList<Videojuego> inventarioVideojuegos = new ArrayList<>();

    public void agregarVideojuego(Videojuego juego) {
        inventarioVideojuegos.add(juego);
    }

    public void listarInventario() {

        if (inventarioVideojuegos.isEmpty()) {
            System.out.println("El inventario está vacío.");
        } else {

            for (int i = 0; i < inventarioVideojuegos.size(); i++) {

                inventarioVideojuegos.get(i).mostrarInformacion();
            }
        }
    }

    public void buscarPorPlataforma(String plataforma) {

        boolean encontrado = false;

        for (int i = 0; i < inventarioVideojuegos.size(); i++) {

            if (inventarioVideojuegos.get(i).getPlataforma().equalsIgnoreCase(plataforma)) {

                inventarioVideojuegos.get(i).mostrarInformacion();

                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron juegos para esa plataforma.");
        }
    }

    public void guardarDatos(String nombreArchivo) {

        try {

            ObjectOutputStream archivo = new ObjectOutputStream(new FileOutputStream(nombreArchivo));

            archivo.writeObject(inventarioVideojuegos);

            archivo.close();

            System.out.println("Datos guardados correctamente.");

        } catch (IOException e) {

            System.out.println("Error al guardar datos: " + e.getMessage());
        }
    }

    public void cargarDatos(String nombreArchivo) {

        try {

            ObjectInputStream archivo
                    = new ObjectInputStream(new FileInputStream(nombreArchivo));

            inventarioVideojuegos
                    = (ArrayList<Videojuego>) archivo.readObject();

            archivo.close();

            System.out.println("Datos cargados correctamente.");

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Error al cargar datos: " + e.getMessage());
        }
    }
}
