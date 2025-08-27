public class Programa1_Busqueda2D {

    public static void main(String[] args) {
        int[][] matriz = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        int valorBuscado = 50;
        int[] posicion = buscarValor(matriz, valorBuscado);

        if (posicion[0] != -1) {
            System.out.println("Valor encontrado en la posición: [" + posicion[0] + ", " + posicion[1] + "]");
        } else {
            System.out.println("Valor no encontrado en la matriz.");
        }
    }

    public static int[] buscarValor(int[][] matriz, int valor) {
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int columna = 0; columna < matriz[fila].length; columna++) {
                if (matriz[fila][columna] == valor) {
                    return new int[]{fila, columna};
                }
            }
        }
        return new int[]{-1, -1};
    }
}
