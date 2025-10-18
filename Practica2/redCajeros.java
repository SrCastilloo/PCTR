public class redCajeros {

    public static void main(String[] args) throws Exception {
        CuentaCorriente cuenta = new CuentaCorriente("1234", 100);
        cajero c1 = new cajero(true, cuenta, 150);
        cajero c2 = new cajero(false, cuenta, 150);
        Thread hilo1 = new Thread(c1);
        Thread hilo2 = new Thread(c2);

        hilo1.start();
        hilo2.start();

        hilo1.join();
        hilo2.join();

        System.err.println("El saldo final de la cuenta es: " + cuenta.getSaldo());
    }

}
