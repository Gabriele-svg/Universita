package poo.util;

import java.util.Iterator;

public abstract class AbstractStack<T> implements Stack<T>
{	public String toString()
	{	StringBuilder sb = new StringBuilder();
		sb.append("[");
		Iterator<T> it = this.iterator();
		while(it.hasNext())
		{	sb.append(it.next());
			if(it.hasNext())
				sb.append(", ");
		}
		sb.append("]");
		return sb.toString();
	}//toString	
	
	public boolean equals(Object o)
	{	if(!(o instanceof Stack))
			return false;
		if(o == this)
			return true;
		Stack<T> stack =(Stack)o;
		for(T e1: this)
		{	for(T e2: stack)
			{	if(!e1.equals(e2))	
					return false;
			}
		}
		return true;
	}
	
	public int hashCode()
	{	final int M = 43;
		int h = 0;
		for(T e: this)
		{	h+=e.hashCode();
		}
		return h;
	}
}
