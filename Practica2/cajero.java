public class cajero  implements  Runnable{

    public boolean intrei;
    public CuentaCorriente cuenta;
    double importe;

    public cajero(boolean intrei, CuentaCorriente cuenta,double importe)
    {
        this.intrei = intrei;
        this.cuenta=cuenta;
        this.importe = importe;
    }

    @Override
    public void run()
    {

        if(intrei) //realizamos un depósito
        {   
            cuenta.depositar(importe);
        }

        else
            cuenta.reintegrar(importe);

    }

    
}
