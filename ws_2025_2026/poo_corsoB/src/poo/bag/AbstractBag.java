package poo.bag;

import java.util.Iterator;

public abstract class AbstractBag<T> implements Bag<T>
{	public String toString()
	{	StringBuilder sb = new StringBuilder(300);
		Iterator<T> it = this.iterator();
		sb.append("[");
		while(it.hasNext())
		{	sb.append(it.next());
			if(it.hasNext())
				sb.append(", ");
		}
		sb.append("]");
		return sb.toString();
	}
	
	public boolean equals(Object o)
	{	if(!(o instanceof Bag))
			return false;
		if(o == this)
			return true;
		Bag<T> b = (Bag)o;
		if(this.cardinality() != b.cardinality())
			return false;
		for(T x1: this)
		{	for(T x2: this)
			{	if(!x1.equals(x2))
					return false;
			}
		}
		return true;
	}
	
	public int hashCode()
	{ 	int h = 0;
		for(T x: this)
			h += x.hashCode();
		return h;
	}

}
