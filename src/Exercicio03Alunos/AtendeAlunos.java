package Exercicio03Alunos;

import filas.FilaInt;

import java.util.Scanner;

public class AtendeAlunos {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        FilaInt filaInt = new FilaInt();

        int opcao;
        int rm;

        do {
            System.out.println("------- MENU -------");
            System.out.println("1- Insere aluno na fila");
            System.out.println("2- Atende aluno");
            System.out.println("3- Encerra atendimento");

            System.out.printf("");
            opcao = entrada.nextInt();

            switch (opcao){
                case 1:
                    System.out.printf("Informe RM do aluno: ");
                    rm = entrada.nextInt();
                    filaInt.enqueue(rm);
                    break;
                case 2:
                    if (filaInt.isEmpty()){
                        System.out.println("Não tem aluno");
                    } else
                        System.out.println("O proximo da fila --> " + filaInt.dequeue());
                    break;
                case 3:
                    if ( ! filaInt.isEmpty()){
                        System.out.println("Ainda há alunos na fila");
                        // usar o opcao igual a zero para voltar ao nosso menu
                        opcao = 0;
                    }
                    break;
                default:
                    System.out.printf("Opção inválida");
            }

        } while (opcao != 3);
    }
}


