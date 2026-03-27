package poo.dizionario;

import java.util.Iterator;

public abstract class DocumentoAstratto implements Documento
{	public String toString()
	{	StringBuilder sb = new StringBuilder(300);
		sb.append("[");
		Iterator<String> it = this.iterator();
		while(it.hasNext())
		{	sb.append(it.next());
			if(it.hasNext())
				sb.append(", ");
		}
		sb.append("]");
		return sb.toString();
	}//toString
	
	public boolean equals(Object o)
	{	if(!(o instanceof Documento))
			return false;
		if(this == o)
			return true;
		Documento d = (Documento)o;
		if(this.size() != d.size())
			return false;
		for(String x1: this)
		{	for(String x2: d)
			{	if(!x1.equals(x2))
					return false;
			}
		}
		return true;
	}//equals
	
	public int hashCode()
	{	int h = 0;
		for(String e: this)
			h += e.hashCode();
		return h;
	}
}//DocumentoAstratto
