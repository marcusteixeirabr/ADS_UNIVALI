import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        var sistemas = new ArrayList<SistemaOperacional>();
        var scanner = new Scanner(System.in);

        System.out.println("Cadastro de itens da Pesquisa");

        String[] sim = {"s", "sim", "y", "yes"};
        String[] nao = {"n", "nao", "não", "no", "not"};
        String resposta;
        do {
            System.out.print("Digite o item: ");
            sistemas.add(new SistemaOperacional(scanner.nextLine().trim()));

            do {
                System.out.print("Deseja cadastrar outro item? [S/N] ");
                resposta = scanner.nextLine().trim().toLowerCase();
                if (Arrays.asList(sim).contains(resposta) || Arrays.asList(nao).contains(resposta)) {
                    break;
                } else {
                    System.out.println("Erro! Digite S ou N!");
                }
            } while (true);

        } while (Arrays.asList(sim).contains(resposta));

        DataUNIVALI melhorSO = new DataUNIVALI(sistemas);

        melhorSO.realizarPesquisa();

    }
}