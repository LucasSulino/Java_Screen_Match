import java.util.Scanner;

public class factorial {
    static void main(String[] args) {
        Scanner watch = new Scanner(System.in);
        System.out.println("Por favor, me diga um número aleatório ");
        int numero = watch.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.printf(" %d x %d = %d%n", numero, i, numero * i);
        }
        if (numero % 2 == 0){
            System.out.println("O número escolhido é par");
        } else {
            System.out.println("O numero escolhido é impar");
        }

        int fatorial = 1;
        for (int i = 1; i <= numero; i++) {
            fatorial *= i;
        }
        System.out.printf("O fatorial de %d é %d", numero, fatorial);



        }
    }

