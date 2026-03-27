package poo.figure;

//Cerchio.java;

public class Cerchio extends Figura
{
    public Cerchio( double raggio )
    {
        super( raggio );
    }//Cerchio;

    public Cerchio( Cerchio c )
    {
        super( c.getDimensione() );
    }//Cerchio;

    public double getRaggio() { return getDimensione(); }//getRaggio;

    @Override
    public double perimetro()
    {
        double r = getDimensione();
        return 2 * Math.PI * r;
    }//perimetro;
    
    @Override
    public double area()
    {
        double r = getDimensione();
        return Math.PI * r * r;
    }//area;

    @Override
    public String toString()
    {
        return "Cerchio(" + getDimensione() + ")";
    }//toString;
}//Cerchio;
