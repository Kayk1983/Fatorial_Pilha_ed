package view;

import controller.FatController;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FatController fc = new FatController();

        int valor;

        // Validação de entrada
        do {
            System.out.print("Digite um número entre 0 e 10: ");
            valor = sc.nextInt();

            if (valor < 0 || valor > 10){
                System.out.println("Valor inválido! Tente novamente.");
            }

        } while (valor < 0 || valor > 10);

        try {
            long resultado = fc.fatorial(valor);
            System.out.println("Fatorial de " + valor + " = " + resultado);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}