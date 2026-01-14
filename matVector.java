
import java.util.Random;

public class matVector {


    public static void main(String[] args) {
        
        double[][] matriz = new double[1000][1000];
        double[] vector = new double[1000];
        double[] resultado = new double[1000];
        Random numeroAleatorio = new Random();
        
      


        for (int i = 0; i < 1000; i++) {
            for(int j= 0; j<1000;j++)
            {
                matriz[i][j]=numeroAleatorio.nextDouble();
            }
        }

        for (int i = 0; i < 1000; i++) {
            vector[i]= numeroAleatorio.nextDouble();
        }

        long inicio= System.nanoTime();
        for(int i = 0;i<1000;i++)
        {
            for(int j= 0; j<1000;j++)
            {
                resultado[i] = (matriz[i][j] * vector[j]) + resultado[i];
            }
        }

        long fin= System.nanoTime();

        System.out.println("El tiempo que ha tardado el algoritmo secuencial es: " + ((fin-inicio)/1e9));
    }
    
}
