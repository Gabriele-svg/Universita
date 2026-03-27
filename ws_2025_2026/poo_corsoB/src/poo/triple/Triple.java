package poo.triple;

public class Triple
{	private int []b = new int[3];
	private int []val;
	private int x;

	public Triple(int []a, int x)
	{	if(a.length < 3)
		throw new RuntimeException("Dimensione minore di 3");
		val = new int[a.length];
		for(int i = 0; i < a.length; i++)
		{	val[i] = a[i];
			for(int j = i + 1; j < a.length; j++)
			{	if(a[i] == a[j])
					throw new RuntimeException("L'array passato presenta numeri non indipendenti");
			}
		}
		this.x = x;
	}
	
	public void risolvi(int i)
	{	risoluzione(0,0);
	}
	
	private void risoluzione(int i, int start)
	{	for(int j = start; j < val.length; j++)
		{	b[i] = val[j];	
			if(i == 2 && controllaTripla())
			{	stampaTripla();
			}
			else if(i < 2)
			{	risoluzione(i + 1, j + 1);
			}
			b[i] = 0;
		}
	}
	
	private boolean controllaTripla()
	{	return (b[0] + b[1] + b[2]) == x;
	}
	
	private void stampaTripla() 
	{ System.out.println("[" + b[0] + ", " + b[1] + ", " + b[2] + "]");
	}
	
    public static void main(String[] args) {
        int[] a = {0, 1, 2, 3, 4, 5, 6, 7, 8, -1};
        int x = 7;

        Triple t = new Triple(a, x);
        t.risolvi(0);
    }
}
