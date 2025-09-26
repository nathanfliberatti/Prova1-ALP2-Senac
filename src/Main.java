import java.util.Arrays;
import java.util.Scanner;

public class Main {

    static int tamanho = 0;
    static int TAMANHO_MAX = 5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Piloto[] pilotos = {new Piloto("Joao", "equipe 1", 18, 19, 100),
                new Piloto("Maria", "equipe 2", 19, 20, 50),
                new Piloto("Henrique", "equipe 3", 20, 21, 120),
                new Piloto("Joana", "equipe 4", 21, 23, 80),
                new Piloto("Pedro", "equipe 5", 22, 25, 75)};

        ordenarPorMaiorPontuacao(pilotos);

        for(Piloto p : pilotos) {
            enqueue(pilotos, p);
        }

        System.out.println(Arrays.toString(pilotos));
    }

    static void ordenarPorMaiorPontuacao(Piloto[] pilotos) {
        for(int i = 0; i < pilotos.length; i++) {

            boolean estaOrdenado = true;

            for(int j = 0; j < pilotos.length - 1 - i; j++) {
                if (pilotos[j].getPontos() < pilotos[j+1].getPontos()) {
                    Piloto aux = pilotos[j];
                    pilotos[j] = pilotos[j+1];
                    pilotos[j+1] = aux;
                    estaOrdenado = false;
                }
            }
            if (estaOrdenado) {
                break;
            }
        }
    }

    static void enqueue(Piloto[] pilotos, Piloto piloto) {
        if (tamanho == TAMANHO_MAX) {
            throw new IllegalArgumentException("O grid está cheio");
        }
        pilotos[tamanho++] = piloto;
    }
}