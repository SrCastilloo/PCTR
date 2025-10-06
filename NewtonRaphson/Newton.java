import java.util.Scanner;

public class Newton
{
    public static void newton(double x0, int iteraciones)
    {   
        double xn= x0;
        
        for(int i=0;i<iteraciones;i++)
        {
            if(-Math.sin(xn) -  3*Math.pow(xn,2) !=0)
            {
                double xn1= xn- ((Math.cos(xn)- Math.pow(xn,3)) / (-Math.sin(xn) -  3*Math.pow(xn,2)));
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


        newton(num, it);

        es.close();
    }


}