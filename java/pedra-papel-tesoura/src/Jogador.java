import java.util.Random;
import java.util.Scanner;



public class Jogador {

    private String nome;
    private boolean automatico;
    private int vitorias;
    private int empates;
    private int derrotas;
    private int jogada;

    public Jogador(String nome, boolean auto) {
        setNome(nome);
        setAutomatico(auto);
        setVitorias(0);
        setEmpates(0);
        setDerrotas(0);
    }

    public void fazerJogada() {
        if (isAutomatico()) {
            System.out.println("\nOk, vou fazer minha jogada ...\n");
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Random gerador = new Random();
            setJogada(gerador.nextInt(3) + 1);
        } else {
            Scanner scanner = new Scanner(System.in);
            Partida.exibirMenu();
            System.out.printf("%s, faça sua escolha: ", getNome());
            do {
                try {
                    int jogadaManual = Integer.parseInt(scanner.nextLine().trim());
                    if (Partida.validarJogada(jogadaManual)) {
                        setJogada(jogadaManual);
                        break;
                    }
                } catch (Exception e) {
                    System.out.println("Jogada Inválida, digite apenas números!");
                    continue;
                }
                System.out.println("Jogada fora do limite (1 - 3). Tente novamente! ");
            } while (true);
        }
    }

    public void vencer() {
        setVitorias(getVitorias() + 1);
    }

    public void empatar() {
        setEmpates(getEmpates() + 1);
    }

    public void perder() {
        setDerrotas(getDerrotas() + 1);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isAutomatico() {
        return automatico;
    }

    public void setAutomatico(boolean automatico) {
        this.automatico = automatico;
    }

    public int getJogada() {
        return jogada;
    }

    public void setJogada(int jogada) {
        this.jogada = jogada;
    }

    public int getVitorias() {
        return vitorias;
    }

    public void setVitorias(int vitorias) {
        this.vitorias = vitorias;
    }

    public int getEmpates() {
        return empates;
    }

    public void setEmpates(int empates) {
        this.empates = empates;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }
}

