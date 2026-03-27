package poo.eratostene;

public abstract class CrivelloAstratto implements Crivello
{	public String toString()
	{	StringBuilder sb = new StringBuilder(200);
		int c = 0;
		for(int x: this)
		{	c++;
			sb.append(String.format("%10d", x));
			if(c % 8 == 0) sb.append("\n");
		}
		return sb.toString();
	}//toString

	public boolean equals(Object o)
	{	if(!(o instanceof Crivello)) return false;
		if(o == this) return true;
		Crivello criv = (CrivelloSet)o;
		for(int x: this)
		{	for(int y: criv)
			{	if(x != y) return false;
			}
		}
		return true;
	}//equals
	
	public int hashCode()
	{	final int M = 43;
		int h = 0;
		for(int x: this)
		{	h += M * x;
		}
		return h;
	}//hashCode

}//CrivelloAstratto
