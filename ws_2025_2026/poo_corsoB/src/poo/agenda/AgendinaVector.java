package poo.agenda;

import java.util.Iterator;

import poo.util.Array;
import poo.util.ArrayVector;
import poo.util.Vector;

public class AgendinaVector extends AgendaAstratta
{	private Vector<Nominativo> tabella;
	
	public AgendinaVector( int capacita )
	{	if(capacita <= 0)
			throw new IllegalArgumentException();
		tabella = new ArrayVector<Nominativo>(capacita);
	}
	
	public AgendinaVector()
	{	tabella = new ArrayVector<Nominativo>();
	}
	
	public int size() { return tabella.size(); } //ridefinito per ragioni di efficenza
	
	public void aggiungi(Nominativo n)
	{	int i = Array.ricercaBinaria(tabella, n);
		if( i >= 0 )
		{	tabella.remove(i);
		}
		i = 0;
		while(i < tabella.size())
		{	Nominativo x = tabella.get(i);
			if(x.compareTo(n) > 0)
			{	tabella.add(i, n);
				return;
			}	
			i++;
		}
		tabella.add(n);
	}
	
	public Nominativo cerca(Nominativo n) //passo nome e cognome e ritorno prefisso e telefono, ridefinito per ragioni di efficenza
	{	int i = Array.ricercaBinaria(tabella, n);
		if( i < 0) return null;
		return tabella.get(i);
	}
	
	public void rimuovi(Nominativo n)
	{	int i = Array.ricercaBinaria(tabella, n);
		if(i >= 0) tabella.remove(i);
	}
	
	public Iterator<Nominativo> iterator()
	{	return tabella.iterator();
	}
}
