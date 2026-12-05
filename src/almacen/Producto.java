package almacen;

/**
 * Producto del almacén. Su orden natural (Comparable) es por precio, de menor a mayor.
 */
public class Producto implements Comparable<Producto> {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    /** Producto sin precio todavía; se usa como "molde" para buscar por nombre. */
    public Producto(String nombre) {
        this(nombre, 0);
    }

    public double getPrecio() { return precio; }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public void setPrecio(double precio) { this.precio = precio; }

    /** Clave de ordenamiento: el precio. */
    @Override
    public int compareTo(Producto otroProducto) {
        if (this.precio < otroProducto.precio)
            return -1;
        else if (this.precio > otroProducto.precio)
            return 1;
        else
            return 0;
    }

    @Override
    public String toString() {
        return String.format("%-22s $%,10.2f", nombre, precio);
    }
}
