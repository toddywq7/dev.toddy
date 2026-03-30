import java.util.Scanner;

public class calculadora_basica {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double num1 = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        double num2 = sc.nextDouble();

        System.out.println("\n1 - Adição");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.println("5 - Potência");
        System.out.println("6 - Raiz quadrada");
        System.out.println("7 - Número par");
        System.out.println("8 - Número ímpar");
        System.out.print("Escolha uma opção: ");

        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Resultado: " + (num1 + num2));
                break;
            case 2:
                System.out.println("Resultado: " + (num1 - num2));
                break;
            case 3:
                System.out.println("Resultado: " + (num1 * num2));
                break;
            case 4:
                if (num2 != 0) {
                    System.out.println("Resultado: " + (num1 / num2));
                } else {
                    System.out.println("Erro: divisão por zero!");
                }
                break;
            case 5:
                System.out.println("Resultado: " + Math.pow(num1, num2));
                break;
            case 6:
                System.out.println("Raiz de " + num1 + ": " + Math.sqrt(num1));
                System.out.println("Raiz de " + num2 + ": " + Math.sqrt(num2));
                break;
            case 7:
                if ((int)num1 % 2 == 0) {
                    System.out.println(num1 + " é par");
                } else {
                    System.out.println(num1 + " é ímpar");
                }
                break;
            case 8:
                if ((int)num1 % 2 != 0) {
                    System.out.println(num1 + " é ímpar");
                } else {
                    System.out.println(num1 + " é par");
                }
                break;
            default:
                System.out.println("Opção inválida!");
        }

        sc.close();
    }
}