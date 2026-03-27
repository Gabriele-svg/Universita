package poo.util;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

public class Heap<T extends Comparable<? super T>> implements Iterable
{	private T[]	heap;			
	private int n, size; //size in questa classe punta all'utltimo occupato
	
	public Heap(int n)
	{	if (n < 1)
			throw new IllegalArgumentException();
		heap=(T[])new Comparable[n + 1];
		this.n = n;
		size = 0;
	}
	
	public Heap()
	{	this(17);
	}
	
	public int size() { return size; }
	
	public boolean contains(T x)
	{	for(int i = 1; i < size; i++)
		{	if(heap[i].equals(x))
				return true;
		}
		return false;
	}//contains
	
	public void clear()
	{	for(int i = 1; i < size; i++)
		{	heap[i] = null;
		}
		size = 0;
	}//clear
	
	public boolean isEmpty() { return size == 0; }
	
	public void add(T x)
	{	if(size == n)
		{	heap = java.util.Arrays.copyOf(heap, 2 * n + 1);
			n = n * 2;
		}
		size++;
		heap[size] = x;
		int i = size;
		while(i > 1)
		{	if(heap[i / 2].compareTo(heap[i]) > 0)
			{	T tmp = heap[i / 2];
				heap[i / 2] = heap[i];
				heap[i] = tmp;	
				i = i / 2;
			}
			else break;
		}
	}//add
	
	public T remove()
	{	if(size == 0)
			throw new NoSuchElementException();
		T x = heap[1];
		heap[1] = heap[size];
		size--;
		int i = 1;
		while(i <= size / 2) // dopo size mezzi non ci sono più figli
		{	int j = 2 * i;
			int k = 2 * i + 1;
			int z = j; // z è l'indice del minimo, ed è minimo per ipotesi
			if(k <= size && heap[k].compareTo(heap[j]) < 0)
			{	z = k;
			} // in z c'e il massimo tra i due figli
			if(heap[i].compareTo(heap[z]) > 0)
			{	T tmp = heap[i];
				heap[i] = heap[z];
				heap[z] = tmp;
				i = z;
			}
			else break;
		}
		return x;
	}//remove
	
	public void remove(T x)
	{	if(size == 0) return;
		int i = 1;
		for(; i <= size; i++)
		{	if(heap[i].equals(x))
				break;	
		}
		if( i == 1)
		{	remove();
			return;
		}
		int limite = size;
		size = i - 1;
		for(int j = i + 1; j < limite; j++)
		{	add(heap[j]);
		}
	}//remove
	
	public String toString()
	{	StringBuilder sb = new StringBuilder(300);
		sb.append("[");
		for(int i = 1; i <= size; i++)
		{	sb.append(heap[i] + ", ");
		}
		sb.setLength(sb.length() - 2);
		sb.append("]");
		return sb.toString();
	}//toString
	
	public Iterator<T> iterator() { return new HIterator(); }//iterator
	
	private class HIterator implements Iterator<T>
	{	private List<T> lista = new LinkedList<>();
		private Iterator<T> it;
		private T cur = null;
		public HIterator()
		{	for(int i = 0; i < size; i++)
			{	lista.add(heap[i]);
			}
			it = lista.iterator();
		}
		
		@Override
		public boolean hasNext()
		{	return it.hasNext();
		}//hasNext
		
		@Override
		public T next()
		{	cur = it.next();
			return cur;
		}//next
		
		public void remove()
		{	it.remove();
			Heap.this.remove(cur);
			cur = null;
		}//remove	
	}//Hiterator
	
	public static void main(String []args)
	{	var h = new Heap<Integer>();
		h.add(15);h.add(-3);h.add(4);h.add(10);
		h.add(8);h.add(2);h.add(17);
		System.out.println(h);
		
	}
	
}//Heap
