public class matVectorConcurrente implements Runnable {
    
    static double resultado[] = new double[1000];
    double[][] matriz;
    double[] vector;
    int inicio,fin;


    public matVectorConcurrente(int inicio, int fin, double[][] matriz, double [] vector)
    {
        this.matriz=matriz;
        this.vector=vector;
        this.inicio = inicio;
        this.fin = fin;
    }


    @Override
    public void run()
    {
        for(int i= inicio;i<fin;i++)
        {
            for(int j= 0; j<1000;j++)
            {   
                resultado[i] = resultado[i] + (matriz[i][j] * vector[j]);
            }
        }
    }


}
