import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de alunos:");
        int n = teclado.nextInt();

        double[] notas = new double[n];

        System.out.println("Digite as notas:");
        for(int i = 0; i < notas.length; i++) {
            notas[i] = teclado.nextDouble();
        }

        // Chamada das funções
        double maior = encontrarMaior(notas);
        double menor = encontrarMenor(notas);
        double media = calcularMedia(notas);
        int aprovados = contarAprovados(notas);

        // Exibição dos resultados
        System.out.println("Maior nota: " + maior);
        System.out.println("Menor nota: " + menor);
        System.out.println("Media da turma: " + media);
        System.out.println("Quantidade de aprovados: " + aprovados);

        teclado.close();
    }

    // Função para encontrar a maior nota
    public static double encontrarMaior(double[] notas) {
        double maior = notas[0];
        for (double nota : notas) {
            if (nota > maior) maior = nota;
        }
        return maior;
    }

    // Função para encontrar a menor nota
    public static double encontrarMenor(double[] notas) {
        double menor = notas[0];
        for (double nota : notas) {
            if (nota < menor) menor = nota;
        }
        return menor;
    }

    // Função para calcular a média
    public static double calcularMedia(double[] notas) {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }

    // Função para contar aprovados (nota >= 7.0)
    public static int contarAprovados(double[] notas) {
        int cont = 0;
        for (double nota : notas) {
            if (nota >= 7.0) cont++;
        }
        return cont;
    }
}