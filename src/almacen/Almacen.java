package almacen;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;

/**
 * Almacén que guarda sus productos en una LinkedList, los ordena y los busca con búsqueda binaria.
 */
public class Almacen {
    /** Orden alfabético, sin distinguir mayúsculas ni acentos de captura. */
    public static final Comparator<Producto> POR_NOMBRE =
            Comparator.comparing(Producto::getNombre, String.CASE_INSENSITIVE_ORDER);

    private final LinkedList<Producto> listaProductos = new LinkedList<>();
    private Producto objetoProducto; // último producto agregado o encontrado
    private String ordenActual = "sin ordenar";
    private final boolean eco = System.console() == null || !System.console().isTerminal();
    private final BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));

    // ------------------------------------------------------------------ operaciones

    public boolean agregarProducto(String nombre, double precio) {
        if (nombre == null || nombre.isBlank() || precio < 0) return false;
        for (Producto p : listaProductos)
            if (p.getNombre().equalsIgnoreCase(nombre.trim())) return false; // sin duplicados
        objetoProducto = new Producto(nombre.trim(), precio);
        listaProductos.add(objetoProducto);
        ordenActual = "sin ordenar";
        return true;
    }

    /** Ordena por precio usando el orden natural (Comparable.compareTo). */
    public void ordenarListaProductos() {
        Collections.sort(listaProductos);
        ordenActual = "precio";
    }

    /** Ordena alfabéticamente con un Comparator externo a la clase Producto. */
    public void ordenarListaProductosPorNombre() {
        listaProductos.sort(POR_NOMBRE);
        ordenActual = "nombre";
    }

    public void visualizarListaProductos() {
        if (listaProductos.isEmpty()) {
            System.out.println("  El almacén no tiene productos.");
            return;
        }
        System.out.println("  Orden actual: " + ordenActual);
        System.out.println("  #   Nombre                     Precio");
        int i = 1;
        for (Producto p : listaProductos)
            System.out.printf("  %-3d %s%n", i++, p);
    }

    /** Busca un precio exacto. Primero ordena por precio: la búsqueda binaria lo exige. */
    public Producto buscarProducto(double precio) {
        if (!ordenActual.equals("precio")) ordenarListaProductos();
        Producto[] arreglo = listaProductos.toArray(new Producto[0]);
        int pos = busquedaBinaria(arreglo, new Producto("", precio), 0, arreglo.length - 1,
                Comparator.naturalOrder());
        objetoProducto = pos >= 0 ? arreglo[pos] : null;
        return objetoProducto;
    }

    /** Busca por nombre. Primero ordena alfabéticamente con el mismo Comparator de la búsqueda. */
    public Producto buscarProducto(String nombre) {
        if (!ordenActual.equals("nombre")) ordenarListaProductosPorNombre();
        Producto[] arreglo = listaProductos.toArray(new Producto[0]);
        int pos = busquedaBinaria(arreglo, new Producto(nombre.trim()), 0, arreglo.length - 1, POR_NOMBRE);
        objetoProducto = pos >= 0 ? arreglo[pos] : null;
        return objetoProducto;
    }

    /**
     * Búsqueda binaria recursiva. Compara con el elemento central y descarta la mitad
     * donde no puede estar la clave. Devuelve la posición o -1 si no existe.
     */
    static int busquedaBinaria(Producto[] a, Producto clave, int inicio, int fin, Comparator<Producto> criterio) {
        if (inicio > fin) return -1;
        int medio = inicio + (fin - inicio) / 2;
        int c = criterio.compare(clave, a[medio]);
        if (c == 0) return medio;
        if (c < 0) return busquedaBinaria(a, clave, inicio, medio - 1, criterio);
        return busquedaBinaria(a, clave, medio + 1, fin, criterio);
    }

    public void cargarEjemplo() {
        String[] nombres = {"Teclado mecánico", "Mouse inalámbrico", "Monitor 24\"", "Memoria USB 64 GB",
                "Audífonos", "Disco SSD 1 TB", "Cable HDMI", "Webcam HD"};
        double[] precios = {899.00, 349.50, 2799.00, 189.90, 459.00, 1249.00, 129.00, 649.00};
        for (int i = 0; i < nombres.length; i++) agregarProducto(nombres[i], precios[i]);
    }

    public int cantidad() { return listaProductos.size(); }

    public LinkedList<Producto> getListaProductos() { return listaProductos; }

    // ------------------------------------------------------------------ menú

    public void visualizarMenu() throws IOException {
        String opcion;
        do {
            System.out.println();
            System.out.println("===== ALMACÉN: ORDENAMIENTO Y BÚSQUEDA =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Ordenar por precio (Comparable)");
            System.out.println("3. Ordenar por nombre (Comparator)");
            System.out.println("4. Visualizar lista de productos");
            System.out.println("5. Buscar producto por precio (búsqueda binaria)");
            System.out.println("6. Buscar producto por nombre (búsqueda binaria)");
            System.out.println("7. Cargar productos de ejemplo");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = leer();
            if (opcion == null) return;
            switch (opcion) {
                case "1" -> {
                    System.out.print("Nombre: ");
                    String nombre = leer();
                    Double precio = leerPrecio("Precio: ");
                    if (precio == null) break;
                    System.out.println(agregarProducto(nombre, precio)
                            ? "  Producto agregado." : "  No se agregó: nombre vacío o repetido.");
                }
                case "2" -> { ordenarListaProductos(); System.out.println("  Lista ordenada por precio."); visualizarListaProductos(); }
                case "3" -> { ordenarListaProductosPorNombre(); System.out.println("  Lista ordenada por nombre."); visualizarListaProductos(); }
                case "4" -> visualizarListaProductos();
                case "5" -> {
                    Double precio = leerPrecio("Precio a buscar: ");
                    if (precio == null) break;
                    Producto p = buscarProducto(precio);
                    System.out.println(p != null ? "  Encontrado: " + p : "  No hay ningún producto con ese precio.");
                }
                case "6" -> {
                    System.out.print("Nombre a buscar: ");
                    String nombre = leer();
                    Producto p = nombre == null ? null : buscarProducto(nombre);
                    System.out.println(p != null ? "  Encontrado: " + p : "  No existe un producto con ese nombre.");
                }
                case "7" -> { cargarEjemplo(); System.out.println("  Productos de ejemplo cargados: " + cantidad()); }
                case "0" -> System.out.println("Hasta luego.");
                default -> System.out.println("  Opción no válida.");
            }
        } while (!"0".equals(opcion));
    }

    private String leer() throws IOException {
        String s = entrada.readLine();
        if (s != null && eco) System.out.println(s); // muestra lo capturado cuando la entrada viene de un archivo
        return s == null ? null : s.trim();
    }

    private Double leerPrecio(String mensaje) throws IOException {
        System.out.print(mensaje);
        String s = leer();
        try {
            double v = Double.parseDouble(s);
            if (v < 0) throw new NumberFormatException();
            return v;
        } catch (NumberFormatException | NullPointerException e) {
            System.out.println("  Precio no válido.");
            return null;
        }
    }
}
