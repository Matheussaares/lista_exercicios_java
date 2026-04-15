import java.util.Scanner;

public class q20 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de cidades (linhas) e dias (colunas):");
        int l = teclado.nextInt();
        int c = teclado.nextInt();

        int[][] matriz = new int[l][c];

        System.out.println("Digite as temperaturas:");
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                matriz[i][j] = teclado.nextInt();
            }
        }

        System.out.println("Digite a temperatura de referencia k:");
        int k = teclado.nextInt();

        // Chamada da função que processa a maior sequência
        processarMaiorSequenciaCalor(matriz, l, c, k);

        teclado.close();
    }

    // Função para encontrar e exibir detalhes da maior sequência consecutiva acima de k
    public static void processarMaiorSequenciaCalor(int[][] matriz, int l, int c, int k) {
        int maiorComprimentoGlobal = 0;
        int linhaDaMaior = 0;
        int indiceInicialGlobal = 0;
        int indiceFinalGlobal = 0;

        for (int i = 0; i < l; i++) {
            int comprimentoAtual = 0;
            int inicioTemporario = 0;

            for (int j = 0; j < c; j++) {
                if (matriz[i][j] > k) {
                    // Se a sequência está começando agora, marca o início
                    if (comprimentoAtual == 0) {
                        inicioTemporario = j;
                    }
                    comprimentoAtual++;

                    // Atualiza os recordes globais se a sequência atual for a maior até agora
                    if (comprimentoAtual > maiorComprimentoGlobal) {
                        maiorComprimentoGlobal = comprimentoAtual;
                        linhaDaMaior = i;
                        indiceInicialGlobal = inicioTemporario;
                        indiceFinalGlobal = j;
                    }
                } else {
                    // Se a temperatura baixou de k, reseta a contagem
                    comprimentoAtual = 0;
                }
            }
        }

        exibirResultados(k, maiorComprimentoGlobal, linhaDaMaior, indiceInicialGlobal, indiceFinalGlobal);
    }

    // Função auxiliar para organizar a saída dos dados
    public static void exibirResultados(int k, int comp, int linha, int inicio, int fim) {
        System.out.println();
        System.out.println("Maior sequencia acima de " + k + ": " + comp);
        System.out.println("Linha da sequencia: " + linha);
        System.out.println("Indice inicial: " + inicio);
        System.out.println("Indice final: " + fim);
    }
}