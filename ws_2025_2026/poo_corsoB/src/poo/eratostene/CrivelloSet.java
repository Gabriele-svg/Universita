package poo.eratostene;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class CrivelloSet extends CrivelloAstratto
{	Set<Integer> crivello = new TreeSet<>();
	private final int N; // di default mette 0, ma aspetta fino al tempo del sotruttore
	
	public CrivelloSet(final int N )
	{	if(N < 2)
		{	throw new IllegalArgumentException("Atteso numero >= 2");
		}
		this.N = N; 
		for(int i = 2; i < N; i++) crivello.add(i);
	}
	
	public void filtra()
	{	for(int i = 2; i<= N / 2; ++i)
		{	if(crivello.contains(i))
			{	//i è il mio prossimo minimo
				int m = i + i;
				while(m <= N) 
				{	crivello.remove(m);
					m += i;
				}
			}
		}
	}
	
	public Iterator<Integer> iterator(){ return crivello.iterator(); }
}
