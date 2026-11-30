package concesionaria.dominio;



/**
 * ESTUDIO TFI - ÍTEMS 5
 * Interfaz de comportamiento: contrato que exige calcularPrecioFinal(). Vehiculo acepta el contrato con implements y las subclases concretas lo cumplen.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.0
 */
public interface Vendible {

    /**
     * Calcula el precio final de venta aplicando impuestos, aranceles y recargos
     * correspondientes según el tipo y estado del vehículo.
     *
     * @return Precio final en moneda local/divisa configurada.
     */

    double calcularPrecioFinal();
}
