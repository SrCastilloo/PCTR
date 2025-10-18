public class CuentaCorriente {

    // Atributos
    private String numeroCuenta;
    private double saldo;

    // Constructor
    public CuentaCorriente(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    // Método para hacer un depósito
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Depósito de " + cantidad + " realizado correctamente.");
        } else {
            System.out.println("La cantidad a depositar debe ser positiva.");
        }
    }

    // Método para hacer un reintegro (retirar dinero)
    public void reintegrar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Reintegro de " + cantidad + " realizado correctamente.");
        } else {
            System.out.println("Operación no válida. Verifique el saldo o la cantidad.");
        }
    }

    // Getter para obtener el saldo
    public double getSaldo() {
        return saldo;
    }

    // Getter para obtener el número de cuenta
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    // Método para mostrar información de la cuenta
    public void mostrarDatos() {
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo actual: " + saldo);
    }

   
}
