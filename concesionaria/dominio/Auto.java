package concesionaria.dominio;




/**
 * ESTUDIO TFI - ÍTEMS 1, 3, 4, 5, 6, 7, 9, 10
 * Entidad concreta: extends Vehiculo reutiliza atributos y métodos. Encapsula puertas y carrocería; valida entre 2 y 5 puertas. Sobrescribe el tipo y el cálculo de precio. Ejemplo: un auto nuevo aplica factor 1.10.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.2
 */
public class Auto extends Vehiculo {



    // ESTUDIO TFI - ÍTEM 11: identificador de versión para compatibilidad de serialización; static pertenece a la clase y final impide reasignación.
    private static final long serialVersionUID = 1L;






    // ESTUDIO TFI - ÍTEMS 3 Y 9: private encapsula el atributo. Wrapper representa un primitivo como objeto y permite null.
    private Integer cantPuertas;
    private TipoCarroceria tipoCarroceria;
    private String carroceriaPersonalizada;





    /**
     * Constructor vacío requerido por el estándar JavaBean.
     */
    public Auto() {
        super();
    }

    /**
     * Construye una instancia completa de automóvil con una carrocería del catálogo (Enum).
     */
    public Auto(String marca, String modelo, Integer anio, String patente,
                String color, Integer kilometraje, Double precioBase,
                Integer cantPuertas, TipoCarroceria tipoCarroceria) throws DatoInvalidoException {


        super(marca, modelo, anio, patente, color, kilometraje, precioBase);

        setCantPuertas(cantPuertas);
        setTipoCarroceria(tipoCarroceria);
    }

    /**
     * Constructor sobrecargado: permite instanciar un automóvil cuando el operador
     * ingresa manualmente un tipo de carrocería nuevo que no está en el Enum.
     */
    public Auto(String marca, String modelo, Integer anio, String patente,
                String color, Integer kilometraje, Double precioBase,
                Integer cantPuertas, String carroceriaPersonalizada) throws DatoInvalidoException {
        super(marca, modelo, anio, patente, color, kilometraje, precioBase);
        setCantPuertas(cantPuertas);
        setCarroceriaPersonalizada(carroceriaPersonalizada);
    }





    public Integer getCantPuertas() {
        return cantPuertas;
    }



    // ESTUDIO TFI - ÍTEM 6: setter valida el rango 2 a 5; throws declara la excepción y throw la lanza.
    public void setCantPuertas(Integer cantPuertas) throws PuertasInsuficientesException {
        if (cantPuertas == null || cantPuertas < 2 || cantPuertas > 5) {
            throw new PuertasInsuficientesException("Un automóvil debe tener entre 2 y 5 puertas.");
        }
        this.cantPuertas = cantPuertas;
    }

    public TipoCarroceria getTipoCarroceria() {
        return tipoCarroceria;
    }


    public void setTipoCarroceria(TipoCarroceria tipoCarroceria) throws DatoInvalidoException {
        if (tipoCarroceria == null || tipoCarroceria == TipoCarroceria.SUV
                || tipoCarroceria == TipoCarroceria.PICKUP || tipoCarroceria == TipoCarroceria.FURGON) {
            throw new DatoInvalidoException("La carrocería '" + tipoCarroceria + "' no corresponde a un automóvil.");
        }
        this.tipoCarroceria = tipoCarroceria;
        this.carroceriaPersonalizada = null;
    }

    public String getCarroceriaPersonalizada() {
        return carroceriaPersonalizada;
    }

    public void setCarroceriaPersonalizada(String carroceriaPersonalizada) throws DatoInvalidoException {
        if (carroceriaPersonalizada == null || carroceriaPersonalizada.trim().isEmpty()) {
            throw new DatoInvalidoException("La descripción de la carrocería no puede estar vacía.");
        }
        this.carroceriaPersonalizada = carroceriaPersonalizada.trim();
        this.tipoCarroceria = null;
    }






    @Override
    // ESTUDIO TFI - ÍTEM 4: método de identificación del tipo; cada subclase concreta devuelve su propia constante del enum.
    public TipoVehiculo getTipo() {
        return TipoVehiculo.AUTOMOVIL;
    }


    @Override
    // ESTUDIO TFI - ÍTEM 4: comportamiento común especializado por cada subclase.
    public String getCarroceria() {
        if (carroceriaPersonalizada != null && !carroceriaPersonalizada.trim().isEmpty()) {
            return carroceriaPersonalizada.trim();
        }
        return tipoCarroceria != null ? tipoCarroceria.toString() : "Sin definir";
    }



    @Override
    // ESTUDIO TFI - ÍTEMS 4 Y 5: sobreescritura polimórfica del contrato Vendible. Cada tipo calcula el precio con sus propias reglas.
    public double calcularPrecioFinal() {
        double recargo = esNuevo() ? 1.10 : 1.04;
        return getPrecioBase() * recargo;
    }



    @Override

    // ESTUDIO TFI - ÍTEM 10: representación textual del objeto; permite mostrar información comprensible en consola.
    public String toString() {
        long precioFinal = Math.round(calcularPrecioFinal());
        return super.toString() + " | Puertas: " + cantPuertas + " | Precio Final: $" + precioFinal;
    }
}
