package edu.lua.soto.calculadora.ejercicios.process;

public class Potencia extends Multiplicacion{
    // Calcula la potencia de un número
    // a es la base y b es el exponente
    @Override
    public int apply (int a, int b){
        if (b == 0) {
            return 1;
        }
        int resultado = a;

        for (int i = 1; i < b; i++) {
            resultado = super.apply(resultado, a);
        }

        return resultado;
    }
}
