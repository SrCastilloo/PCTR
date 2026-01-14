public class usoprodEscalaParalelo {

    public static void main(String[] args) throws Exception {

        double[] v1 =  new double[100000000];
        double[] v2 = new double[100000000];
        double resultado = 0.;


        for (int i = 0; i < 1e8; i++) {
            v1[i] = i+1;
        }

          for (int i = 0; i < 1e8; i++) {
            v2[i] = i+1;
        }

        
        prodEscalarParalelo h1 = new prodEscalarParalelo(0, 100000, 0, v1, v2);     
        prodEscalarParalelo h2 = new prodEscalarParalelo(100000, 200000, 1, v1, v2);     
        prodEscalarParalelo h3 = new prodEscalarParalelo(200000, 300000, 2, v1, v2);     
        prodEscalarParalelo h4 = new prodEscalarParalelo(300000, 400000, 3, v1, v2);     
        prodEscalarParalelo h5 = new prodEscalarParalelo(400000, 500000, 4, v1, v2);     
        prodEscalarParalelo h6 = new prodEscalarParalelo(500000, 600000, 5, v1, v2);     
        prodEscalarParalelo h7 = new prodEscalarParalelo(600000, 700000, 6, v1, v2);     
        prodEscalarParalelo h8 = new prodEscalarParalelo(700000, 800000, 7, v1, v2);     
        prodEscalarParalelo h9 = new prodEscalarParalelo(800000, 900000, 8, v1, v2);     
        prodEscalarParalelo h10 = new prodEscalarParalelo(900000, 1000000, 9, v1, v2);     


        Thread hebra1= new Thread(h1);
        Thread hebra2= new Thread(h2);
        Thread hebra3= new Thread(h3);
        Thread hebra4= new Thread(h4);
        Thread hebra5= new Thread(h5);
        Thread hebra6= new Thread(h6);
        Thread hebra7= new Thread(h7);
        Thread hebra8= new Thread(h8);
        Thread hebra9= new Thread(h9);
        Thread hebra10= new Thread(h10);


        long inicio = System.nanoTime();
        hebra1.start();
        hebra2.start();
        hebra3.start();
        hebra4.start();
        hebra5.start();
        hebra6.start();
        hebra7.start();
        hebra8.start();
        hebra9.start();
        hebra10.start();
        long fin = System.nanoTime();

        hebra1.join();
        hebra2.join();
        hebra3.join();
        hebra4.join();
        hebra5.join();
        hebra6.join();
        hebra7.join();
        hebra8.join();
        System.out.println("El tiempo que ha tardado en paralelo con 10 hebras es" + ((fin-inicio)/1e9));


    }
    
}
