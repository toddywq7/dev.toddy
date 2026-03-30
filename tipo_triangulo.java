import java.util.Scanner;

public class tipo_triangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro lado: ");
        double a = sc.nextDouble();

        System.out.print("Digite o segundo lado: ");
        double b = sc.nextDouble();

        System.out.print("Digite o terceiro lado: ");
        double c = sc.nextDouble();

        // Verifica se forma um triângulo
        if (a + b > c && a + c > b && b + c > a) {

            // Classificação
            if (a == b && b == c) {
                System.out.println("Triângulo Equilátero");
            } else if (a == b || a == c || b == c) {
                System.out.println("Triângulo Isósceles");
            } else {
                System.out.println("Triângulo Escaleno");
            }

        } else {
            System.out.println("Os valores não formam um triângulo.");
        }

        sc.close();
    }
}