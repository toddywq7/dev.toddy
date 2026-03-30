import java.util.Scanner;

public class imposto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o salário bruto: R$ ");
        double salario = sc.nextDouble();

        double inss = 0;

        // Cálculo INSS (progressivo)
        if (salario <= 1320) {
            inss = salario * 0.075;
        } else if (salario <= 2571.29) {
            inss = (1320 * 0.075) +
                    ((salario - 1320) * 0.09);
        } else if (salario <= 3856.94) {
            inss = (1320 * 0.075) +
                    ((2571.29 - 1320) * 0.09) +
                    ((salario - 2571.29) * 0.12);
        } else if (salario <= 7507.49) {
            inss = (1320 * 0.075) +
                    ((2571.29 - 1320) * 0.09) +
                    ((3856.94 - 2571.29) * 0.12) +
                    ((salario - 3856.94) * 0.14);
        } else {
            // teto do INSS
            inss = (1320 * 0.075) +
                    ((2571.29 - 1320) * 0.09) +
                    ((3856.94 - 2571.29) * 0.12) +
                    ((7507.49 - 3856.94) * 0.14);
        }

        // Base de cálculo IRRF
        double baseIR = salario - inss;
        double irrf;

        if (baseIR <= 2112) {
            irrf = 0;
        } else if (baseIR <= 2826.65) {
            irrf = (baseIR * 0.075) - 158.40;
        } else if (baseIR <= 3751.05) {
            irrf = (baseIR * 0.15) - 370.40;
        } else if (baseIR <= 4664.68) {
            irrf = (baseIR * 0.225) - 651.73;
        } else {
            irrf = (baseIR * 0.275) - 884.96;
        }

        double salarioLiquido = salario - inss - irrf;

        System.out.printf("\nSalário Bruto: R$ %.2f\n", salario);
        System.out.printf("Desconto INSS: R$ %.2f\n", inss);
        System.out.printf("Desconto IRRF: R$ %.2f\n", irrf);
        System.out.printf("Salário Líquido: R$ %.2f\n", salarioLiquido);

        sc.close();
    }
}