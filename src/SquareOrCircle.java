import java.util.Scanner;

public class SquareOrCircle {
    static void main(String[] args) {
        Scanner watch = new Scanner(System.in);

        int escolha = 0;
        while(escolha != 3){
            System.out.println("--------------Menu--------------");
            System.out.println("1. Calcular a área do quadrado ");
            System.out.println("2. Calcular a área do cículo ");
            System.out.println("3. Sair ");
            System.out.println("--------------Menu-------------- ");
            System.out.println("Escolha uma opção ");
            escolha = watch.nextInt();
            if (escolha == 1){
                System.out.println("Digite o lado do quadrado ");
                float lado = watch.nextFloat();
                double area = lado * lado;
                double perimetro = lado * 4;
                System.out.println("A área do seu quadrado será de: " + area + " e o perimetro será de " + perimetro);
            } else if (escolha == 2) {
                int circleChoice = 0;
                System.out.println("----------------------------");
                System.out.println("1. Raio ");
                System.out.println("2. Diâmetro ");
                System.out.println("3. Circunferência ");
                System.out.println("4. Area ");
                System.out.println("---------------------------- ");
                System.out.println("Qual dado do circulo você tem?");
                circleChoice = watch.nextInt();
                if (circleChoice == 1){
                    double raio = 0;
                    System.out.println("Qual a medida do raio do seu circulo? ");
                    raio = watch.nextDouble();
                    double pi = Math.PI;
                    double diametro = 2 * raio;
                    double area = pi * Math.pow(raio, 2);
                    double circunferencia = diametro * pi;
                    System.out.println("----------------------------");
                    System.out.println(String.format("Raio: %.2f", raio));
                    System.out.println(String.format("Diametro: %.2f", diametro));
                    System.out.println(String.format("Área: %.2f", area));
                    System.out.println(String.format("Circunferencia: %.2f", circunferencia));
                    System.out.println("---------------------------- ");
                } else if (circleChoice == 2) {
                    double diametro = 0;
                    System.out.println("Qual a medida do diametro do seu circulo? ");
                    diametro = watch.nextDouble();
                    double pi = Math.PI;
                    double raio = diametro / 2;
                    double area = pi * Math.pow(raio, 2);
                    double circunferencia = diametro * pi;
                    System.out.println("----------------------------");
                    System.out.println(String.format("Raio: %.2f", raio));
                    System.out.println(String.format("Diametro: %.2f", diametro));
                    System.out.println(String.format("Área: %.2f", area));
                    System.out.println(String.format("Circunferencia: %.2f", circunferencia));
                    System.out.println("---------------------------- ");
                } else if (circleChoice == 3) {
                    double circunferencia = 0;
                    System.out.println("Qual a medida da circunferencia do seu circulo? ");
                    circunferencia = watch.nextDouble();
                    double pi = Math.PI;
                    double diametro = circunferencia /pi;
                    double raio = diametro / 2;
                    double area = pi * Math.pow(raio, 2);
                    System.out.println("----------------------------");
                    System.out.println(String.format("Raio: %.2f", raio));
                    System.out.println(String.format("Diametro: %.2f", diametro));
                    System.out.println(String.format("Área: %.2f", area));
                    System.out.println(String.format("Circunferencia: %.2f", circunferencia));
                    System.out.println("---------------------------- ");
                } else if (circleChoice == 4) {
                    double area = 0;
                    System.out.println("Qual a medida da area do seu circulo? ");
                    area = watch.nextDouble();
                    double pi = Math.PI;
                    double raio = Math.sqrt((area / pi));
                    double diametro = raio * 2;
                    double circunferencia = diametro * pi;
                    System.out.println("----------------------------");
                    System.out.println(String.format("Raio: %.2f", raio));
                    System.out.println(String.format("Diametro: %.2f", diametro));
                    System.out.println(String.format("Área: %.2f", area));
                    System.out.println(String.format("Circunferencia: %.2f", circunferencia));
                    System.out.println("---------------------------- ");
                } else {
                    System.out.println("Escolha um valor válido");
                }
            } else if (escolha == 3) {
                System.out.println("Programa encerrado");
            } else {
                System.out.println("Por favor, digite um número válido");
            }


        }
    }
}
