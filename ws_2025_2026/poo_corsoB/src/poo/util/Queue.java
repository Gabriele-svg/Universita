package poo.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

public interface Queue<T> extends Iterable<T> {
	default int size() {
		int c=0;
		for( T e: this ) ++c;
		return c;
	}//size
	
	default boolean isEmpty() {
		return !iterator().hasNext();
	}//isEmpty
	
	default void clear() {
		Iterator<T> it=iterator();
		while( it.hasNext() ) {
			it.next();
			it.remove();
		}
	}//clear
	
	default boolean contains( T x ) {
		for( T y: this )
			if( y.equals(x) ) return true;
		return false;
	}//contains
	
	void add( T x );
	void offer( T x );
	
	default T remove() {
		if( isEmpty() ) throw new NoSuchElementException();
		Iterator<T> it=iterator();
		T x=it.next();
		it.remove();
		return x;
	}//remove
	
	default T poll() {
		if( isEmpty() ) return null;
		return remove();
	}//poll
	
	default T peek() {
		if( isEmpty() ) throw new NoSuchElementException();
		Iterator<T> it=iterator();
		return it.next();		
	}//peek
	
}//Queue
