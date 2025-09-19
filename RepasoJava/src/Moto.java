public class Moto extends VehiculoTerrestre {
    private boolean tieneCasco;

    public Moto(int ruedas, boolean tieneCasco) {
        super(ruedas);
        this.tieneCasco = tieneCasco;
    }

    public void acelerar() {
        velocidad += 20;
    }

    public void frenar() {
        velocidad -= 10;
        if (velocidad < 0) velocidad = 0;
    }

    public void usarCasco(boolean estado) {
        tieneCasco = estado;
    }

    public boolean cascoPuesto() {
        return tieneCasco;
    }
}
