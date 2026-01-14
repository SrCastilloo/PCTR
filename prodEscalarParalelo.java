public class prodEscalarParalelo  implements Runnable{

   static double[] resultado = new double[10];
   int limiteinferior,limitesuperior,posicion;
    double[] a,b;


   public prodEscalarParalelo(int limiteinferior, int limitesuperior, int posicion,double[] a, double[]b)
   {
    this.limiteinferior = limiteinferior;
    this.limitesuperior = limitesuperior;
    this.posicion = posicion;
    this.a=a;
    this.b=b;
   }

    @Override
    public void run()
    {   
        for(int i=limiteinferior;i<limitesuperior;i++)
        {
            resultado[posicion] = (a[i] * b[i]) + resultado[posicion];
        }
    }
}
