import java.util.Scanner;

public class situacao_escolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a 1ª nota: ");
        double n1 = sc.nextDouble();

        System.out.print("Digite a 2ª nota: ");
        double n2 = sc.nextDouble();

        System.out.print("Digite a 3ª nota: ");
        double n3 = sc.nextDouble();

        System.out.print("Digite a 4ª nota: ");
        double n4 = sc.nextDouble();

        double media = (n1 + n2 + n3 + n4) / 4;
        char conceito;
        String situacao;

        if (media >= 9.0) {
            conceito = 'A';
        } else if (media >= 7.5) {
            conceito = 'B';
        } else if (media >= 6.0) {
            conceito = 'C';
        } else if (media >= 4.0) {
            conceito = 'D';
        } else {
            conceito = 'E';
        }

        if (conceito == 'A' || conceito == 'B' || conceito == 'C') {
            situacao = "APROVADO";
        } else {
            situacao = "REPROVADO";
        }

        System.out.printf("\nNotas: %.2f, %.2f, %.2f, %.2f\n", n1, n2, n3, n4);
        System.out.printf("Média final: %.2f\n", media);
        System.out.println("Conceito: " + conceito);
        System.out.println("Situação: " + situacao);

        sc.close();
    }
}