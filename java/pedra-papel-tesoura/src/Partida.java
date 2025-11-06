import java.util.Arrays;
import java.util.Scanner;

public class Partida {

    String[] escolhas = {"Pedra", "Papel", "Tesoura"};
    String[] sim = {"s", "sim", "y", "yes"};
    String[] nao = {"n", "nao", "não", "no", "not"};

    private Jogador jogador1;
    private Jogador jogador2;

    public Partida(Jogador jogador1, Jogador jogador2) {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
    }

    public static void exibirMenu() {
        System.out.println("-=".repeat(21));
        System.out.println("[1] - Pedra");
        System.out.println("[2] - Papel");
        System.out.println("[3] - Tesoura");
        System.out.println("-=".repeat(21));
    }

    public static boolean validarJogada(int jogada) {
        return (jogada >= 1 && jogada <= 3);
    }

    public void jogar() {
        do {
            jogador1.fazerJogada();
            jogador2.fazerJogada();

            System.out.println();
            System.out.println("-=".repeat(21));
            System.out.printf("%-10s escolheu %s\n", jogador1.getNome() ,escolhas[jogador1.getJogada() - 1]);
            System.out.printf("%-10s escolheu %s\n", jogador2.getNome() ,escolhas[jogador2.getJogada() - 1]);

            if (jogador1.getJogada() == jogador2.getJogada()) {
                System.out.println("\nEmpatou!");
                jogador1.empatar();
                jogador2.empatar();
            } else {
                if (jogador1.getJogada() == 1 && jogador2.getJogada() == 3 ||
                    jogador1.getJogada() == 2 && jogador2.getJogada() == 1 ||
                    jogador1.getJogada() == 3 && jogador2.getJogada() == 2) {
                    System.out.printf("\n%s venceu!", jogador1.getNome());
                    jogador1.vencer();
                    jogador2.perder();
                } else {
                    System.out.printf("\n%s venceu!", jogador2.getNome());
                    jogador1.perder();
                    jogador2.vencer();
                }
            }
            mostrarPlacar();
        } while (jogarNovamente());
    }


    public boolean jogarNovamente() {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.print("Quer jogar novamente? [S/N] ");
            String resposta = scanner.nextLine().trim().toLowerCase();

            if (Arrays.asList(sim).contains(resposta)) {
                return true;
            } else if (Arrays.asList(nao).contains(resposta)) {
                return false;
            } else {
                System.out.println("Resposta inválida. Tente novamente: ");
            }
        } while (true);
    }


    public void mostrarPlacar() {
        System.out.println();
        System.out.println("-=".repeat(21));
        System.out.println("                 Placar");
        System.out.println("-=".repeat(21));
        System.out.printf("%-15s%d\n", jogador1.getNome(), jogador1.getVitorias());
        System.out.printf("%-15s%d\n", jogador2.getNome(), jogador2.getVitorias());
        System.out.printf("Empates        %d\n", jogador1.getEmpates());
        System.out.println("-=".repeat(21));
    }

}
