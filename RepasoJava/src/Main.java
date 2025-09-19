public class Main {
    public static void main(String[] args) {
        Coche coche = new Coche(4, true);
        Moto moto = new Moto(2, true);
        Bicicleta bici = new Bicicleta(2, true);

        coche.acelerar();
        System.out.println("Velocidad coche: " + coche.obtenerVelocidad() + " km/h");

        moto.acelerar();
        System.out.println("Velocidad moto: " + moto.obtenerVelocidad() + " km/h");

        bici.acelerar();
        bici.usarTimbre();
        System.out.println("Velocidad bici: " + bici.obtenerVelocidad() + " km/h");
    }
}
