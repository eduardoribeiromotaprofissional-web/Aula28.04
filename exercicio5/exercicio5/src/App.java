public class App {
    //Nome: Eduardo Ribeiro Mota
    //Matricula: 1261947321

    public static double calcularMedia(int[] numeros) {
        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }

        double media = (double) soma / numeros.length;

        return media;
    }

    public static void main(String[] args) {
        int[] numeros = {5, 10, 15, 20};

        double media = calcularMedia(numeros);

        System.out.printf("Média: %.2f", media);
    }
}
