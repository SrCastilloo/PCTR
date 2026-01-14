public class prodEscalar {
    
    public static void main(String[] args) {
        
        double[] v1 =  new double[100000000];
        double[] v2 = new double[100000000];
        double resultado = 0.;


        for (int i = 0; i < 1e8; i++) {
            v1[i] = i+1;
        }

          for (int i = 0; i < 1e8; i++) {
            v2[i] = i+1;
        }

        long inicio = System.nanoTime();

        for (int i = 0; i < 1e6; i++) {
            resultado += v1[i]*v2[i];
        }

        long fin = System.nanoTime();

        System.out.println("Tiempo tardado en secuencial: " + ((fin-inicio)/1e9));


    }




}
