public class App {
    //Nome: Eduardo Ribeiro Mota
    //Matricula: 1261947321
    
    public static void imprimirArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }
    }

    public static void main(String[] args) {
        
        int[] numeros = {10, 20, 30, 40, 50};

        // Chamada da função
        imprimirArray(numeros);
    }
}
