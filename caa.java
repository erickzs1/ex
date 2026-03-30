package javaop;

import java.util.Scanner;

public class caa {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int idade;
        
        System.out.println("Qual sua Idade?");
        idade = scanner.nextInt();
        
        if (idade <0 || idade >120){
            System.out.println("erro");}
        else if (idade <12) {
            System.out.println("criança ");
        } else if (idade ==12 || idade <=17){
            System.out.println("adolescente");
        }else if (idade >=18){
            System.out.println("adulto");}
        

    }
}
