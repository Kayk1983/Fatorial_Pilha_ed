package controller;

import model.PilhaInt;

public class FatController {

    public FatController(){
        super();
    }

    public long fatorial(int valor) throws Exception {

        PilhaInt pilha = new PilhaInt();
        long resultado = 1;

        if (valor == 0){
            return 1;
        }

        // Empilha
        for (int i = valor; i > 0; i--){
            pilha.push(i);
        }

        // Desempilha e calcula
        while (!pilha.isEmpty()){
            resultado = resultado * pilha.pop();
        }

        return resultado;
    }
}