package almacen;

/** Pruebas sin dependencias: java -cp out almacen.PruebasAlmacen */
public class PruebasAlmacen {
    static int fallas = 0;

    static void check(String nombre, boolean ok) {
        System.out.println((ok ? "  OK    " : "  FALLA ") + nombre);
        if (!ok) fallas++;
    }

    public static void main(String[] args) {
        Almacen a = new Almacen();
        a.cargarEjemplo();
        check("carga 8 productos", a.cantidad() == 8);
        check("rechaza nombre repetido", !a.agregarProducto("cable hdmi", 10));
        check("rechaza precio negativo", !a.agregarProducto("Otro", -1));

        a.ordenarListaProductos();
        boolean asc = true;
        Producto prev = null;
        for (Producto p : a.getListaProductos()) { if (prev != null && prev.getPrecio() > p.getPrecio()) asc = false; prev = p; }
        check("ordena por precio ascendente", asc);
        check("el más barato queda primero", a.getListaProductos().getFirst().getNombre().equals("Cable HDMI"));

        a.ordenarListaProductosPorNombre();
        check("ordena por nombre", a.getListaProductos().getFirst().getNombre().equals("Audífonos")
                && a.getListaProductos().getLast().getNombre().equals("Webcam HD"));

        check("busca precio existente", a.buscarProducto(1249.00) != null && a.buscarProducto(1249.00).getNombre().equals("Disco SSD 1 TB"));
        check("busca precio inexistente", a.buscarProducto(1000.00) == null);
        check("busca nombre sin importar mayúsculas", a.buscarProducto("monitor 24\"") != null);
        check("busca nombre inexistente", a.buscarProducto("Impresora") == null);
        check("busca el primero y el último", a.buscarProducto(129.00) != null && a.buscarProducto(2799.00) != null);
        check("lista vacía no falla", new Almacen().buscarProducto(5.0) == null);

        System.out.println(fallas == 0 ? "Todas las pruebas pasaron." : fallas + " pruebas fallaron.");
        if (fallas > 0) System.exit(1);
    }
}
