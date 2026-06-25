import java.util.Scanner;

public class Menu {
    public static void main (String[] args){

        Scanner sc = new Scanner(System.in);
        int escolha;

        do {

            System.out.println("\n--- MENU DE OPÇÕES ---");
            System.out.println("1. Continuar");
            System.out.println("2. Sair");
            System.out.print("Escolha uma opção: ");

            escolha = sc.nextInt();

            if (escolha == 1) {
                System.out.println("Escreva uma palavra ou uma frase:");
                String frase = sc.nextLine();
                System.out.println("Você digitou: " + frase);
            }
            else if (escolha == 2) {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
            }
            else {
                System.out.println("Opção inválida! Tente novamente.");
            }

        } while (escolha != 2);

        sc.close();
    }
}
