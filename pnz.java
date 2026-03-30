package javaop;

import java.util.Scanner;

public class pnz {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int numero;
        
        System.out.println("Qual seu Numero?");
        numero = scanner.nextInt();
        
        if (numero <0){
            System.out.println("negativo");}
        else if (numero >0) {
            System.out.println("positivo ");
        } else {
            System.out.println("Zero");
        }
        

    }
}
