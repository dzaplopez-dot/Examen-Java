public class Bebida extends ItemMenu {

    private int volumenEnMililitros;

    public Bebida(String id, String nombre, double precio, int volumenEnMililitros) {
        super(id, nombre, precio);
        this.volumenEnMililitros = volumenEnMililitros;

    }

    @Override
    public String obtenerDetalles() {
        System.out.println("El volumen de la bebida es " + volumenEnMililitros);
        return super.obtenerDetalles();

    }

    public int getVolumenEnMililitros() {
        return volumenEnMililitros;
    }

    public void setVolumenEnMililitros(int volumenEnMililitros) {
        this.volumenEnMililitros = volumenEnMililitros;
    }

}
