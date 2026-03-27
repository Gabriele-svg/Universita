package poo.util;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayVector<T> extends AbstractVector<T>{ //Classe concreta
	private T[] array;
	private int size;
	private int contaMod = 0;
	public ArrayVector( int capacita ) {
		if( capacita<=0 ) 
			throw new IllegalArgumentException("La capacita' deve essere positiva.");
		array=(T[])new Object[capacita];
		size=0;
	}
	public ArrayVector() {
		this(17);
	}
	public int size() { return size; }
	
	public int indexOf( T x ) {//potrebbe essere rimosso
		for( int i=0; i<size; ++i )
			if( array[i].equals(x) ) return i;
		return -1;
	}//indexOf
	
	public boolean contains( T x ) {
		for( int i=0; i<size; ++i )
			if( array[i].equals(x) ) return true;
		return false;
	}//indexOf
	
	public T get( int indice ) { //potrebbe essere rimosso
		if( indice<0 || indice>=size )
			throw new IndexOutOfBoundsException();
		return array[indice];
	}//get
	
	public T set( int indice, T x ) {
		if( indice<0 || indice>=size )
			throw new IndexOutOfBoundsException();
		T pre=array[indice];
		array[indice]=x;
		return pre;
	}//set
	
	public void add( T x ) {
		if( size==array.length ) //espansione di array alla doppia capacita'
			array=Arrays.copyOf( array, 2*size );
		array[size]=x;
		++size;
		contaMod++;
	}//add
	
	public void add( int indice, T elem ) {
		if( indice<0 || indice>size )
			throw new IndexOutOfBoundsException();
		if( size==array.length ) //espansione di array alla doppia capacita'
			array=Arrays.copyOf( array, 2*size );		
		//fai right shift da indice in poi
		for( int i=size-1; i>=indice; --i )
			array[i+1]=array[i];
		array[indice]=elem;
		++size;
		contaMod++;
	}//add
	
	public void remove( T x ) {
		int i=indexOf(x);
		if( i!=-1 ) remove( i );
		//qui sappiamo che x non c'è nel vector
	}//remove
	
	public T remove( int indice ) {
		if( indice<0 || indice>=size )
			throw new IndexOutOfBoundsException();
		//fai left shift da indice+1 sino alla fine
		T pre=array[indice];
		for( int j=indice+1; j<size; ++j )
			array[j-1]=array[j];
		--size;	
		contaMod++;
		if( size<array.length/2 ) //contrazione
			array=Arrays.copyOf( array, array.length/2 );
		return pre;
	}//remove
	
	public void clear() {
		for( int i=0; i<size; ++i ) array[i]=null;
		size=0;
	}//clear
	
	public boolean isEmpty() { return size==0; } //override per ragioni di efficienza
	
	public Vector<T> subVector( int da, int a ) {
		if( da<0 || a>size || a<da ) 
			throw new IndexOutOfBoundsException();
		Vector<T> sv=new ArrayVector<T>(a-da);
		for( int i=da; i<a; ++i ) 
			sv.add(array[i]);
		return sv;
	}//subVector
	
	public Iterator<T> iterator(){ //questo metodo ci serve per mandare sempre il tipo iterator e non il nome particolare della classe, quindi rendo il programma più generale e flessibile
		return new VIterator();
	}//VIterator
	
	private class VIterator implements Iterator<T>{//inner class di ArrayVector
		private int cur=-1;
		private boolean rimuovibile=false;
		private int contatoreModifiche = contaMod;
		public boolean hasNext() {
			return cur<size-1;
		}//hasNext
		public T next() {
			if( !hasNext() )
				throw new NoSuchElementException();
			if(contatoreModifiche != contaMod)
				throw new ConcurrentModificationException();
			rimuovibile=true;
			++cur;
			T x=array[cur];
			return x;
		}//next
		
		public void remove() {
			if( !rimuovibile )
				throw new IllegalStateException();
			if(contatoreModifiche != contaMod)
				throw new ConcurrentModificationException();
			rimuovibile=false;
			ArrayVector.this.remove(cur);
			--cur; 
			contatoreModifiche++;
		}//remove
	}//VIterator
	
	public static void main( String[] args ) {
		Vector<Integer> vi=new ArrayVector<>();
		vi.add(5); vi.add(2); vi.add(30); vi.add(4);
		System.out.println(vi);
		vi.remove((Integer)30);
		System.out.println(vi);

		Iterator<Integer> it=vi.iterator();
		while( it.hasNext() ) {
			int x=it.next();
			if( x==30 ) { it.remove(); break; }
		}
		System.out.println(vi);
		vi.clear();
		System.out.println(vi);
	}//main
	
}//ArrayVector
