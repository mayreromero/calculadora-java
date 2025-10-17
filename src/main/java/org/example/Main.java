package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Calculadora calculadora = new Calculadora();

        for (int i = 1; i <= 5; i++) {
            System.out.println("\n===== Operación matemática" + i + " de 5 =====");

            System.out.print("Primer valor: ");
            int primerValor = scanner.nextInt();

            System.out.print("Segundo valor: ");
            int segundoValor = scanner.nextInt();

            System.out.print("Operación matemática: ");
            String operacion = scanner.next();

            int resultado = 0;
            boolean operacionValida = true;

            if (operacion.equals("+")) {
                resultado = calculadora.suma(primerValor, segundoValor);
            } else if (operacion.equals("-")) {
                resultado = calculadora.resta(primerValor, segundoValor);
            } else if (operacion.equals("*")) {
                resultado = calculadora.multiplicacion(primerValor, segundoValor);
            } else if (operacion.equals("/")) {
                if (segundoValor == 0) {
                    calculadora.division(primerValor, segundoValor);
                    operacionValida = false;
                } else {
                    resultado = calculadora.division(primerValor, segundoValor);
                }
            } else {
                System.out.println("La operación no es válida");
                operacionValida = false;
            }

            if (operacionValida) {
                System.out.println("Resultado: " + resultado);

                if (resultado < 0) {
                    System.out.println("El resultado es un numero negativo");
                } else if (resultado >= 0 && resultado < 10000) {
                    System.out.println("Resultado OK");
                } else {
                    System.out.println("....");
                }
            }
        }

        System.out.println("\n===== Programa finalizado =====");
        scanner.close();
    }
}