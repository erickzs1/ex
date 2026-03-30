package javaopp;

import java.util.Scanner;

public class Javaopp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int nota;
        
        System.out.println("Qual sua Nota?");
        nota = scanner.nextInt();
        
        if (nota <0 || nota >10){
            System.out.println("erro");}
        else if (nota >=7) {
            System.out.println("Aprovado ");
        } else {
            System.out.println("Reprovado");
        }
        

    }
}
