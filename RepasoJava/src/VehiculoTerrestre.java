public abstract class VehiculoTerrestre implements Vehiculo {
    protected int velocidad;
    protected int ruedas;

    public VehiculoTerrestre(int ruedas) {
        this.ruedas = ruedas;
        this.velocidad = 0;
    }

    public int obtenerVelocidad() {
        return velocidad;
    }
}
