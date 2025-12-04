public class GestorPedidos {

    private ItemMenu[] myMenuItems;
    private int indice;

    public GestorPedidos(int cantidad) {
        myMenuItems = new ItemMenu[cantidad];
        indice = 0;
    }

    public void agregarItemMemu(ItemMenu itemMenu) {
        if (indice < myMenuItems.length) {
            myMenuItems[indice] = myMenuItems;
            indice = indice + 1;
        } else {
            System.out.print("No se puede agregar otro  menu. Capacidad llena ");
        }
    }

    public void mostrarMenu() {

        System.out.println("Lista de Menus");

        for (int i = 0; i < indice; i = i + 1) {
            System.out.println("Menu: ");

            myMenuItems[i].mostrarMenu();
        }
    }
}
