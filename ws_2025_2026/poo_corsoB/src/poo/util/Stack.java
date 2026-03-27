package poo.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

public interface Stack<T> extends Iterable<T>
{	default int size()
	{	int c = 0;
		for(T e: this) c++;
		return c;
	}//size
	default boolean empty()
	{	return !iterator().hasNext();
			
	}//empty
	void push(T x);
	default T pop()
	{	if(empty())
			throw new NoSuchElementException();
		Iterator<T> it = this.iterator();
		T e = it.next();
		it.remove();
		return e;
	}//pop
	default T top()
	{	if(empty())
			throw new NoSuchElementException();
		Iterator<T> it = this.iterator();
		T e = it.next();
		return e;
	}//top
}
