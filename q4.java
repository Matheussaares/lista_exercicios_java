import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Digite a quantidade de codigos armazenados:");
        int n = teclado.nextInt();

        int[] codigos = new int[n];

        System.out.println("Digite os codigos:");
        for(int i = 0; i < codigos.length; i++) {
            codigos[i] = teclado.nextInt();
        }

        System.out.println("Digite o codigo procurado:");
        int x = teclado.nextInt();

        // Chamada da função de busca
        int posicao = buscarCodigo(codigos, x);

        System.out.println();
        if(posicao != -1) {
            System.out.println("Codigo encontrado");
            System.out.println("Primeira posicao: " + posicao);
        } else {
            System.out.println("Codigo nao encontrado");
        }

        teclado.close();
    }

    // Função para buscar um código no vetor e retornar o índice (ou -1 se não achar)
    public static int buscarCodigo(int[] vetor, int alvo) {
        for(int i = 0; i < vetor.length; i++) {
            if(vetor[i] == alvo) {
                return i; // Retorna a posição assim que encontra
            }
        }
        return -1; // Retorna -1 caso percorra tudo e não encontre
    }
}