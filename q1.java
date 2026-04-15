import java.util.Scanner;

public class q1 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Digite a quantidade de dias que deseja analisar: ");
        int n = teclado.nextInt();
        
        int[] consumos = new int[n];
        
        System.out.println("Agora, digite os " + n + " valores de consumo:");
        for(int i = 0; i < n; i++) {
            consumos[i] = teclado.nextInt();
        }

        // Chamada das funções para processar os dados
        int soma = calcularSoma(consumos);
        double media = calcularMedia(soma, n);
        int diasAcima = contarDiasAcimaDaMedia(consumos, media);

        // Exibição dos resultados
        System.out.println("Consumo total: " + soma);
        System.out.println("Consumo medio: " + media);
        System.out.println("Dias acima da media: " + diasAcima);

        teclado.close();
    }

    // Função simples para calcular a soma total
    public static int calcularSoma(int[] vetor) {
        int total = 0;
        for (int valor : vetor) {
            total += valor;
        }
        return total;
    }

    // Função simples para calcular a média
    public static double calcularMedia(int soma, int n) {
        if (n == 0) return 0;
        return (soma * 1.0) / n;
    }

    // Função para contar quantos dias ficaram acima da média
    public static int contarDiasAcimaDaMedia(int[] vetor, double media) {
        int contagem = 0;
        for (int valor : vetor) {
            if (valor > media) {
                contagem++;
            }
        }
        return contagem;
    }
}