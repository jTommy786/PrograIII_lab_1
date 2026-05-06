import java.util.Scanner;
import java.util.Arrays;

public class Main {
    static class ResultadoBusqueda {
        int indice;
        int pasos;
        long tiempo;
        boolean encontrado;

        ResultadoBusqueda(int indice, int pasos, long tiempo, boolean encontrado) {
            this.indice = indice;
            this.pasos = pasos;
            this.tiempo = tiempo;
            this.encontrado = encontrado;
        }
    }

    // Método para búsqueda lineal
    static ResultadoBusqueda busquedaLineal(int[] array, int objetivo) {
        long inicio = System.nanoTime();
        int pasos = 0;

        for (int i = 0; i < array.length; i++) {
            pasos++;
            if (array[i] == objetivo) {
                long fin = System.nanoTime();
                long tiempoTranscurrido = (fin - inicio) / 1000; // Convertir a microsegundos
                return new ResultadoBusqueda(i, pasos, tiempoTranscurrido, true);
            }
        }

        long fin = System.nanoTime();
        long tiempoTranscurrido = (fin - inicio) / 1000;
        return new ResultadoBusqueda(-1, pasos, tiempoTranscurrido, false);
    }

    // Método para búsqueda binaria
    static ResultadoBusqueda busquedaBinaria(int[] array, int objetivo) {
        long inicio = System.nanoTime();
        int pasos = 0;
        int izquierda = 0;
        int derecha = array.length - 1;

        while (izquierda <= derecha) {
            pasos++;
            int medio = izquierda + (derecha - izquierda) / 2;

            if (array[medio] == objetivo) {
                long fin = System.nanoTime();
                long tiempoTranscurrido = (fin - inicio) / 1000;
                return new ResultadoBusqueda(medio, pasos, tiempoTranscurrido, true);
            } else if (array[medio] < objetivo) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }

        long fin = System.nanoTime();
        long tiempoTranscurrido = (fin - inicio) / 1000;
        return new ResultadoBusqueda(-1, pasos, tiempoTranscurrido, false);
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Solicitar tamaño del array
        System.out.println("---------------------------------------------------");
        System.out.println("  ALGORITMOS DE BUSQUEDA: LINEAL Y BINARIA     ");
        System.out.println("---------------------------------------------------\n");

        System.out.print("¿Cual es el tamaño del array? ");
        int tamaño = scanner.nextInt();

        // Validar tamaño
        if (tamaño <= 0) {
            System.out.println("Error: El tamaño debe ser mayor a 0");
            scanner.close();
            return;
        }

        // Generar array con números aleatorios
        int[] arrayOriginal = new int[tamaño];
        System.out.println("\nSe han generado " + tamaño + " numeros aleatorios (0-999)");
        for (int i = 0; i < tamaño; i++) {
            arrayOriginal[i] = (int) (Math.random() * 1000);
        }

        // Solicitar número a buscar
        System.out.print("¿Que numero deseas buscar? ");
        int objetivo = scanner.nextInt();

        //Crear copia ordenada para búsqueda binaria
        int[] arrayOrdenado = arrayOriginal.clone();
        Arrays.sort(arrayOrdenado);

        

        // Realizar búsqueda lineal
        ResultadoBusqueda resultadoLineal = busquedaLineal(arrayOriginal, objetivo);
        
        //Realizar búsqueda binaria
        ResultadoBusqueda resultadoBinaria = busquedaBinaria(arrayOrdenado, objetivo);
        

        //Resumen de búsqueda
        
        if (resultadoLineal.encontrado) {
            System.out.println("\n|     EL NUMERO " + objetivo + " FUE ENCONTRADO EN EL ARRAY   |");

            System.out.println("\n--------------------------------------------------");
            System.out.println("               COMPARACION FINAL                ");
            System.out.println("---------------------------------------------------");
            System.out.println("\nBusqueda Lineal:");
            System.out.println("  - Pasos: " + resultadoLineal.pasos);
            System.out.println("  - Tiempo: " + resultadoLineal.tiempo + " microsegundos");

            System.out.println("\nBusqueda Binaria:");
            System.out.println("  - Pasos: " + resultadoBinaria.pasos);
            System.out.println("  - Tiempo: " + resultadoBinaria.tiempo + " microsegundos");

            
        } else {
            System.out.println("|    EL NUMERO " + objetivo + " NO ESTA EN EL ARRAY         |");
        }
        

        
    }
}
