package javaop;

import java.util.Scanner;

public class maiormenor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numero1;
        int numero2;
        
        System.out.println("Qual o Numero 1? ");
        numero1 = scanner.nextInt();
        System.out.println("Qaul o Numero 2? ");
        numero2 = scanner.nextInt();
        
        if (numero1 > numero2){
            System.out.println("o maior numero é: ");
            System.out.println(numero1);}
        else {
            System.out.println("o maio numero é: ");
            System.out.println(numero2);
        } 
    }
}
