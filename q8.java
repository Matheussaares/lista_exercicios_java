import java.util.Scanner;

public class q8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de alunos (linhas) e a quantidade de avaliacoes (colunas):");
        int l = teclado.nextInt();
        int c = teclado.nextInt();

        double[][] notas = new double[l][c];

        System.out.println("Digite as notas:");
        for (int i = 0; i < l; i++) {
            for (int j = 0; j < c; j++) {
                notas[i][j] = teclado.nextDouble();
            }
        }

        System.out.println();
        
        // Chamada das funções de processamento
        int aprovados = processarMediasAlunos(notas, l, c);
        processarMediasAvaliacoes(notas, l, c);

        System.out.println("Quantidade de alunos aprovados: " + aprovados);

        teclado.close();
    }

    // Função para calcular e mostrar a média de cada aluno (linhas)
    public static int processarMediasAlunos(double[][] matriz, int linhas, int colunas) {
        int contAprovados = 0;
        for (int i = 0; i < linhas; i++) {
            double soma = 0;
            for (int j = 0; j < colunas; j++) {
                soma += matriz[i][j];
            }
            double media = soma / colunas;
            System.out.printf("Media do aluno %d: %.2f\n", i, media);
            
            if (media >= 7.0) {
                contAprovados++;
            }
        }
        return contAprovados;
    }

    // Função para calcular e mostrar a média de cada avaliação (colunas)
    public static void processarMediasAvaliacoes(double[][] matriz, int linhas, int colunas) {
        for (int j = 0; j < colunas; j++) {
            double soma = 0;
            for (int i = 0; i < linhas; i++) {
                soma += matriz[i][j];
            }
            double media = soma / linhas;
            System.out.printf("Media da avaliacao %d: %.2f\n", j, media);
        }
    }
}