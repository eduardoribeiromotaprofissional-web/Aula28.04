public class App {
    //Nome: Eduardo Ribeiro Mota
    //Matricula: 1261947321
    public static int contarPares(int[] array) {
        int contador = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5, 6};

        int totalPares = contarPares(numeros);

        System.out.println("Quantidade de pares: " + totalPares);
    }
}
