public class PlatoComida extends ItemMenu {
    
    private boolean esVegetariano;

    public PlatoComida (String id, String nombre, double precio, boolean esVegetariano){
        super(id, nombre, precio);
        this.esVegetariano=true;
    }

    @Override
    public String obtenerDetalles() {
        System.out.println("Es usted vegetariano?" + esVegetariano);
        return super.obtenerDetalles();
        
    }

    public boolean isEsVegetariano() {
        return esVegetariano;
    }

    public void setEsVegetariano(boolean esVegetariano) {
        this.esVegetariano = esVegetariano;
    }
    
    
}
