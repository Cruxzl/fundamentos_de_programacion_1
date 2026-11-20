import java.util.Scanner;

public class Calificaciones_Con_Arreglos {

    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        int[] calif = pedirCalif(teclado);
        verCalif(calif);
        int pasan = contarPasan(calif);
        int noPasan = contarNoPasan(calif);
        verTodo(calif, pasan, noPasan);
    }

    public static int[] pedirCalif(Scanner teclado) {
        int[] datos = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Calificacion del alumno " + (i + 1) + ": ");
            int n = teclado.nextInt();

            while (n < 0 || n > 100) {
                System.out.print("Solo del 0 al 100. Alumno " + (i + 1) + ": ");
                n = teclado.nextInt();
            }

            datos[i] = n;
        }

        return datos;
    }

    public static void verCalif(int[] datos) {
        System.out.println("\nCalificaciones:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + datos[i]);
        }
    }

    public static int contarPasan(int[] datos) {
        int total = 0;
        for (int i = 0; i < 10; i++) {
            if (datos[i] >= 70) {
                total++;
            }
        }
        return total;
    }

    public static int contarNoPasan(int[] datos) {
        int total = 0;
        for (int i = 0; i < 10; i++) {
            if (datos[i] < 70) {
                total++;
            }
        }
        return total;
    }

    public static void verTodo(int[] datos, int pasan, int noPasan) {
        System.out.println("\nResumen:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + datos[i]);
        }
        System.out.println("Aprobados: " + pasan);
        System.out.println("Reprobados: " + noPasan);
    }
}