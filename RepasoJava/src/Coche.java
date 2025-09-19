public class Coche extends VehiculoTerrestre {
    private boolean tieneAireAcondicionado;

    public Coche(int ruedas, boolean tieneAireAcondicionado) {
        super(ruedas);
        this.tieneAireAcondicionado = tieneAireAcondicionado;
    }

    public void acelerar() {
        velocidad += 10;
    }

    public void frenar() {
        velocidad -= 5;
        if (velocidad < 0) velocidad = 0;
    }

    public void activarAire(boolean estado) {
        tieneAireAcondicionado = estado;
    }

    public boolean tieneAireAcondicionado() {
        return tieneAireAcondicionado;
    }
}
