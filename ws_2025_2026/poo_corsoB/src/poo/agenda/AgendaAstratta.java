package poo.agenda;

import java.util.Iterator;

public abstract class AgendaAstratta implements Agendina
{	public String toString()
	{	StringBuilder sb = new StringBuilder(500);
		Iterator<Nominativo> it = this.iterator();
		while(it.hasNext())
		{	sb.append(it.next()  + "\n");
		}
		return sb.toString();
	}//toString
	
	public boolean equals(Object x)
	{	if(!(x instanceof Agendina))
			return false;
		if(x == this) 
			return true;
		Agendina a = (Agendina)x;
		if(this.size() != a.size())
			return false;
		Iterator<Nominativo> it1 = this.iterator();
		Iterator<Nominativo> it2 = a.iterator();
		while(it1.hasNext())
		{	Nominativo n1 = it1.next();
			Nominativo n2 = it2.next();
			if(!n1.getCognome().equals(n2.getCognome())) return false;
			if(!n1.getNome().equals(n2.getNome())) return false;
			if(!n1.getPrefisso().equals(n2.getPrefisso())) return false;
			if(!n1.getTelefono().equals(n2.getTelefono())) return false;
		}
		return true;
	}//equals
	
	public int hashCode()
	{	final int M = 2017;
		int h = 0;
		Iterator<Nominativo> it = this.iterator();
		while(it.hasNext())
		{	Nominativo x = it.next();
			h = M * x.getCognome().hashCode() + M * x.getNome().hashCode() + M * x.getPrefisso().hashCode() + M * x.getTelefono().hashCode();
		}
		return h;
	}
	
}//AgendaAstratta
