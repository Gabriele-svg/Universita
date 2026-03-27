package poo.geometria;

import java.math.*;

public class SemiSfera extends Disco implements FiguraSolida
{	public SemiSfera(double x, double y, double raggio)
	{	super(x, y, raggio);
	}
	
	public SemiSfera(Punto p, double raggio)
	{	super(p, raggio);
	}
	
	public SemiSfera(SemiSfera s)
	{	super(s);
	}
	
	@Override
	public double areaDiBase() { return super.area(); }

	@Override
	public double areaLaterale()
	{	throw new UnsupportedOperationException();
	}//areaLaterale

	@Override
	public double volume()
	{	return 4 * Math.PI * Math.pow(getRaggio(), 3);
	}//volume
	
	public String toString()
	{	return "Semisfera di centro;" + getX() + " " + getY() + "e di raggio: " + getRaggio();
	}//toString	
} //SemiSfera
