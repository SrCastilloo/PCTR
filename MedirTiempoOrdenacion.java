import java.util.Arrays;
import java.util.Random;

public class MedirTiempoOrdenacion {

    public static void main(String[] args) {
        int n = 1000;
        double[] vector = new double[n];
        Random rand = new Random();

        // Llenar el vector con valores aleatorios
        for (int i = 0; i < n; i++) {
            vector[i] = rand.nextDouble() * 1000; // valores entre 0 y 1000
        }

        // Medir el tiempo de inicio
        long inicio = System.nanoTime();

        // Ordenar el vector
        Arrays.sort(vector);

        // Medir el tiempo de fin
        long fin = System.nanoTime();

        // Calcular duración
        long duracion = fin - inicio;

        // Mostrar resultados
        System.out.println("Vector de " + n + " elementos ordenado correctamente.");
        System.out.println("Tiempo de ejecución: " + duracion + " nanosegundos");
        System.out.println("Equivalente a: " + (duracion / 1_000_000.0) + " milisegundos");
    }
}
