import java.util.Scanner;

public class triangulo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int a;
        int b;
        int c;
        
        System.out.println("Qual o lado a?");
        a = scanner.nextInt();
        System.out.println("Qual o lado b?");
        b = scanner.nextInt();
        System.out.println("Qual o lado c?");
        c = scanner.nextInt();
        
        
        if (a+b > c && c+b > a && c+a > b){
            if(a ==b && b ==c){
                System.out.println("equilatero");
            }
            else if(a ==b || b == c || c ==a){
                System.out.println("isoceles ");
            }
            else{
                System.out.println("escaleno");
            }
        }
        
    }
}
