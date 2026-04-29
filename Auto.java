public class Auto extends Vehiculo {

    private Combustible combustible;

    public Auto(String marca, Combustible combustible) {
        super(marca);
        this.combustible = combustible;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("El auto de la marca " + getMarca() + ", funciona con " + combustible.tipo());
    }

}
