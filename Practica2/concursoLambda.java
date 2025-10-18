public class concursoLambda {

    static int n = 0;


    public static void main(String[] args) throws Exception {
        



        Thread hilo1 = new Thread( () -> {

            for(int i = 0; i<1000000;i++)
            {
                n++;

            }
        });
        Thread hilo2 = new Thread( () -> {

            for(int i = 0; i<1000000;i++)
            {
                n--;

            }




        });

        hilo1.start();
        hilo2.start();

        hilo1.join();
        hilo2.join();

        System.out.println("El valor de n es: "+n);

    }

}
