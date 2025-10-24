import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Inventario {

    private final ArrayList<Producto> productos = new ArrayList<>();

    // Agregar
    public void agregarProducto(Producto p) {
        if (p != null) {
            productos.add(p);
        }
    }

    // Listar
    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
            return;
        }
        for (Producto p : productos) {
            p.mostrarInfo();
        }
    }

    // Buscar por ID (devuelve el producto o null)
    public Producto buscarProductoPorId(String id) {
        if (id == null) return null;
        for (Producto p : productos) {
            if (id.equals(p.getId())) {
                return p;
            }
        }
        return null;
    }

    // Eliminar por ID (true si eliminó)
    public boolean eliminarProducto(String id) {
        if (id == null) return false;
        Iterator<Producto> it = productos.iterator();
        while (it.hasNext()) {
            if (id.equals(it.next().getId())) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    // Actualizar stock (true si actualizó)
    public boolean actualizarStock(String id, int nuevaCantidad) {
        Producto p = buscarProductoPorId(id);
        if (p != null && nuevaCantidad >= 0) {
            p.setCantidad(nuevaCantidad);
            return true;
        }
        return false;
    }

    // Filtrar por categoría
    public ArrayList<Producto> filtrarPorCategoria(CategoriaProducto categoria) {
        ArrayList<Producto> res = new ArrayList<>();
        if (categoria == null) return res;
        for (Producto p : productos) {
            if (p.getCategoria() == categoria) {
                res.add(p);
            }
        }
        return res;
    }

    // Total de stock (suma de cantidades)
    public int obtenerTotalStock() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getCantidad();
        }
        return total;
    }

    // Producto con mayor stock (null si vacío)
    public Producto obtenerProductoConMayorStock() {
        if (productos.isEmpty()) return null;
        Producto max = productos.get(0);
        for (Producto p : productos) {
            if (p.getCantidad() > max.getCantidad()) {
                max = p;
            }
        }
        return max;
    }

    // Filtrar productos por precio entre [min, max] (si min > max, intercambia)
    public ArrayList<Producto> filtrarProductosPorPrecio(double min, double max) {
        if (min > max) {
            double tmp = min; min = max; max = tmp;
        }
        ArrayList<Producto> res = new ArrayList<>();
        for (Producto p : productos) {
            if (p.getPrecio() >= min && p.getPrecio() <= max) {
                res.add(p);
            }
        }
        return res;
    }

    // Mostrar categorías disponibles con descripciones
    public void mostrarCategoriasDisponibles() {
        System.out.println("Categorías disponibles:");
        for (CategoriaProducto c : CategoriaProducto.values()) {
            System.out.printf("- %s: %s%n", c.name(), c.getDescripcion());
        }
    }

    // Getter opcional para usar desde el main si querés
    public List<Producto> getProductos() {
        return new ArrayList<>(productos);
    }
}
