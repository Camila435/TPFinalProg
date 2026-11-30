package concesionaria.dominio;




/**
 * ESTUDIO TFI - ÍTEMS 6
 * Excepción propia verificada: extends Exception obliga a capturar o declarar el error. super(mensaje) entrega el mensaje a la clase padre.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.0
 */
public class DatoInvalidoException extends Exception {


    // ESTUDIO TFI - ÍTEM 11: identificador de versión para compatibilidad de serialización; static pertenece a la clase y final impide reasignación.
    private static final long serialVersionUID = 1L;

    /**
     * Crea una nueva excepción con el detalle del error de validación.
     *
     * @param mensaje Descripción del dato inválido.
     */

    public DatoInvalidoException(String mensaje) {

        super(mensaje);
    }
}
