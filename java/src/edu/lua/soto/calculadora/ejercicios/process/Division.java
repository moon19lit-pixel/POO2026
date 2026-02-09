package edu.lua.soto.calculadora.ejercicios.process;

public class Division extends Resta {
    @Override
    public int apply (int a, int b){
        if (b == 0) {
            throw new IllegalArgumentException("No se puede dividir entre cero");
        }

        int contador = 0;

        // Mientras se pueda seguir restando continua el bucle
        while (a >= b) {
            a = super.apply(a, b); // a = a - b
            contador++;
        }

        return contador;
    }
}
