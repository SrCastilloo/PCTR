import java.util.*;

public class XK extends Thread {

  // Array estático de un millón de elementos tipo double
  static double[] data = new double[1000000];

  // Escalar que se usará para multiplicar los valores del array
  double escalar = 2;

  // Límites de inicio y fin para que cada hilo procese una parte del array
  int inicio;
  int fin;

  /**
   * Constructor de la clase XK.
   * Recibe los índices de inicio y fin del segmento del array que procesará este hilo.
   */
  public XK(int ini, int fin) {
    this.inicio = ini;
    this.fin = fin;
  }

  /**
   * Método run() sobrescrito de la clase Thread.
   * Multiplica por el escalar todos los elementos del array comprendidos entre inicio y fin.
   */
  public void run() {
    for (int i = inicio; i <= fin; i++)
      data[i] = data[i] * escalar;
  }

  /**
   * Método principal del programa.
   * 1. Inicializa el array con valores aleatorios entre 0 y 1.
   * 2. Crea 4 hilos, cada uno encargado de una cuarta parte del array.
   * 3. Inicia la ejecución de los hilos.
   * 4. Espera a que todos los hilos terminen (join).
   * 5. Muestra el contenido del array antes y después de la multiplicación.
   */
  public static void main(String[] args)
      throws Exception {

    // Rellena el array con números aleatorios
    for (int i = 0; i < data.length; i++)
      data[i] = Math.random();

    // Muestra el array original
    System.out.println(Arrays.toString(data));

    // Crea 4 hilos, cada uno procesa una cuarta parte del array
    XK h1 = new XK(0, 249999);
    XK h2 = new XK(250000, 499999);
    XK h3 = new XK(500000, 749999);
    XK h4 = new XK(750000, 1000000); 

    // Inicia los 4 hilos
    h1.start();
    h2.start();
    h3.start();
    h4.start();

    // Espera a que todos los hilos terminen antes de continuar
    h1.join();
    h2.join();
    h3.join();
    h4.join();

    // Muestra el array después de ser modificado por los hilos
    System.out.println(Arrays.toString(data));
  }
}
