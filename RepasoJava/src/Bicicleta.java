public class Bicicleta extends VehiculoTerrestre {
    private boolean tieneTimbre;

    public Bicicleta(int ruedas, boolean tieneTimbre) {
        super(ruedas);
        this.tieneTimbre = tieneTimbre;
    }

    public void acelerar() {
        velocidad += 5;
    }

    public void frenar() {
        velocidad -= 2;
        if (velocidad < 0) velocidad = 0;
    }

    public void usarTimbre() {
        if (tieneTimbre) {
            System.out.println("¡Timbre sonando!");
        } else {
            System.out.println("Esta bicicleta no tiene timbre.");
        }
    }
}
