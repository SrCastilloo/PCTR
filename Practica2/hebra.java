public class hebra extends Thread
{
    public static int n = 0;
    private String tipo;

    public hebra(String tipo){
        this.tipo=tipo;
    }

    public void  incrementa() {n++;}
    public void decrementa() {n--;}


    @Override
    public void run()
    {
        if(this.tipo.equalsIgnoreCase("AUMENTA"))
        {
            for (int i = 0; i < 100000; i++) {
                incrementa();
            }

        }
           

        else
        {
            for (int i = 0; i < 100000; i++) {
                decrementa();
            }
        }
    }
}



