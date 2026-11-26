public class LaCurva {

    public static void main(String[] args) {
        int[] calificaciones = {55, 68, 72, 90, 61, 98, 45, 77, 83, 59};

        System.out.println("---- Actualizacion de Valores - La Curva - Cruz ----");
        System.out.println("-- Calificaciones Originales --");
        mostrarCalificaciones(calificaciones);

        aplicarCurva(calificaciones);

        System.out.println("\n-- Calificaciones Despues de La Curva (+5) --");
        mostrarCalificaciones(calificaciones);

        int aprobados = contarAprobados(calificaciones);
        System.out.println("\nAlumnos Aprobados (70 o mas): " + aprobados);
    }

    public static void mostrarCalificaciones(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("Alumno " + (i + 1) + ": " + arreglo[i]);
        }
    }

    public static void aplicarCurva(int[] arreglo) {
        for (int i = 0; i < arreglo.length; i++) {
            int nuevaCalificacion = arreglo[i] + 5;
            if (nuevaCalificacion > 100) {
                nuevaCalificacion = 100;
            }
            arreglo[i] = nuevaCalificacion;
        }
    }

    public static int contarAprobados(int[] arreglo) {
        int contador = 0;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] >= 70) {
                contador++;
            }
        }
        return contador;
    }
}