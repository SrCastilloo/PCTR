public class Uso_runnable {


    public static void main(String args[])
    {
        ClaseCualquiera objeto = new ClaseCualquiera();

        tareaRunnable h1 = new tareaRunnable(objeto, true);
        Thread hilo1= new Thread(h1);

        tareaRunnable h2 = new tareaRunnable(objeto, false);
        Thread hilo2= new Thread(h2);

        hilo1.start();
        hilo2.start();



       System.err.println("El estado final de la variable del objeto es: " + objeto.estado());


    }
    
}
