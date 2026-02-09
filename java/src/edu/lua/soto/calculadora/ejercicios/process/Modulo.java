package edu.lua.soto.calculadora.ejercicios.process;

public class Modulo extends Resta{
    // Calcula el módulo que es el residuo de una división
    // utiliza restas sucesivas
    @Override
    public int apply (int a, int b){
        while (a>=b){
            a=super.apply(a,b);

        }
        if (a < 0) {
            return -a;
        } else {
            return a;
        }

    }
}
