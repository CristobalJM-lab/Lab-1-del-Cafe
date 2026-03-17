public class Coffe {

    private String nombre;
    private String tamano;
    private double precio;

    public static void main(String[] args) {

        Coffe PedidoInicial = new Coffe("Cafe con leche", "Grande", 3500.0);
        Coffe PedidoIntermedio = new Coffe("Espresso a lo Sabrina", "Mediano", 2500.0);
        Coffe PedidoFinal = new Coffe("Te late un Latte", "Pequeno", 1500.0);

    }

    public Coffe( String nombre, String tamano, double precio){
        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;

        MostrarTicket();
    }

    public void MostrarTicket(){
        System.out.println("El ticket");
        System.out.println("Nombre del cafe: " + this.nombre);
        System.out.println("Tamano del cafe: " + this.tamano);
        System.out.println("Precio del cafe: " + this.precio);

    }


}