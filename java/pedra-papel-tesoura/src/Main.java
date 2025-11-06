public class Main {
    public static void main(String[] args) {

        System.out.println();
        System.out.println("-=".repeat(21));
        System.out.println("Vamos brincar de Pedra - Papel - Tesoura?");
        System.out.println("-=".repeat(21));

        Jogador computador = new Jogador("Mariana", false);
        Jogador usuario = new Jogador("Marcus", false);
        Partida partida = new Partida(computador, usuario);

        partida.jogar();

        System.out.println("\nFoi muito divertido, até logo!");
    }
}