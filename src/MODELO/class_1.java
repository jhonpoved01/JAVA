package MODELO;

public class class_1 {

    private int numeroCuenta;
    private double saldoInicial;
    private double cargos;
    private double creditos;
    private double limiteCredito;

    public class_1(int numeroCuenta, double saldoInicial, double cargos, double creditos, double limiteCredito) {
        this.numeroCuenta = numeroCuenta;
        this.saldoInicial = saldoInicial;
        this.cargos = cargos;
        this.creditos = creditos;
        this.limiteCredito = limiteCredito;
    }

    public double calcularNuevoSaldo() {
        return saldoInicial + cargos - creditos;
    }

    public boolean excedeLimiteCredito() {
        return calcularNuevoSaldo() > limiteCredito;
    }

    public void mostrarResultado() {
        double nuevoSaldo = calcularNuevoSaldo();

        if (excedeLimiteCredito()) {
            System.out.println("\nNúmero de cuenta: " + numeroCuenta);
            System.out.println("Límite de crédito: " + limiteCredito);
            System.out.println("Nuevo saldo: " + nuevoSaldo);
            System.out.println("Límite de crédito excedido");
        } else {
            System.out.println("\nEl cliente no excedió el límite de crédito.");
            System.out.println("Nuevo saldo: " + nuevoSaldo);
        }
    }
}