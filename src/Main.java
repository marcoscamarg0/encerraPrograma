import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;

        while (true) {
            System.out.print("digite um número entre 1 e 10: ");
            if (sc.hasNextInt()) {
                numero = sc.nextInt();
                if (numero >= 1 && numero <= 10) {
                    System.out.println("você digitou: " + numero);
                    if (numero == 10) {
                        System.out.println("encerrando o programa...");
                        break;
                    }
                } else {
                    System.out.println("erro: número fora do intervalo.");
                }
            } else {
                System.out.println("erro: entrada inválida.");
                sc.next();
            }
        }
        sc.close();
    }
}
