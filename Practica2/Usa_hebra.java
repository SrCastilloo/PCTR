public class Usa_hebra
{

    static void main(String args[]) throws Exception
    {
        /* 
        hebra h1 = new hebra();
        hebra h2 = new hebra();

        for (int i = 0; i < 1000; i++) {
                h1.incrementa();
        }

        for (int i = 0000; i < 10000; i++) {
            h2.decrementa();
        }
        */

        hebra h1= new hebra("AUMENTA");
        hebra h2= new hebra("DECREMENTA");
        h1.start();
        h2.start();

        h1.join();
        h2.join();


        System.err.println("El resultado final de la variable n es: " + h1.n);

    }




}