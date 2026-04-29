public class Main {
    
    public static void main(String[] args) {

        Combustible nafta = new Nafta();
        Combustible electrico = new Electrico();

        Vehiculo v1 = new Auto("Toyota", nafta);
        Vehiculo v2 = new Moto("Honda", electrico);

        v1.mostrarInfo();
        v2.mostrarInfo();
    }
    
}
