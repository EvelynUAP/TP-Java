public class Moto extends Vehiculo {

    private Combustible combustible;

    public Moto(String marca, Combustible combustible) {
        super(marca);
        this.combustible = combustible;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("La moto de la marca " + getMarca() + ", funciona con " + combustible.tipo());
    }
    
}
