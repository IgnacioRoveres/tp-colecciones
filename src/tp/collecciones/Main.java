import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Inventario inventario = new Inventario();

        // 1) Crear al menos cinco productos con diferentes categorías y agregarlos
        inventario.agregarProducto(new Producto("P001", "Leche",     1200.00, 50,  CategoriaProducto.ALIMENTOS));
        inventario.agregarProducto(new Producto("P002", "Televisor", 250000.0, 8,   CategoriaProducto.ELECTRONICA));
        inventario.agregarProducto(new Producto("P003", "Remera",    8500.00,  120, CategoriaProducto.ROPA));
        inventario.agregarProducto(new Producto("P004", "Tostadora", 35000.00, 15,  CategoriaProducto.HOGAR));
        inventario.agregarProducto(new Producto("P005", "Fideos",    900.00,   200, CategoriaProducto.ALIMENTOS));

        // 2) Listar todos los productos mostrando su información y categoría
        System.out.println("\n== LISTADO INICIAL ==");
        inventario.listarProductos();

        // 3) Buscar un producto por ID y mostrar su información
        System.out.println("\n== BUSCAR POR ID (P003) ==");
        Producto buscado = inventario.buscarProductoPorId("P003");
        if (buscado != null) buscado.mostrarInfo(); else System.out.println("No encontrado.");

        // 4) Filtrar y mostrar productos que pertenezcan a una categoría específica
        System.out.println("\n== FILTRAR POR CATEGORÍA: ALIMENTOS ==");
        ArrayList<Producto> alimentos = inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);
        for (Producto p : alimentos) p.mostrarInfo();

        // 5) Eliminar un producto por su ID y listar los productos restantes
        System.out.println("\n== ELIMINAR POR ID (P002) ==");
        boolean elimino = inventario.eliminarProducto("P002");
        System.out.println(elimino ? "Eliminado correctamente." : "No se encontró el producto.");
        System.out.println("\n== LISTADO LUEGO DE ELIMINAR P002 ==");
        inventario.listarProductos();

        // 6) Actualizar el stock de un producto existente
        System.out.println("\n== ACTUALIZAR STOCK (P003 -> 90) ==");
        boolean actualizo = inventario.actualizarStock("P003", 90);
        System.out.println(actualizo ? "Stock actualizado." : "No se pudo actualizar.");
        inventario.buscarProductoPorId("P003").mostrarInfo();

        // 7) Mostrar el total de stock disponible
        System.out.println("\n== TOTAL DE STOCK DISPONIBLE ==");
        System.out.println("Total de unidades: " + inventario.obtenerTotalStock());

        // 8) Obtener y mostrar el producto con mayor stock
        System.out.println("\n== PRODUCTO CON MAYOR STOCK ==");
        Producto mayor = inventario.obtenerProductoConMayorStock();
        if (mayor != null) mayor.mostrarInfo();

        // 9) Filtrar productos con precios entre $1000 y $3000
        System.out.println("\n== FILTRAR POR PRECIO ENTRE 1000 Y 3000 ==");
        ArrayList<Producto> rango = inventario.filtrarProductosPorPrecio(1000, 3000);
        if (rango.isEmpty()) {
            System.out.println("No hay productos en ese rango.");
        } else {
            for (Producto p : rango) p.mostrarInfo();
        }

        // 10) Mostrar las categorías disponibles con sus descripciones
        System.out.println("\n== CATEGORÍAS DISPONIBLES ==");
        inventario.mostrarCategoriasDisponibles();

        System.out.println("\n== FIN ==");
    }
}
