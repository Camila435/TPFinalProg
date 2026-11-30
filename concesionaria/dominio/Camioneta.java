package concesionaria.dominio;




/**
 * ESTUDIO TFI - ÍTEMS 1, 3, 4, 5, 6, 7, 9, 10
 * Entidad concreta JavaBean: representa carga y tracción 4x4. Hereda de Vehiculo; valida carga positiva y calcula su precio según estado y tracción. No es una clase genérica.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.2
 */
public class Camioneta extends Vehiculo {


    // ESTUDIO TFI - ÍTEM 11: identificador de versión para compatibilidad de serialización; static pertenece a la clase y final impide reasignación.
    private static final long serialVersionUID = 1L;





    private TipoCarroceria tipoCarroceria;
    private String carroceriaPersonalizada;
    // ESTUDIO TFI - ÍTEMS 3 Y 9: private encapsula el atributo. Wrapper representa un primitivo como objeto y permite null.
    private Double capacidadCargaKg;
    // ESTUDIO TFI - ÍTEMS 3 Y 9: private encapsula el atributo. Wrapper representa un primitivo como objeto y permite null.
    private Boolean traccion4x4;






    public Camioneta() {
        super();
    }


    public Camioneta(String marca, String modelo, Integer anio, String patente, String color,
                     Integer kilometraje, Double precioBase, TipoCarroceria tipoCarroceria,
                     Double capacidadCargaKg, Boolean traccion4x4) throws DatoInvalidoException {

        super(marca, modelo, anio, patente, color, kilometraje, precioBase);

        setTipoCarroceria(tipoCarroceria);
        setCapacidadCargaKg(capacidadCargaKg);
        setTraccion4x4(traccion4x4);
    }


    public Camioneta(String marca, String modelo, Integer anio, String patente, String color,
                     Integer kilometraje, Double precioBase, String carroceriaPersonalizada,
                     Double capacidadCargaKg, Boolean traccion4x4) throws DatoInvalidoException {
        super(marca, modelo, anio, patente, color, kilometraje, precioBase);
        setCarroceriaPersonalizada(carroceriaPersonalizada);
        setCapacidadCargaKg(capacidadCargaKg);
        setTraccion4x4(traccion4x4);
    }






    @Override
    // ESTUDIO TFI - ÍTEM 4: método de identificación del tipo; cada subclase concreta devuelve su propia constante del enum.
    public TipoVehiculo getTipo() {
        return TipoVehiculo.CAMIONETA;
    }


    @Override
    // ESTUDIO TFI - ÍTEM 4: comportamiento común especializado por cada subclase.
    public String getCarroceria() {
        if (carroceriaPersonalizada != null && !carroceriaPersonalizada.trim().isEmpty()) {
            return carroceriaPersonalizada.trim();
        }
        return tipoCarroceria != null ? tipoCarroceria.toString() : "Sin especificar";
    }



    @Override
    // ESTUDIO TFI - ÍTEMS 4 Y 5: sobreescritura polimórfica del contrato Vendible. Cada tipo calcula el precio con sus propias reglas.
    public double calcularPrecioFinal() {
        double factor = esNuevo() ? 1.15 : 1.08;

        if (Boolean.TRUE.equals(traccion4x4)) {
            factor += 0.05;
        }
        return getPrecioBase() * factor;
    }





    public TipoCarroceria getTipoCarroceria() {
        return tipoCarroceria;
    }

    public void setTipoCarroceria(TipoCarroceria tipoCarroceria) throws DatoInvalidoException {
        if (tipoCarroceria == null) {
            throw new DatoInvalidoException("Debe seleccionar un tipo de carrocería.");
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

    public Double getCapacidadCargaKg() {
        return capacidadCargaKg;
    }


    public void setCapacidadCargaKg(Double capacidadCargaKg) throws DatoInvalidoException {
        if (capacidadCargaKg == null || capacidadCargaKg <= 0) {
            throw new DatoInvalidoException("La capacidad de carga debe ser mayor a 0 kg.");
        }
        this.capacidadCargaKg = capacidadCargaKg;
    }

    public Boolean getTraccion4x4() {
        return traccion4x4;
    }


    public void setTraccion4x4(Boolean traccion4x4) {
        this.traccion4x4 = traccion4x4 != null ? traccion4x4 : false;
    }



    @Override
    // ESTUDIO TFI - ÍTEM 10: representación textual del objeto; permite mostrar información comprensible en consola.
    public String toString() {
        long precioFinal = Math.round(calcularPrecioFinal());
        String texto4x4 = Boolean.TRUE.equals(traccion4x4) ? "Sí" : "No";
        return super.toString() + " | Carga: " + Math.round(capacidadCargaKg) + " kg | 4x4: " + texto4x4 + " | Precio Final: $" + precioFinal;
    }
}
