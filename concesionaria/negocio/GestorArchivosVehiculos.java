package concesionaria.negocio;

import concesionaria.dominio.Vehiculo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;


/**
 * ESTUDIO TFI - ÍTEMS 3, 6, 11, 12
 * POJO de persistencia: serializa y deserializa el inventario binario. Stream es un flujo de datos. No necesita implementar Serializable porque guarda vehículos, no su propio estado.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.1
 */
public class GestorArchivosVehiculos {





    /**
     * Serializa y guarda una lista de vehículos en un archivo binario.
     *
     * @param rutaArchivo Ruta o nombre del archivo en disco (ej. "inventario_maestro.dat").
     * @param vehiculos   Lista de vehículos a persistir.
     * @throws IOException Si ocurre un error de entrada/salida al escribir en disco.
     */
    public void guardarVehiculos(String rutaArchivo, List<Vehiculo> vehiculos) throws IOException {


        // ESTUDIO TFI - ÍTEM 11: flujo de salida declarado antes de try para poder cerrarlo en finally.
        ObjectOutputStream out = null;
        try {

            File archivo = new File(rutaArchivo);
            if (!archivo.exists()) {
                archivo.createNewFile();
            }




            // ESTUDIO TFI - ÍTEM 11: FileOutputStream escribe bytes en el archivo; ObjectOutputStream serializa objetos.
            out = new ObjectOutputStream(new FileOutputStream(archivo));



            // ESTUDIO TFI - ÍTEM 11: convierte el estado de la lista y sus objetos serializables en bytes.
            out.writeObject(new ArrayList<>(vehiculos));
            // ESTUDIO TFI - ÍTEM 11: envía datos pendientes del flujo; no garantiza por sí solo escritura física inmediata.
            out.flush();
        } finally {


            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar ObjectOutputStream: " + e.getMessage());
                }
            }
        }
    }





    /**
     * Lee y deserializa la lista de vehículos almacenada en un archivo binario.
     *
     * @param rutaArchivo Ruta o nombre del archivo en disco a leer.
     * @return Lista de vehículos recuperada (o lista vacía si el archivo es nuevo).
     * @throws IOException            Si ocurre un error al leer el archivo.
     * @throws ClassNotFoundException Si no se encuentra la clase de los objetos serializados.
     */
    @SuppressWarnings("unchecked")
    public List<Vehiculo> leerVehiculos(String rutaArchivo) throws IOException, ClassNotFoundException {

        ObjectInputStream in = null;
        try {

            File archivo = new File(rutaArchivo);
            if (!archivo.exists()) {
                archivo.createNewFile();
                return new ArrayList<>();
            }

            if (archivo.length() == 0) {
                return new ArrayList<>();
            }


            // ESTUDIO TFI - ÍTEM 11: FileInputStream lee bytes; ObjectInputStream reconstruye objetos.
            in = new ObjectInputStream(new FileInputStream(archivo));
            // ESTUDIO TFI - ÍTEM 11: deserialización, reconstrucción del objeto desde los bytes almacenados.
            Object leido = in.readObject();


            // ESTUDIO TFI - ÍTEM 12: ? es comodín de tipo desconocido. instanceof verifica que sea una lista, no el tipo de cada elemento.
            if (leido instanceof List<?>) {
                // ESTUDIO TFI - ÍTEM 12: casting explícito no verificado de la lista recuperada.
                return (List<Vehiculo>) leido;
            }
            return new ArrayList<>();
        } finally {

            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar ObjectInputStream: " + e.getMessage());
                }
            }
        }
    }
}
