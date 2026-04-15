import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de atletas:");
        int n = teclado.nextInt();

        double[] tempos = new double[n];

        System.out.println("Digite os tempos (em segundos):");
        for (int i = 0; i < tempos.length; i++) {
            tempos[i] = teclado.nextDouble();
        }

        // Chamada das funções
        double melhor = encontrarMelhorTempo(tempos);
        double pior = encontrarPiorTempo(tempos);

        System.out.println();
        System.out.println("Melhor tempo: " + melhor);
        System.out.println("Pior tempo: " + pior);
        
        ordenarEExibirTop3(tempos);

        teclado.close();
    }

    public static double encontrarMelhorTempo(double[] tempos) {
        double melhor = tempos[0];
        for (double t : tempos) {
            if (t < melhor) melhor = t;
        }
        return melhor;
    }

    public static double encontrarPiorTempo(double[] tempos) {
        double pior = tempos[0];
        for (double t : tempos) {
            if (t > pior) pior = t;
        }
        return pior;
    }

    // Função para ordenar manualmente (Bubble Sort) e exibir o Top 3
    public static void ordenarEExibirTop3(double[] tempos) {
        double[] copia = tempos.clone();
        int n = copia.length;

        // Algoritmo de ordenação manual
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (copia[j] > copia[j + 1]) {
                    // Troca os elementos de lugar
                    double temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }

        System.out.println("Tres melhores tempos:");
        for (int i = 0; i < 3 && i < copia.length; i++) {
            System.out.print(copia[i] + " ");
        }
        System.out.println();
    }
}