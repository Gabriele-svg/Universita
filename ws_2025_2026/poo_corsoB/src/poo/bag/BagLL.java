package poo.bag;

import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class BagLL<T> extends AbstractBag<T>
{	private List<T> ll = new LinkedList<>();
	Comparator<T> comparator = null;
	
	public BagLL(){}
	
	public BagLL(Comparator<T> c){
		comparator = c;
	}
	

	@Override
	public int multiplicity(T x)
	{	int c = 0;
		for(T e: ll)
			if(e.equals(x))
				++c;
		return c;
	}

	@Override
	public void add(T x)
	{	ll.add(x);
	}

	@Override
	public void add(T x, int multiplicity)
	{	for(int i = 0; i < multiplicity; i++)
			ll.add(x);
	}

	@Override
	public void addAll(Bag<T> b)
	{	for(T x: b)
		{	ll.add(x);
		}
	}

	@Override
	public boolean remove(T x)
	{	return ll.remove(x);
	}

	@Override
	public boolean removeAll(T x)
	{	if(!ll.contains(x))
			return false;
		Iterator<T> it = ll.iterator();
		while(it.hasNext())
		{	if(x.equals(it.next()))
				it.remove();
		}
		return true;
	}

	@Override
	public Bag<T> factory()
	{	return new BagLL<T>();
	}

	@Override
	public Bag<T> factory(Comparator<T> c)
	{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean included(Bag<T> b)
	{
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Bag<T> union(Bag<T> b)
	{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Bag<T> difference(Bag<T> b)
	{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Bag<T> intersection(Bag<T> b)
	{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Iterator<T> iterator()
	{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int compareTo(T o)
	{
		// TODO Auto-generated method stub
		return 0;
	}	

}
