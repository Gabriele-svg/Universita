package poo.util;

import java.util.Iterator;

public interface Vector<T> extends Iterable<T>{ //Vector tipo generico in T
	
	default int size() {
		int c=0;
		Iterator<T> it=this.iterator();
		while( it.hasNext() ) {
			it.next();
			++c;
		}
		return c;
	}//size

	default int indexOf( T elem ) {
		int i=0;
		Iterator<T> it=this.iterator();
		while( it.hasNext() ) {
			T x=it.next();
			if( elem.equals(x) ) return i;
			++i;
		}
		return -1;
	}//indexOf
	
	default boolean contains( T elem ) {
		int i=indexOf(elem);
		return i!=-1;
	}
	default T get( int indice ) {
		if( indice<0 || indice>=size() )
			throw new IndexOutOfBoundsException();
		int i=0;
		Iterator<T> it=this.iterator();
		while( it.hasNext() ) {
			T x=it.next();
			if( i==indice ) return x;
			++i;
		}	
		return null; //fittizia
	}//get
	
	T set( int indice, T elem );
	
	default void add( T elem ) {
		add( size(), elem );
	}
	void add( int indice, T elem ); 
	
	default void remove( T elem ) {
		Iterator<T> it=this.iterator();
		while( it.hasNext() ) {
			T x=it.next();
			if( x.equals(elem) ) {
				it.remove();
				return;
			}
		}
	}//remove
	
	default T remove( int indice ) {
		if( indice<0 || indice>=size() )
			throw new IndexOutOfBoundsException();
		int i=0;
		Iterator<T> it=this.iterator();
		while( it.hasNext() ) {
			T x=it.next();
			if( i==indice ) { it.remove(); return x; }
			++i;
		}
		return null; //fittizia
	}
	
	default void clear() {
		Iterator<T> it=this.iterator();
		while( it.hasNext() ) {
			it.next();
			it.remove();
		}
	}//clear
	
	default boolean isEmpty() {
		//return size()==0;
		return !this.iterator().hasNext();
	}//isEmpty
	
	Vector<T> subVector( int da, int a );
}//Vector
