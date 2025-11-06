#include <iostream>
#include <limits>

using namespace std;

int main() {

    const char escolhas[3][8] = {
        "Pedra",
        "Papel",
        "Tesoura"
    };

    int jogador = 0;
    int computador;
    int vitorias = 0;
    int derrotas = 0;
    int empates = 0;
    bool jogarNovamente = false;
    bool respostaOK = false;
    char simNao;

    srand(time(nullptr));

    cout << "Vamos brincar de Pedra - Papel - e - Tesoura?\n\n";

    do {
        cout << "Ok, vou fazer minha escolha!\n\n";

        computador = rand() % 3 + 1;

        cout << "Sua vez de escolher\n";
        cout << "[1] Pedra\n";
        cout << "[2] Papel\n";
        cout << "[3] Tesoura\n";

        do {
            cout << "Digite um dos números acima: ";
            cin >> jogador;
            cin.ignore(numeric_limits<streamsize>::max(), '\n');
        } while (jogador < 1 || jogador > 3);

        if (jogador == computador) {
            printf("Empatou! ");
            empates++;
        } else {
            if (jogador == 1 && computador == 3 ||
                jogador == 2 && computador == 1 ||
                jogador == 3 && computador == 2) {
                printf("Você venceu! ");
                vitorias++;
                } else {
                    printf("Você perdeu! ");
                    derrotas++;
                }
        }

        cout << "Eu escolhi " << escolhas[computador - 1];
        cout << ", você escolheu " << escolhas[jogador - 1] << ".\n\n";

        cout << "-=-=- Placar -=-=-\n";
        cout << "Jogador \t" << vitorias << "\n";
        cout << "Computador \t" << derrotas << "\n";
        cout << "Empates \t" << empates << "\n";

        do {
            simNao = ' ';
            cout << "\nQuer jogar novamente? [S/N] ";
            cin >> simNao;
            cin.ignore(numeric_limits<streamsize>::max(), '\n');
            switch (simNao) {
                case 's':
                case 'S':
                    cout << "Vamos continuar jogando!!!\n\n";
                    jogarNovamente = true;
                    respostaOK = true;
                    break;

                case 'n':
                case 'N':
                    cout << "Foi muito divertido, até logo!\n";
                    jogarNovamente = false;
                    respostaOK = true;
                    break;

                default:
                    cout << "Digite S ou N.";
                    respostaOK = false;
            }

        } while (!respostaOK);

    } while (jogarNovamente);

    return 0;
}