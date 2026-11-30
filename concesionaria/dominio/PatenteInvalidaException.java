package concesionaria.dominio;




/**
 * ESTUDIO TFI - ÍTEMS 6
 * Excepción propia especializada para errores de patente. Hereda de DatoInvalidoException; permite capturar errores específicos antes del general.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.0
 */
public class PatenteInvalidaException extends DatoInvalidoException {


    // ESTUDIO TFI - ÍTEM 11: identificador de versión para compatibilidad de serialización; static pertenece a la clase y final impide reasignación.
    private static final long serialVersionUID = 1L;

    /**
     * Crea una nueva excepción de patente inválida.
     *
     * @param mensaje Detalle del error de formato o duplicidad.
     */

    public PatenteInvalidaException(String mensaje) {

        super(mensaje);
    }
}
