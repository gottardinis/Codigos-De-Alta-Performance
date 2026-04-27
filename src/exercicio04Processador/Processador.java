package exercicio04Processador;

import filas.FilaInt;

import java.util.Scanner;

public class Processador {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        FilaInt filaInt = new FilaInt();

        int opcao;
        int pid;

        do {
            System.out.println("------- MENU -------");
            System.out.println("1- Insere processo na fila");
            System.out.println("2- executas processo");
            System.out.println("3- Shutdowm");

            System.out.printf("");
            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    System.out.printf("Informe pid do processo: ");
                    pid = entrada.nextInt();
                    filaInt.enqueue(pid);
                    break;

                case 2:
                    if (filaInt.isEmpty()) {
                        System.out.println("Não há processos aguardanod na fila");
                    } else {
                        pid = filaInt.dequeue();
                        System.out.println("O proximo que será executado --> " + pid);
                        System.out.println("----- Execução do processo -----");
                        System.out.print(" Processo concluiu ? (1- sim ) ");
                        int resp = entrada.nextInt();
                        if (resp == 1) {
                            System.out.println("Processo " + pid + "foi concluido com sucesso");
                        } else {
                            filaInt.enqueue(pid);
                        }
                    }
                        break;
                case 3:
                            if (!filaInt.isEmpty()) {
                                System.out.println("Ainda há alunos na fila");
                                // usar o opcao igual a zero para voltar ao nosso menu
                                opcao = 0;
                            }
                            break;
                        default:
                            System.out.printf("Opção inválida");
                    }

            }
            while (opcao != 3) ;
        }
    }
