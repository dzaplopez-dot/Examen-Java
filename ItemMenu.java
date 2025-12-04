public class ItemMenu {

    public static final int length = 0;
    private String id;
    private String nombre;
    private double precio;

    public ItemMenu(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String obtenerDetalles() {

        System.out.println("El id del producto es: " + id + "\nEl nombre del producto es: " + nombre
                + "\nEl precio del producto es: " + precio);
        return id + nombre + precio;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}