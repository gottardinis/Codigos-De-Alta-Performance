package exercicio05Colsultorio;

import filas.FilaInt;
import filas.FilaString;

import java.util.Scanner;

public class Consultorio {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        FilaString filaString = new FilaString();

        int opcao;
        String nome;

        do {
            System.out.println("------- MENU -------");
            System.out.println("1- Insere paciente na fila");
            System.out.println("2- Atende paciente");
            System.out.println("3- Encerra atendimento");

            System.out.printf("");
            opcao = entrada.nextInt();

            switch (opcao){
                case 1:
                    System.out.printf("Informe nome do paciente: ");
                    entrada.nextLine();
                    nome = entrada.nextLine();
                    filaString.enqueue(nome);
                    break;
                case 2:
                    if (filaString.isEmpty()){
                        System.out.println("Não tem paciente");
                    } else
                        System.out.println("O proximo paciente --> " + filaString.dequeue());
                    break;
                case 3:
                    if ( ! filaString.isEmpty()){
                        System.out.println("Ainda há paciente na fila");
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


