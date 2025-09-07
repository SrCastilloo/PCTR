public class Coche
{
    private String matricula;
    private String fechaFab;

    public Coche(String mat,String fe)
    {   
        if(mat.isEmpty())
            throw new IllegalArgumentException("La matricula no puede estar vacía");

        else
        {
            if(fe.isEmpty())
                throw new IllegalArgumentException("La fecha no puede estar vacía");

            this.matricula=mat;
            this.fechaFab=fe;
        }
        System.out.println("Coche creado correctamente \n");
    }

    public String obtenerMatricula() 
    {return matricula;}

    public String obtenerFecha() 
    {
        return fechaFab;
    }

}