public class App {
    //Nome: Eduardo Ribeiro Mota
    //Matricula: 1261947321
    public static int encontrarMaior(int[] array) {
        int maior = array[0];

        for (int i = 0; i < array.length; i++) {
            if (array[i] > maior) {
                maior = array[i];
            }
        }

        return maior;
    }

    public static void main(String[] args) {
        int[] numeros = {4, 7, 2, 9, 1};

        int maiorValor = encontrarMaior(numeros);

        System.out.println("Maior valor: " + maiorValor);
    }
}