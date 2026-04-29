import java.util.Scanner;
    //Nome: Eduardo Ribeiro Mota
    //Matricula: 1261947321

public class App {

    //exibir as notas
    public static void exibirNotas(double[] notas) {
        System.out.println("--- Notas da Turma ---");

        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Aluno %d: %.1f\n", i + 1, notas[i]);
        }
    }

    //calcular a média
    public static double calcularMedia(double[] notas) {
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }
        

        return (double) soma / notas.length;
    }

    // Função para encontrar a maior nota
    public static double encontrarMaior(double[] notas) {
        double maior = notas[0];

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }
        }

        return maior;
    }

    //contar aprovados
    public static int contarAprovados(double[] notas) {
        int contador = 0;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 6.0) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[5];

        System.out.println("=== Sistema de Notas ===");

        //Ler as notas
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a nota do aluno " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        //Exibir notas
        exibirNotas(notas);

        //Média
        double media = calcularMedia(notas);
        System.out.printf("Média da turma: %.2f\n", media);

        //Maior nota
        double maior = encontrarMaior(notas);
        System.out.printf("Maior nota: %.1f\n", maior);

        //Aprovados
        int aprovados = contarAprovados(notas);
        System.out.println("Alunos aprovados: " + aprovados);

        scanner.close();
    }
}
