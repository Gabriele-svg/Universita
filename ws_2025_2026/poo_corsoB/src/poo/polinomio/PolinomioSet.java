package poo.polinomio;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class PolinomioSet extends PolinomioAstratto
{	Set<Monomio> set = new TreeSet<>();

	public PolinomioSet factory() { return new PolinomioSet(); }
	
	@Override
	public int size() { return set.size(); }
	
	public void add(Monomio m)
	{	if(!set.contains(m))
		{	set.add(m);
			return;
		}
		Iterator<Monomio> it = this.iterator();
		boolean flag = false;
		while(it.hasNext() && !flag)
		{	Monomio m2 = it.next();
			if(m2.equals(m))
			{	m2.add(m);
				if(m2.coeff() == 0)
					it.remove();
				flag = true;
			}
		}
	}

	@Override
	public Iterator<Monomio> iterator() { return set.iterator(); }
}
