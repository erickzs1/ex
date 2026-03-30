package javaop;

import java.util.Scanner;

public class imparpar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numero;
        
        System.out.println("Qual seu Numero? ");
        numero = scanner.nextInt();
        
        if (numero%2 == 0){
            System.out.println("Par");}
        else if (numero%2 == 1) {
            System.out.println("Impar ");
        } 
    }
}
