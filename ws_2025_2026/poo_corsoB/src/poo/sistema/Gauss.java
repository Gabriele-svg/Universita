package poo.sistema;

import poo.util.Mat;

public class Gauss extends Sistema
{	protected double[][] a;
	public Gauss(double[][] a, double[] y)
	{	super(a, y);
		int n = getN();
		this.a = new double[n][n + 1];
		for(int i = 0; i < n; i++)
		{	for(int j = 0; j < n; j++)
			{	this.a[i][j] = a[i][j];	
				
			}
			this.a[i][n] = y[i];
		}
	}//Gauss
	
	protected void triangolarizza()
	{	int n = getN();
		for(int j = 0; j < n; j++)
		{	if(Mat.sufficientementeProssimi(a[j][j], 0D)) //0D vuol dire 0 double
			{	int p = j + 1; // riga di pivot
				for( ; p < n; p++) // salto l'inizializzazione
				{	if(! Mat.sufficientementeProssimi(a[p][j], 0D)) break;
				}
				if(p == n) throw new RuntimeException("Sistema singolare(infinite soluzioni)");
				//implementare uno scambio tra riga p e riga j
				double[] park = a[j]; // riferimento alla precedente riga j 
				a[j] = a[p];
				a[p] = park;
			}
			//azzera coefficienti nella colonna j , da riga j + 1 a n
			for(int i = j + 1; i < n; i++)
			{	if(!Mat.sufficientementeProssimi(a[i][j], 0D))
				{	double coeff = a[i][j]/a[j][j];
					for(int k = j; k <= n; k++) //<= perché devo arrivare ai termini noti
					{	a[i][k] = a[i][k] - a[j][k] * coeff;
					}
				}
			}
		}
		
	}//triangolarizza
	
	protected double[] calcolaSoluzione()
	{	int n = getN();
		double[] x = new double[n];
		for(int i = n - 1; i >= 0; i--)
		{	double sm = a[i][n]; // secondo membro
			for(int j = i + 1; j < n; j++)
			{	sm = sm - a[i][j] * x[j];	
			}
			x[i] = sm/a[i][i];
		}
		return x; 
	}//calcolaSoluzione
	
	@Override
	public double[] risolvi()
	{	triangolarizza();
		double[] x = calcolaSoluzione();
		return x;
	}//risolvi
	
	public String toString()
	{	StringBuilder sb = new StringBuilder(500);
		int n = getN();
		for(int i = 0; i < n; i++)
		{	for(int j = 0; j <= n; j++)
			{	sb.append(String.format("7.2f", a[i][j]));
			}
			sb.append("\n");
		}
		return sb.toString();
	}//toString
	
	
	
}//Gauss


