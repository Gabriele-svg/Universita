package poo.geometria;

import poo.util.Mat;

public class Cilindro extends Disco implements FiguraSolida
{	private double altezza;
	public Cilindro(double x, double y, double raggio, double altezza)
	{	super(x, y, raggio);
		this.altezza = altezza;
	}
	
	public Cilindro(Punto c, double r, double altezza)
	{	super(c,r);
		this.altezza = altezza;
	}
	
	public Cilindro(Cilindro c)
	{	super(c.getX(), c.getY(), c.getRaggio());
		this.altezza = c.altezza;
	}
	
	public double getAltezza() { return altezza; }
	
	public double areaDiBase() { return super.area(); }
	
	@Override
	public double areaLaterale()
	{	return super.perimetro()*altezza; //quando devo invocare metodi delle superclassi uso super.nomeMetodo()
	}
	
	@Override
	public double area()
	{	return 2 * areaDiBase() + areaLaterale();
	}
	
	@Override
	public double volume()
	{	return areaDiBase() * altezza;
	}
	
	public String toString()
	{	return "Cilindro("+super.toString()+"altezza:"+altezza+")";	
	}//toString
	
	public boolean equals(Object o)
	{	if (!(o instanceof Cilindro)) return false;
		if (o == this) return true;
		Cilindro c = (Cilindro)o;
		return Mat.sufficientementeProssimi(getRaggio(), c.getRaggio()) &&
			   Mat.sufficientementeProssimi(altezza, c.altezza);	
	}
	
	public int hashCode()
	{	final int M = 83;
		int h = 0;
		h = h*M+Double.valueOf(getRaggio()).hashCode();
		h = h*M+Double.valueOf(altezza).hashCode();
		return h;
	}
	
	
}//Cilindro
