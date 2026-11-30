package concesionaria.dominio;



/**
 * ESTUDIO TFI - ÍTEMS 7
 * Enum: conjunto cerrado de estilos de motocicleta, como ENDURO y NAKED.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.0
 */
public enum TipoCarroceriaMoto {

    ENDURO("Enduro"),
    SCOOTER("Scooter"),
    STREET("Street"),
    CHOPPER("Chopper"),
    NAKED("Naked");


    private final String descripcion;

    /**
     * Construye un estilo de motocicleta con su descripción.
     *
     * @param descripcion Nombre legible del estilo.
     */

    TipoCarroceriaMoto(String descripcion) {
        this.descripcion = descripcion;
    }


    @Override
    // ESTUDIO TFI - ÍTEM 10: representación textual del objeto; permite mostrar información comprensible en consola.
    public String toString() {

        return descripcion;
    }
}
