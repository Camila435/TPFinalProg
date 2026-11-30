package concesionaria.dominio;



/**
 * ESTUDIO TFI - ÍTEMS 7
 * Enum: conjunto cerrado de constantes. NUEVO y USADO representan el estado comercial. public permite acceso desde otros paquetes; sin modificador sería acceso de paquete.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.0
 */
public enum Estado {
    /** Unidad sin rodar (0 kilómetros). */

    NUEVO("0 KM"),
    /** Unidad con kilometraje previo registrado. */

    USADO("Usado");


    private final String descripcion;

    /**
     * Construye una constante de estado con su etiqueta legible.
     *
     * @param descripcion Texto descriptivo del estado.
     */

    Estado(String descripcion) {
        this.descripcion = descripcion;
    }


    @Override
    // ESTUDIO TFI - ÍTEM 10: representación textual del objeto; permite mostrar información comprensible en consola.
    public String toString() {

        return descripcion;
    }
}
