package edu.lua.soto.calculadora.ejercicios.process;

public class Logaritmo extends Division {
    // Se va a calcular el logaritmo entero de a en b
    // El logaritmo muestra cuántas veces podemos dividir a entre b
    @Override
    public int apply (int a, int b){
        int resultado=0;
        int actual= a;

        while (actual>=b){
            actual= super.apply (actual, b);
            resultado++;
        }
        return resultado;
    }
}
