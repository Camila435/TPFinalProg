package concesionaria.negocio;

import concesionaria.dominio.Vehiculo;
import java.util.ArrayList;
import java.util.List;







/**
 * ESTUDIO TFI - ÍTEMS 3, 10, 12
 * POJO genérico acotado: T representa un tipo; extends Vehiculo admite Vehiculo y sus subclases. Ejemplo: TallerGeneral<Auto> acepta autos; TallerGeneral<String> no compila. Reutiliza lavado y mantenimiento.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.2
 */
public class TallerGeneral<T extends Vehiculo> {





    // ESTUDIO TFI - ÍTEM 12: lista parametrizada con T; conserva el tipo elegido al instanciar el taller.
    private List<T> historialAtendidos;




    public TallerGeneral() {

        this.historialAtendidos = new ArrayList<>();
    }





    /**
     * Procesa un vehículo en el taller: siempre lo lava, y si es usado
     * ({@code !vehiculo.esNuevo()}), le realiza mantenimiento mecánico.
     */
    // ESTUDIO TFI - ÍTEM 12: recibe el tipo T acotado a Vehiculo; puede llamar a sus métodos. Lava siempre y mantiene si es usado.
    public void procesarVehiculo(T vehiculo) {

        if (vehiculo == null) {
            System.out.println("Error: No se ingresó ningún vehículo al taller.");
            return;
        }


        System.out.println("\n--- Ingreso a Taller General: " + vehiculo.getPatente() + " ---");


        lavarVehiculo(vehiculo);



        if (!vehiculo.esNuevo()) {
            realizarMantenimiento(vehiculo);
        } else {
            System.out.println("Estado 0 KM: No requiere mantenimiento mecánico.");
        }


        historialAtendidos.add(vehiculo);
    }







    private void lavarVehiculo(T vehiculo) {
        System.out.println("Lavado completo realizado para " + vehiculo.getMarca() + " "
                + vehiculo.getModelo() + " [" + vehiculo.getPatente() + "].");
    }

    private void realizarMantenimiento(T vehiculo) {

        double costoMantenimiento = 25000.0 + (vehiculo.getKilometraje() * 1.5);
        System.out.printf("Vehículo USADO (%d km): Mantenimiento realizado. Costo: $%.2f%n",
                vehiculo.getKilometraje(), costoMantenimiento);
    }




    public List<T> getHistorialAtendidos() {
        return historialAtendidos;
    }
}
