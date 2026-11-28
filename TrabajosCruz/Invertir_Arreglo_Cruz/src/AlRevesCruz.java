public class AlRevesCruz {

    public static void main(String[] args) {
        int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};

        mostrarArreglo(numeros);
        invertirArreglo(numeros);
        mostrarArreglo(numeros);

        int pos20 = buscarNumero(numeros, 20);
        System.out.println("Posicion del 20: " + pos20);

        int pos99 = buscarNumero(numeros, 99);
        System.out.println("Posicion del 99: " + pos99);
    }

    public static void mostrarArreglo(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + " ");
        }
        System.out.println();
    }

    public static void invertirArreglo(int[] arreglo) {
        int fin = arreglo.length - 1;
        for (int i = 0; i < arreglo.length / 2; i++) {
            int aux = arreglo[i];
            arreglo[i] = arreglo[fin - i];
            arreglo[fin - i] = aux;
        }
    }

    public static int buscarNumero(int[] arreglo, int buscado) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == buscado) {
                return i + 1;
            }
        }
        return -1;
    }
}
