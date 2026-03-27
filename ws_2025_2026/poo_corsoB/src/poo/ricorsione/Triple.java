package poo.ricorsione;

import java.util.ArrayList;
import java.util.Scanner;

public class Triple
{	private int []a;
	private int risSomma = 0;
	private ArrayList<int[]> ret;
	
	public Triple(int []a, int x)
	{	this.a = new int[a.length];
		for(int i = 0; i < a.length; i++)
			this.a[i] = a[i];
		ret = new ArrayList<>();
		risSomma = x;
		risolvi();
	}//Triple
	
	public void risolvi()
	{	piazzaNumeri(new int[3], 0, 0);
		stampaTriple();
	}
	
	private void piazzaNumeri(int []b, int i, int start)
	{	for(int j = start; j < a.length; j++)
		{	if(assegnabile(b, i, a[j]))
			{	assegna(b, i, a[j]);
				if(i == b.length - 1)
				{	if(triplaValida(b))
					ret.add(b.clone());
				}
				else
					piazzaNumeri(b, i + 1, j + 1);
				deassegna(b, i);
			}
		}
	}//risolvi
	
	private boolean assegnabile(int []b, int i, int x)
	{	for(int j = 0; j < i; j++)
		{	if(b[j] == x) return false;
		}
		return true;
	}
	
	private void assegna(int []b, int i, int x)
	{	b[i] = x;
	}//assegna
	
	private void deassegna(int []b, int i)
	{	b[i] = 0;
	}//deassegna
	
	private boolean triplaValida(int []b)
	{	int s = 0;
		for(int i = 0; i < 3; i++)
		{	s += b[i];
		}
		if(s == risSomma)
			return true;
		return false;
	}//triplaValida
	
	private void stampaTriple()
	{	for(int[] x: ret)
		{	for(int i = 0; i < x.length; i++)
			{	System.out.print(x[i] + " ");
			}
			System.out.println("");
		}
	}//stampaTriple
	
	public static void main(String []args)
	{	int []a = new int[] {0, 1, 2, 3, 4, -1, -2, 5, 7};
		int x = 6;
		Triple tripla = new Triple(a, x);
	}
}//Triple


/*	Si deve scrivere una classe Triple che riceve a tempo di costruzione un array a di �� >
3 interi unici ed un intero x, e trova e scrive tutte le possibili triple distinte di elementi 
di a la cui somma sia uguale a x. Se l’array a non soddisfa le precondizioni, occorre
sollevare un’eccezione Runtime.
*/