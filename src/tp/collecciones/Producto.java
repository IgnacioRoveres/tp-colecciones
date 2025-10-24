public class Producto {

    private String id;                     // Identificador único
    private String nombre;
    private double precio;
    private int cantidad;                  // Stock
    private CategoriaProducto categoria;

    public Producto(String id, String nombre, double precio, int cantidad, CategoriaProducto categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = Math.max(0, precio);
        this.cantidad = Math.max(0, cantidad);
        this.categoria = categoria;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }
    public CategoriaProducto getCategoria() { return categoria; }

    public void setPrecio(double precio) {
        this.precio = Math.max(0, precio);
    }

    public void setCantidad(int cantidad) {
        this.cantidad = Math.max(0, cantidad);
    }

    public void mostrarInfo() {
        System.out.printf(
            "Producto{id='%s', nombre='%s', precio=%.2f, stock=%d, categoria=%s}%n",
            id, nombre, precio, cantidad, categoria
        );
    }

    @Override
    public String toString() {
        return String.format(
            "Producto{id='%s', nombre='%s', precio=%.2f, stock=%d, categoria=%s}",
            id, nombre, precio, cantidad, categoria
        );
    }
}
