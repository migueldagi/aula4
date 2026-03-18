import java.util.Scanner;
public class exercicio3 {
    public static void main(String[] args) {
        Scanner e = new Scanner(System.in);

        System.out.print("Digite o período (M - Matutino, V - Vespertino, N - Noturno): ");
        String periodo = e.nextLine().toUpperCase();

        switch (periodo) {
            case "M":
                System.out.println("Bom dia");
                break;
            case "V":
                System.out.println("Boa tarde");
                break;
            case "N":
                System.out.println("Boa noite");
                break;
            default:
                System.out.println("Opção inválida");
        }

    }
}

