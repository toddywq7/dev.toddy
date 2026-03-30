import java.util.Scanner;

public class reajuste {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Digite o salário: R$ ");
    double salario = sc.nextDouble();

    double percentual;

    if (salario <= 1000) {
      percentual = 0.20;
    } else if (salario <= 1700) {
      percentual = 0.15;
    } else if (salario <= 2300) {
      percentual = 0.10;
    } else {
      percentual = 0.05;
    }

    double aumento = salario * percentual;
    double novoSalario = salario + aumento;

    System.out.printf("\nSalário digitado: R$ %.2f\n", salario);
    System.out.printf("Aumento         : %.0f%%\n", percentual * 100);
    System.out.printf("Valor do aumento: R$ %.2f\n", aumento);
    System.out.printf("Novo salário    : R$ %.2f\n", novoSalario);

    sc.close();
  }
}