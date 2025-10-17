package org.example;

public class Calculadora {

    public int suma(int valor1, int valor2) {
        return valor1 + valor2;
    }

    public int resta(int valor1, int valor2) {
        return valor1 - valor2;
    }

    public int multiplicacion(int valor1, int valor2) {
        return valor1 * valor2;
    }

    public int division(int valor1, int valor2) {
        if (valor2 == 0) {
            System.out.println("Error no se puede dividir nada por cero");
            return 0;
        }
        return valor1 / valor2;
    }
}