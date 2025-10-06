import java.util.Scanner;

public class Newtonv2
{
    public static void newtonv2(double x0, int iteraciones)
    {   
        double xn= x0;
        
        for(int i=0;i<iteraciones;i++)
        {
            if(2*xn!=0)
            {
                double xn1= xn- (( xn*xn -5) / (2*xn));
                System.out.println("Iteracion "+ i + " Aproximacion: " + xn1);
                xn=xn1;
            }


        }

        System.out.println("Resultado: "+xn);
    }



    public static void main(String[] args) {

        Scanner es=new Scanner(System.in);

        System.out.println("Introduce la aproximación inicial \n");
        double num= es.nextDouble();

        System.out.println("Introduce el número de iteraciones: \n ");
        int it= es.nextInt();
        
        System.out.println("Leyendo cadena desde el teclado... \n");
        String s=es.next();

        System.out.print(s);


        newtonv2(num, it);

        es.close();
    }


}