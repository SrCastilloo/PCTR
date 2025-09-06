

public class Persona {

       private String nombre;



        public Persona(String s)
    {   
        if(s.isEmpty())
        {
            throw  new IllegalArgumentException("El nombre no puede estar vacío");

        }
        
        else
            this.nombre=s;

        System.out.println("Persona creada correctamente");
    }

    public String obtenerNombre()
    {
        return nombre;
    }


    
}
