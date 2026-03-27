package poo.figure;

public class Rombo extends Figura
{	private double diagonaleMaggiore;
	
	public Rombo (double dMag, double dMin)
	{	super(dMin);
		diagonaleMaggiore = dMag;
	}
	
	public Rombo (Rombo r)
	{	super(r.getDimensione());
		diagonaleMaggiore = r.diagonaleMaggiore;
	}
	
	public double getDiagonaleMaggiore() {	return diagonaleMaggiore; }
	
	@Override
	public double perimetro()
	{	return diagonaleMaggiore * 4;
	}
	
	@Override
	public double area()
	{	return (diagonaleMaggiore * this.getDimensione());	
	}
	
	public String toString()
	{	return "Diagonale maggiore: (" + diagonaleMaggiore + "), Diagonale minore (" + this.getDimensione() + ")";
	}
}
