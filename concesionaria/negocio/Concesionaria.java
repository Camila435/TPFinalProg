package concesionaria.negocio;

import concesionaria.dominio.Auto;
import concesionaria.dominio.Camioneta;
import concesionaria.dominio.DatoInvalidoException;
import concesionaria.dominio.Estado;
import concesionaria.dominio.Motocicleta;
import concesionaria.dominio.PatenteInvalidaException;
import concesionaria.dominio.Vehiculo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;




/**
 * ESTUDIO TFI - ÍTEMS 2, 6, 10, 11, 12
 * Capa de negocio: gestiona stock, catálogo y ventas. Map asocia patente única con vehículo; List permite listar y filtrar. Los genéricos establecen tipos en compilación.
 * ÍTEM 13: representar esta entidad y sus relaciones en UML.
 * ÍTEM 14: JavaDoc documenta responsabilidades y contratos.
 * @author Camila Quintero
 * @author Guadalupe Gallardo
 * @version 1.1
 */
public class Concesionaria {






    // ESTUDIO TFI - ÍTEM 10: Map almacena pares clave-valor; las claves son únicas. Los parámetros genéricos fijan los tipos.
    private final Map<String, Vehiculo> inventario;


    // ESTUDIO TFI - ÍTEM 10: Map almacena pares clave-valor; las claves son únicas. Los parámetros genéricos fijan los tipos.
    private final Map<String, List<String>> catalogoMarcas;


    // ESTUDIO TFI - ÍTEMS 3 Y 9: private encapsula el atributo. Wrapper representa un primitivo como objeto y permite null.
    private Double totalRecaudadoVentas;





    /**
     * Inicializa la concesionaria con inventario vacío y catálogo base precargado.
     */
    public Concesionaria() {
        this.inventario = new LinkedHashMap<>();
        this.catalogoMarcas = new LinkedHashMap<>();
        this.totalRecaudadoVentas = 0.0;
        inicializarCatalogoBase();
    }

    /**
     * Precarga marcas y modelos habituales en el catálogo dinámico.
     */
    private void inicializarCatalogoBase() {
        registrarMarcaYModelo("Toyota", "Corolla");
        registrarMarcaYModelo("Toyota", "Hilux");
        registrarMarcaYModelo("Ford", "Focus");
        registrarMarcaYModelo("Ford", "Ranger");
        registrarMarcaYModelo("Volkswagen", "Amarok");
        registrarMarcaYModelo("Honda", "CB 250 Twister");
        registrarMarcaYModelo("Yamaha", "XTZ 125");
    }





    /**
     * Agrega una nueva marca o un nuevo modelo a una marca existente en el catálogo.
     */
    public void registrarMarcaYModelo(String marca, String modelo) {
        if (marca == null || marca.trim().isEmpty()) return;
        String marcaLimpia = capitalizar(marca.trim());


        catalogoMarcas.putIfAbsent(marcaLimpia, new ArrayList<>());

        if (modelo != null && !modelo.trim().isEmpty()) {
            String modeloLimpio = capitalizar(modelo.trim());
            List<String> modelos = catalogoMarcas.get(marcaLimpia);


            boolean yaExiste = false;
            for (String m : modelos) {
                if (m.equalsIgnoreCase(modeloLimpio)) {
                    yaExiste = true;
                    break;
                }
            }
            if (!yaExiste) {
                modelos.add(modeloLimpio);
            }
        }
    }


    public Map<String, List<String>> getCatalogoMarcas() {
        return Collections.unmodifiableMap(catalogoMarcas);
    }


    public List<String> getMarcasDisponibles() {
        return new ArrayList<>(catalogoMarcas.keySet());
    }


    public List<String> getModelosPorMarca(String marca) {
        List<String> modelos = catalogoMarcas.get(marca);
        return modelos != null ? new ArrayList<>(modelos) : new ArrayList<>();
    }


    private String capitalizar(String texto) {
        if (texto.isEmpty()) return texto;
        return texto.substring(0, 1).toUpperCase() + texto.substring(1);
    }





    /**
     * Registra un nuevo vehículo en el inventario verificando que su patente no esté duplicada.
     */
    public void agregarVehiculo(Vehiculo vehiculo) throws DatoInvalidoException {
        if (vehiculo == null) {
            throw new DatoInvalidoException("El vehículo no puede ser nulo.");
        }
        String patenteClave = vehiculo.getPatente();


        if (inventario.containsKey(patenteClave)) {
            throw new PatenteInvalidaException("Ya existe un vehículo registrado con la patente " + patenteClave + ".");
        }

        // ESTUDIO TFI - ÍTEM 10: put asocia la patente con el vehículo; una clave repetida reemplazaría el valor anterior.
        inventario.put(patenteClave, vehiculo);
        registrarMarcaYModelo(vehiculo.getMarca(), vehiculo.getModelo());
    }

    /**
     * Reemplaza el inventario en memoria con una lista cargada desde persistencia binaria.
     */
    public void reemplazarInventario(List<Vehiculo> listaCargada) throws DatoInvalidoException {
        if (listaCargada == null) {
            throw new DatoInvalidoException("La lista de vehículos a cargar no puede ser nula.");
        }
        inventario.clear();
        for (Vehiculo v : listaCargada) {
            agregarVehiculo(v);
        }
    }


    public boolean existePatente(String patente) {
        return inventario.containsKey(Vehiculo.normalizarPatente(patente));
    }


    public Vehiculo buscarPorPatente(String patente) {
        // ESTUDIO TFI - ÍTEM 10: get recupera el vehículo por su patente normalizada.
        return inventario.get(Vehiculo.normalizarPatente(patente));
    }

    /**
     * Concreta la venta de un vehículo, lo elimina del stock y suma su precio final a la recaudación.
     */
    public double venderVehiculo(String patente) throws DatoInvalidoException {
        Vehiculo v = buscarPorPatente(patente);
        if (v == null) {
            throw new PatenteInvalidaException("No se encontró ningún vehículo en stock con la patente: " + patente);
        }


        double precioFinal = v.calcularPrecioFinal();
        inventario.remove(v.getPatente());
        this.totalRecaudadoVentas += precioFinal;
        return precioFinal;
    }

    public Double getTotalRecaudadoVentas() {
        return totalRecaudadoVentas;
    }

    public int cantidadEnStock() {
        return inventario.size();
    }

    public boolean estaVacio() {
        return inventario.isEmpty();
    }






    public List<Vehiculo> getTodos() {
        return new ArrayList<>(inventario.values());
    }

    /**
     * Devuelve el inventario ordenado de forma descendente por año y ascendente por marca.
     */
    public List<Vehiculo> getInventarioOrdenadoPorAnio() {
        // ESTUDIO TFI - ÍTEM 10: List es una interfaz ordenada por índice; ArrayList es una implementación de tamaño dinámico.
        List<Vehiculo> lista = new ArrayList<>(inventario.values());


        lista.sort(Comparator.comparing(Vehiculo::getAnio).reversed()
                .thenComparing(Vehiculo::getMarca));
        return lista;
    }


    public List<Auto> getAutos() {
        // ESTUDIO TFI - ÍTEM 10: List es una interfaz ordenada por índice; ArrayList es una implementación de tamaño dinámico.
        List<Auto> resultado = new ArrayList<>();
        for (Vehiculo v : inventario.values()) {
            if (v instanceof Auto) {
                resultado.add((Auto) v);
            }
        }
        return resultado;
    }


    public List<Camioneta> getCamionetas() {
        // ESTUDIO TFI - ÍTEM 10: List es una interfaz ordenada por índice; ArrayList es una implementación de tamaño dinámico.
        List<Camioneta> resultado = new ArrayList<>();
        for (Vehiculo v : inventario.values()) {
            if (v instanceof Camioneta) {
                resultado.add((Camioneta) v);
            }
        }
        return resultado;
    }


    public List<Motocicleta> getMotos() {
        // ESTUDIO TFI - ÍTEM 10: List es una interfaz ordenada por índice; ArrayList es una implementación de tamaño dinámico.
        List<Motocicleta> resultado = new ArrayList<>();
        for (Vehiculo v : inventario.values()) {
            if (v instanceof Motocicleta) {
                resultado.add((Motocicleta) v);
            }
        }
        return resultado;
    }


    public List<Vehiculo> getPorEstado(Estado estado) {
        // ESTUDIO TFI - ÍTEM 10: List es una interfaz ordenada por índice; ArrayList es una implementación de tamaño dinámico.
        List<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo v : inventario.values()) {
            if (v.getEstado() == estado) {
                resultado.add(v);
            }
        }
        return resultado;
    }
}
