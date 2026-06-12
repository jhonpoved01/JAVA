package VISTA;

import MODELO.class_1;
import MODELO.class_1;

import java.util.Scanner;

public class main_1 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el número de cuenta: ");
        int numeroCuenta = entrada.nextInt();

        System.out.print("Ingrese el saldo inicial: ");
        double saldoInicial = entrada.nextDouble();

        System.out.print("Ingrese el total de cargos del mes: ");
        double cargos = entrada.nextDouble();

        System.out.print("Ingrese el total de créditos del mes: ");
        double creditos = entrada.nextDouble();

        System.out.print("Ingrese el límite de crédito: ");
        double limiteCredito = entrada.nextDouble();

        class_1 cliente = new class_1(
                numeroCuenta,
                saldoInicial,
                cargos,
                creditos,
                limiteCredito
        );

        cliente.mostrarResultado();

        entrada.close();
    }
}