import java.util.Scanner;

public class positiveNumbers {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Digite um número aleatório ");
        double numero = leitura.nextDouble();
        if (numero >= 0){
            System.out.println("Seu numero é positivo");
        } else {
            System.out.println("Seu numero é negativo");
        }
    }
}
