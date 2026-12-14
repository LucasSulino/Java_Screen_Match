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


        System.out.println("Digite um número inteiro");
        double numero2 = leitura.nextDouble();
        System.out.println("Digite outro inteiro");
        double numero3 = leitura.nextDouble();
       if (numero2 == numero3){
           System.out.println("os numeros são iguais");
       } else {
           System.out.println("os numeros são diferentes, portanto" );
           if (numero2 > numero3){
               System.out.println("O primeiro número: " + numero2 + " é maior que o segundo número: " + numero3);
           } else {
               System.out.println("O segundo número " + numero3 + " é maior que o primeiro número " + numero2);
           }
       }
    }


    }

