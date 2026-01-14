import java.util.Random;

public class usomatVectorConcurrente {


    public static void main(String[] args)throws Exception {
        
        double[][] matriz = new double[1000][1000];
        double[] vector = new double[1000];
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

        matVectorConcurrente h1 = new matVectorConcurrente(0, 167, matriz, vector);
        matVectorConcurrente h2 = new matVectorConcurrente(167, 334, matriz, vector);
        matVectorConcurrente h3 = new matVectorConcurrente(334, 501, matriz, vector);
        matVectorConcurrente h4 = new matVectorConcurrente(501, 668, matriz, vector);
        matVectorConcurrente h5 = new matVectorConcurrente(668, 835, matriz, vector);
        matVectorConcurrente h6 = new matVectorConcurrente(835, 1000, matriz, vector);

        Thread hebra1= new Thread(h1);
        Thread hebra2= new Thread(h2);
        Thread hebra3= new Thread(h3);
        Thread hebra4= new Thread(h4);
        Thread hebra5= new Thread(h5);
        Thread hebra6= new Thread(h6);
        long inicio= System.nanoTime();

        hebra1.start();
        hebra2.start();
        hebra3.start();
        hebra4.start();
        hebra5.start();
        hebra6.start();

        hebra1.join();
        hebra2.join();
        hebra3.join();
        hebra4.join();
        hebra5.join();
        hebra6.join();

        long fin= System.nanoTime();



        System.out.println("El tiempo que tarda con 6 hebras es: " + ((fin-inicio)/1e9));


    }
    
}
