package poo.matricesparsa;

public abstract class MatriceSparsaAbstract implements MatriceSparsa
{	public String toString()
	{	StringBuilder sb = new StringBuilder(400);
		sb.append("[");
		for(int i = 0; i < nr_righe(); i++)
		{	for(int j = 0; j < nr_colonne(); j++)
			{	sb.append(get(i,j));
				if(j != nr_colonne() - 1)
					sb.append(", ");
			}
			if(i != nr_righe() - 1)
				sb.append(",\n");
		}
		sb.append("]");
		return sb.toString();
	}//toString

	public boolean equals(Object o)
	{	if(!(o instanceof MatriceSparsa))
			return false;
		if(this == o)
			return true;
		MatriceSparsa ms = (MatriceSparsa)o;
		if(this.nr_righe() != ms.nr_righe() || this.nr_colonne() != ms.nr_colonne())
			return false;
		for(int i = 0; i < nr_righe(); i++)
		{	for(int j = 0; j < nr_colonne(); j++)
			{	if(get(i, j) != ms.get(i, j))
					return false;
			}
		}
		return true;
	}//equals
	
	public int hashCode()
	{	final int M = 43;
		int h = 0;
		for(int i = 0; i < nr_righe(); i++)
		{	for(int j = 0; j < nr_colonne(); j++)
			{	h += get(i, j) * M;
			}
		}
		return h;
	}//hashCode	
}//MatriceSparsaAbstract
