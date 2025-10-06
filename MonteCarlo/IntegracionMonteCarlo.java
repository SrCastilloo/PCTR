public class IntegracionMonteCarlo
{
    public static void MonteCarlo(int n)
    {
        double contadorexitos=0;

        for(int i=0;i < n;i++)
        {
            double coordx = Math.random(); 
            double coordy= Math.random();

            if(coordy<= Math.sin(coordx))
                contadorexitos++;
        }

        System.out.println("Integral aproximada: " + contadorexitos/n);

    }




    public static void main(String[] args) {
        

        int numero = Integer.valueOf(args[0]).intValue();


        MonteCarlo(numero);

    }


}


