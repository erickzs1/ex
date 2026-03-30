import java.util.Scanner;

public class IMC {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int peso;
        int altura;
        int imc;
        
        System.out.println("Qual o seu peso? ");
        peso = scanner.nextInt();
        System.out.println("Qaul sua Altura? ");
        altura = scanner.nextInt();
        
        imc = (altura*altura);
        imc = (imc/peso);
        
        if (imc < 18.5){
            System.out.println("Abaixo do Peso");
        }
        else if (imc == 18.5 || imc <24.9) {
            System.out.println("Peso Normal ");
        }
        else if (imc ==25 || imc < 29.9){
            System.out.println("Sobre peso");}
        else if (imc >= 30){
            System.out.println("Obesidade");}
    }
}
