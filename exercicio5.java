import java.util.Scanner;
public class exercicio5 {
    public static void main(String[] args) {
        Scanner e = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double num1 = e.nextDouble();

        System.out.print("Digite o segundo número: ");
        double num2 = e.nextDouble();

        e.nextLine();

        System.out.print("Escolha a opção (M, S, P, D): ");
        String opcao = e.nextLine().toUpperCase();

        double resultado;

        switch (opcao) {
            case "M":
                resultado = (num1 + num2) / 2;
                System.out.println("Média: " + resultado);
                break;

            case "S":
                resultado = Math.abs(num1 - num2);
                System.out.println("Diferença: " + resultado);
                break;

            case "P":
                resultado = num1 * num2;
                System.out.println("Produto: " + resultado);
                break;

            case "D":
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("Divisão: " + resultado);
                } else {
                    System.out.println("Não é possível dividir por zero");}
            default:
                System.out.println("Opção inválida");
        }
    }
}


