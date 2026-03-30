package javaop;

import java.util.Scanner;

public class Javaop {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int idade;
        
        System.out.println("Qual sua idade?");
        idade = scanner.nextInt();
        
        if (idade <0 || idade >120){
            System.out.println("erro");}
        else if (idade >= 18) {
            System.out.println("Vc e de maior");
        } else {
            System.out.println("Vc e de menor");
        }
        

    }
}
