package matriz;

import java.util.Scanner;

public class Matriz {

    private static int i;

    public static void main(String[] args) {
        
        int soma = 0;
        int media;
        int [] vetor = new int[6];
        Scanner scanner = new Scanner(System.in);
            for (int i = 0; i < 6; i++){
                System.out.println("Digite sua Nota: ");
                vetor [i] = scanner.nextInt();
            }
             for(i = 0; i <6; i++){
                 System.out.println("Posicao " + i+ ": " + vetor[i]);
                 soma += vetor[i];
                 }
             System.out.println("soma " + soma);
             media = soma/6;
             System.out.println("a média é :" + media );
        }
    }
    

