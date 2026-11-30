package concesionaria.dominio;




/**
 * ESTUDIO TFI - ÍTEMS 1, 3, 4, 5, 6, 7, 9, 10
 * Entidad concreta JavaBean: representa cilindrada y estilo de moto. Hereda de Vehiculo y especializa el precio según cilindrada.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.1
 */
public class Motocicleta extends Vehiculo {


    // ESTUDIO TFI - ÍTEM 11: identificador de versión para compatibilidad de serialización; static pertenece a la clase y final impide reasignación.
    private static final long serialVersionUID = 1L;





    // ESTUDIO TFI - ÍTEMS 3 Y 9: private encapsula el atributo. Wrapper representa un primitivo como objeto y permite null.
    private Integer cilindrada;
    private TipoCarroceriaMoto tipoMoto;





    /**
     * Constructor vacío requerido por el estándar JavaBean.
     */
    public Motocicleta() {
        super();
    }

    /**
     * Construye una instancia completa de motocicleta validando sus atributos.
     */
    public Motocicleta(String marca, String modelo, Integer anio, String patente,
                       String color, Integer kilometraje, Double precioBase,
                       Integer cilindrada, TipoCarroceriaMoto tipoMoto) throws DatoInvalidoException {

        super(marca, modelo, anio, patente, color, kilometraje, precioBase);

        setCilindrada(cilindrada);
        setTipoMoto(tipoMoto);
    }





    /**
     * Obtiene la cilindrada del motor en cc.
     *
     * @return Cilindrada.
     */
    public Integer getCilindrada() {
        return cilindrada;
    }

    /**
     * Establece la cilindrada validando el mínimo de 50 cc.
     *
     * @param cilindrada Cilindrada en cc.
     * @throws DatoInvalidoException Si es nula o menor a 50.
     */

    public void setCilindrada(Integer cilindrada) throws DatoInvalidoException {
        if (cilindrada == null || cilindrada.intValue() < 50) {
            throw new DatoInvalidoException("La cilindrada mínima válida es de 50 cc.");
        }
        this.cilindrada = cilindrada;
    }

    /**
     * Obtiene el estilo de la motocicleta.
     *
     * @return Constante de {@link TipoCarroceriaMoto}.
     */
    public TipoCarroceriaMoto getTipoMoto() {
        return tipoMoto;
    }

    /**
     * Establece el estilo de la motocicleta.
     *
     * @param tipoMoto Estilo a asignar.
     * @throws DatoInvalidoException Si es nulo.
     */

    public void setTipoMoto(TipoCarroceriaMoto tipoMoto) throws DatoInvalidoException {
        if (tipoMoto == null) {
            throw new DatoInvalidoException("Debe seleccionar un tipo de motocicleta.");
        }
        this.tipoMoto = tipoMoto;
    }






    @Override
    // ESTUDIO TFI - ÍTEM 4: método de identificación del tipo; cada subclase concreta devuelve su propia constante del enum.
    public TipoVehiculo getTipo() {
        return TipoVehiculo.MOTOCICLETA;
    }


    @Override
    // ESTUDIO TFI - ÍTEM 4: comportamiento común especializado por cada subclase.
    public String getCarroceria() {
        return tipoMoto != null ? tipoMoto.toString() : "Sin definir";
    }



    @Override
    // ESTUDIO TFI - ÍTEMS 4 Y 5: sobreescritura polimórfica del contrato Vendible. Cada tipo calcula el precio con sus propias reglas.
    public double calcularPrecioFinal() {
        double recargo = (cilindrada > 250) ? 1.08 : 1.03;
        return getPrecioBase() * recargo;
    }



    @Override
    // ESTUDIO TFI - ÍTEM 10: representación textual del objeto; permite mostrar información comprensible en consola.
    public String toString() {
        long precioFinal = Math.round(calcularPrecioFinal());
        return super.toString() + " | Cilindrada: " + cilindrada + " cc | Precio Final: $" + precioFinal;
    }
}
