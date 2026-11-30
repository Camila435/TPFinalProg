package concesionaria.dominio;



/**
 * ESTUDIO TFI - ÍTEMS 7
 * Enum: conjunto cerrado de carrocerías; los métodos paraAutos y paraCamionetas separan opciones según categoría.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.0
 */
public enum TipoCarroceria {

    SEDAN("Sedán"),
    HATCHBACK("Hatchback"),
    COUPE("Coupé"),
    FAMILIAR("Familiar"),
    SUV("SUV"),
    PICKUP("Pick-up"),
    FURGON("Furgón");


    private final String descripcion;

    /**
     * Construye un tipo de carrocería con su descripción.
     *
     * @param descripcion Nombre de la carrocería.
     */

    TipoCarroceria(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Devuelve las carrocerías válidas exclusivamente para automóviles.
     *
     * @return Arreglo de carrocerías aplicables a {@link Auto}.
     */

    public static TipoCarroceria[] paraAutos() {
        return new TipoCarroceria[] { SEDAN, HATCHBACK, COUPE, FAMILIAR };
    }

    /**
     * Devuelve las carrocerías válidas exclusivamente para camionetas.
     *
     * @return Arreglo de carrocerías aplicables a {@link Camioneta}.
     */

    public static TipoCarroceria[] paraCamionetas() {
        return new TipoCarroceria[] { SUV, PICKUP, FURGON };
    }


    @Override
    // ESTUDIO TFI - ÍTEM 10: representación textual del objeto; permite mostrar información comprensible en consola.
    public String toString() {

        return descripcion;
    }
}
