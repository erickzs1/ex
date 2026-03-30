
package fordowhile;

import java.util.Scanner;

public class exercicio6 {

    public static void mais(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        int numero; 
        int soma = 0;
        
        System.out.println("Digite um numero (0 para parar): ");
        numero = scanner.nextInt();
        
        while (numero !=0) {
            soma += numero;
            
            System.out.println("Digite um numero (0para parar): ");
            numero = scanner.nextInt();
        }
        
            System.out.println("Soma total: " + soma);
            scanner.close();
        }
                
        
    }    


