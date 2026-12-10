import java.util.Scanner;

public class OutroLoop {
    static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        double nota = 0;
        double notas = 0;
        int contador = 0;

        while (nota != -1){
            System.out.println("Qual foi a sua nota?");
            nota = leitura.nextDouble();

            if (nota != -1){
            notas += nota;
            contador++;
            }
        }

        System.out.println("Media das notas: " + notas/contador);




    }
}
