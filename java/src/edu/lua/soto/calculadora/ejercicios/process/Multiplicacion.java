package edu.lua.soto.calculadora.ejercicios.process;

public class Multiplicacion extends Suma{
    @Override
    public int apply (int a, int b){
        int resultado=0;
        for(int x=0; x<b; x++) {
            resultado= super.apply(resultado, a);
        }
        return resultado;
    }

}
