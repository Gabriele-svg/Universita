package poo.sistema;

public abstract class Sistema
{	private int n;
	protected int getN() { return n; }
	
	protected Sistema( double[][] a, double[] y )
	{	if(a.length != y.length)
		{	throw new IllegalArgumentException("Sistema inconsistente.");
		}
		for(int i = 0; i < n; i++)
		{	if(a[i].length != a.length)
			{	throw new IllegalArgumentException("Sistema inconsistente.");
			}
		}
		this.n = a.length;
	}
	
	public abstract double[] risolvi();

}//Sistema
