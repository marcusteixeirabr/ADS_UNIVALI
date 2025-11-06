import java.util.ArrayList;
import java.util.Scanner;

public class DataUNIVALI {
    private int pesquisa;
    private ArrayList<SistemaOperacional> sistemas;
    Scanner scanner = new Scanner(System.in);

    public DataUNIVALI(ArrayList<SistemaOperacional> sistemas) {
        setPesquisa(0);
        setSistemas(sistemas);
    }


    public void realizarPesquisa() {
        int opcao = 0;
        exibirMenu();
        do {
            try {
                opcao = Integer.parseInt(scanner.nextLine().trim());
                if (opcao < 0 || opcao > getSistemas().size()) {
                    System.out.printf("Opção fora do limite (0 - %d). Tente novamente! ", getSistemas().size());
                    continue;
                }
            } catch (Exception e) {
                 System.out.print("Digite somente números! ");
                 continue;
            }
            for (SistemaOperacional so : getSistemas()) {
                if (opcao == so.getIndice()) {
                    so.setVotos(so.getVotos() + 1);
                    setPesquisa(getPesquisa() + 1);
                    System.out.printf("Voto em %s efetuado com sucesso!\n", so.getNome());
                    System.out.print("Vote novamente ou tecle [0] para encerrar: ");
                    break;
                }
            }

        } while (opcao != 0);
        exibirResultado();
        System.out.println("\nObrigado por participar da pesquisa!\n");
    }


    public void exibirMenu() {
        System.out.println("-=".repeat(30));
        System.out.println("                     Pesquisa DATAVALI");
        System.out.println("-=".repeat(30));
        for (int i = 0; i < getSistemas().size(); i++) {
            System.out.printf("[%d] %s\n", i + 1, getSistemas().get(i).getNome());
            getSistemas().get(i).setIndice(i + 1);
        }
        System.out.println("[0] Encerrar pesquisa");
        System.out.println("-=".repeat(30));
        System.out.print("Qual o melhor Sistema Operacional para uso em servidores? ");
    }


    public void exibirResultado() {
        System.out.println("-=".repeat(30));
        System.out.println("                   Resultado da Pesquisa");
        System.out.println("-=".repeat(30));
        System.out.printf("Número total de votos: %d\n", getPesquisa());
        for (SistemaOperacional so : getSistemas()) {
            System.out.printf("%-16s votos: %d  (%.1f%%)\n", so.getNome(), so.getVotos(), (so.getVotos() * 100.0)/getPesquisa());
        }
        System.out.println("-=".repeat(30));
    }


    public int getPesquisa() {
        return pesquisa;
    }

    public void setPesquisa(int pesquisa) {
        this.pesquisa = pesquisa;
    }

    public ArrayList<SistemaOperacional> getSistemas() {
        return sistemas;
    }

    public void setSistemas(ArrayList<SistemaOperacional> sistemas) {
        this.sistemas = sistemas;
    }
}
