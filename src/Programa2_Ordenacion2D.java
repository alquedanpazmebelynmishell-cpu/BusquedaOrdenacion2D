import java.util.Arrays;

public class Programa2_Ordenacion2D {

    public static void main(String[] args) {
        int[][] matriz = {
            {3, 5, 1},
            {8, 6, 4},
            {9, 7, 2}
        };

        int filaAOrdenar = 1;

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        ordenarFila(matriz, filaAOrdenar);

        System.out.println("\nMatriz con la fila " + filaAOrdenar + " ordenada:");
        imprimirMatriz(matriz);
    }

    public static void ordenarFila(int[][] matriz, int fila) {
        Arrays.sort(matriz[fila]);
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + " ");
            }
            System.out.println();
        }
    }
}
