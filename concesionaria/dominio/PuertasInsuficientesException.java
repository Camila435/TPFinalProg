package concesionaria.dominio;




/**
 * ESTUDIO TFI - ÍTEMS 6
 * Excepción propia para cantidad de puertas inválida. Ejemplo: ingresar 8 puertas provoca el error; Auto admite 2 a 5.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.0
 */
public class PuertasInsuficientesException extends DatoInvalidoException {


    // ESTUDIO TFI - ÍTEM 11: identificador de versión para compatibilidad de serialización; static pertenece a la clase y final impide reasignación.
    private static final long serialVersionUID = 1L;

    /**
     * Crea una nueva excepción por cantidad de puertas inválida.
     *
     * @param mensaje Descripción del error de validación.
     */

    public PuertasInsuficientesException(String mensaje) {

        super(mensaje);
    }
}
