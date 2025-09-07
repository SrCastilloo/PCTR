public class App {
    public static void main(String[] args) throws Exception {
        int a=3;
        int b=5;

        int c= Calcular.suma((a), b);
        System.out.println("El resultado de la suma es: "+c);
        System.out.println("Hello, World!");


        try {
            Persona p= new Persona("");
            System.out.println(p.obtenerNombre());
        } catch (Exception e) {
            System.out.println(e);
        }


        try {
            Coche co = new Coche("12234","15042002");
            System.out.println(co.obtenerMatricula());

        } catch (Exception e) {
            System.out.println(e);

        }

    }

}







