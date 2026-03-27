package poo.util;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedVector<T> extends AbstractVector<T> {
	private static class Nodo<E>{
		E info;
		Nodo<E> previous, next;
	}//Nodo
	
	private Nodo<T> inizio=null, fine=null;
	private int size=0, contatoreLV=0;
	
	public int size() { return size; }
	
	public void add( int indice, T x ) {
		if( indice<0 || indice>size )
			throw new IndexOutOfBoundsException();
		Nodo<T> n=new Nodo<>();
		n.info=x; //next e previous sono gia' null
		if( indice==size ) { //add in coda
			if( fine==null ) { fine=inizio=n; }
			else {
				fine.next=n;
				n.previous=fine;
				fine=n;
			}
		}
		else if( indice==0 ) { //add in testa
			if( inizio==null ) { inizio=fine=n; }
			else {
				n.previous=null;
				n.next=inizio;
				inizio.previous=n;
				inizio=n;
			}
		}
		else { //add in posizione intermedia
			int i=0; 
			Nodo<T> cur=inizio;
			do {
				cur=cur.next;
				++i;
			}while( i<indice );
			cur.previous.next=n;
			n.previous=cur.previous;
			cur.previous=n;
			n.next=cur;
		}
		size++;
		contatoreLV++;
	}//add
	
	public T set( int indice, T x ) {
		if( indice<0 || indice>=size )
			throw new IndexOutOfBoundsException();
		int i=0; 
		Nodo<T> cur=inizio;
		do {
			cur=cur.next;
			++i;
		}while( i<indice );
		T y=cur.info;
		cur.info=x;
		return y;
	}//set
	
	public Vector<T> subVector( int da, int a ){
		if( da<0 || a>size || da>a )
			throw new IndexOutOfBoundsException();
		Vector<T> sv=new LinkedVector<>();
		int i=0;
		Nodo<T> cur=inizio;
		if( da>0 ) {
			do {
				cur=cur.next;
				++i;
			}while( i<da );	
		}
		while( i<a ) {
			sv.add( cur.info );
			cur=cur.next;
			++i;
		}
		return sv;
	}//subVector
	
	public Iterator<T> iterator(){
		return new LinkedVectorIterator();
	}//iterator
	
	private class LinkedVectorIterator implements Iterator<T>{
		private Nodo<T> pre=null, cur=null;
		private int contatoreI=contatoreLV;
		
		public boolean hasNext() {
			if( cur==null ) return inizio!=null;
			return cur.next!=null;
		}//hashNext
		
		public T next() {
			if( !hasNext() )
				throw new NoSuchElementException();
			if( contatoreLV!=contatoreI )
				throw new ConcurrentModificationException();
			pre=cur;
			if( cur==null ) cur=inizio;
			else cur=cur.next;
			return cur.info;
		}//next
		
		public void remove() {
			if( pre==cur )
				throw new IllegalStateException();
			if( contatoreLV!=contatoreI )
				throw new ConcurrentModificationException();
			//rimuovere nodo puntato da cur
			if( cur==inizio ) {
				inizio=inizio.next;
				if( inizio==null ) fine=null;
				else inizio.previous=null;
			}
			else if( cur==fine ) {
				pre.next=null;
				cur.previous=null;
				fine=pre;
			}
			else {
				cur.previous.next=cur.next;
				cur.next.previous=cur.previous;
			}
			cur=pre;
			size--;
			contatoreLV++;
			contatoreI++;
		}//remove
		
	}//LinkedVectorIterator
}
	