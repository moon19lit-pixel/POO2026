package edu.lua.soto.calculadora.ejercicios.process;

public class Raiz extends Operacion{
    // a es el número al que se le quiere sacar la raíz
    // b es el índice de la raíz
    @Override
    public int apply (int a, int b){
        // Creamos un objeto Potencia para usarlo
        Potencia potencia = new Potencia();

        int candidato = 1;

        while (true) {

            //se eleva a la potencia b
            int resultado = potencia.apply(candidato, b);

            // Hay raíz si hay número exacto
            if (resultado == a) {
                return candidato;
            }

            if (resultado > a) {
                return -1; // regresa una raíz no exacta
            }

            candidato++;
        }
    }
}

