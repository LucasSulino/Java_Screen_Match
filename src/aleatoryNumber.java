import java.util.Random;
import java.util.Scanner;

public class aleatoryNumber {
    static void main(String[] args) {
        int numero = new Random().nextInt(100);
        Scanner watch = new Scanner(System.in);
        int chute = 0;
        int tentativas = 0;

        while (tentativas < 5){
            System.out.println("Digite um numero aleatorio de 0 a 100 ");
            chute = watch.nextInt();
            tentativas++;
            if (chute > numero){
                System.out.println("Seu numero é maior que o numero secreto, digite outro");
            } else if (chute < numero) {
                System.out.println("Seu numero é menor que o numero secreto, digite outro");
            } else{
                System.out.println("Parabens o numero " + numero + " era o numero secreto");
                System.out.println("Você descobriu o numero secreto em " + tentativas + " tentativas");
                break;
            }
        }
        if (chute != numero){
            System.out.println("Suas tentativas acabaram");
            System.out.println("O numero secreto era " + numero);
        }

    }
}

