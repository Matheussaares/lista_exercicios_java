import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de produtos:");
        int n = teclado.nextInt();

        double[] precos = new double[n];

        System.out.println("Digite os precos atuais:");
        for(int i = 0; i < precos.length; i++) {
            precos[i] = teclado.nextDouble();
        }

        System.out.println("Digite o percentual de reajuste:");
        int p = teclado.nextInt();

        // Cálculo do total antes usando função
        double totalAntes = calcularSomaVetor(precos);
        
        double totalDepois = 0;
        System.out.println("\nNovos precos:");
        for(int i = 0; i < precos.length; i++) {
            // Chamada da função para calcular o reajuste
            double novoPreco = aplicarReajuste(precos[i], p);
            totalDepois += novoPreco;
            System.out.printf("%.2f ", novoPreco);
        }
        
        System.out.println();
        System.out.printf("Total antes do reajuste: %.2f\n", totalAntes);
        System.out.printf("Total depois do reajuste: %.2f\n", totalDepois);

        teclado.close();
    }

    // Função para aplicar o reajuste percentual em um valor
    public static double aplicarReajuste(double precoOriginal, int percentual) {
        return precoOriginal + (precoOriginal * percentual / 100.0);
    }

    // Função para calcular a soma de todos os elementos de um vetor
    public static double calcularSomaVetor(double[] vetor) {
        double soma = 0;
        for (double valor : vetor) {
            soma += valor;
        }
        return soma;
    }
}