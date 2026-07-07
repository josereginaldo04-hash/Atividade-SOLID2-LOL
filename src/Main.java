import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        CentralBatalha central = new CentralBatalha();

        Guerreiro guerreiro = new Guerreiro("Arthas");
        Mago mago = new Mago("Merlin");
        Paladino paladino = new Paladino("Uther");

        int opcao;

        do {
            System.out.println("\n=== BATALHA RPG ===");
            System.out.println("1 - Guerreiro");
            System.out.println("2 - Mago");
            System.out.println("3 - Paladino");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();

            switch(opcao) {

                case 1:
                    central.executarAtaqueFisico(guerreiro);
                    break;

                case 2:
                    central.executarAtaqueMagico(mago);
                    break;

                case 3:
                    System.out.println("1 - Ataque físico");
                    System.out.println("2 - Ataque mágico");
                    System.out.print("Escolha: ");

                    int ataque = scanner.nextInt();

                    if (ataque == 1) {
                        central.executarAtaqueFisico(paladino);
                    } else if (ataque == 2) {
                        central.executarAtaqueMagico(paladino);
                    }
                    break;

                case 4:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while(opcao != 4);

        scanner.close();
    }
}