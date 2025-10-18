public class tareaRunnable implements Runnable {

    ClaseCualquiera objeto;
    boolean est;
    

    public tareaRunnable(ClaseCualquiera objeto, boolean  est) {
        this.objeto = objeto;
        this.est = est;
    }


    @Override
    public void run()
    {
       if(est)
       {
            for (int i = 0; i < 1e6; i++) {
                objeto.incrementa();
            }
       }

       else
       {
            for (int i = 0; i < 1e6; i++) {
                objeto.decrementa();
            }
       }
    }

    
}
