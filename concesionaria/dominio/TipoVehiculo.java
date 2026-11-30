package concesionaria.dominio;



/**
 * ESTUDIO TFI - ÍTEMS 7
 * Enum: categorías AUTOMOVIL, CAMIONETA y MOTOCICLETA. Evita representar categorías con textos arbitrarios.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.0
 */
public enum TipoVehiculo {
    /** Vehículo de pasajeros estándar de 3 a 5 puertas. */

    AUTOMOVIL("Automóvil"),
    /** Vehículo utilitario, todoterreno o de carga ligera. */

    CAMIONETA("Camioneta"),
    /** Vehículo motorizado de dos ruedas. */

    MOTOCICLETA("Motocicleta");


    private final String descripcion;

    /**
     * Construye un tipo de vehículo con su descripción.
     *
     * @param descripcion Nombre legible de la categoría.
     */

    TipoVehiculo(String descripcion) {
        this.descripcion = descripcion;
    }


    @Override
    // ESTUDIO TFI - ÍTEM 10: representación textual del objeto; permite mostrar información comprensible en consola.
    public String toString() {

        return descripcion;
    }
}
