package poo.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedStack<T> extends AbstractStack<T> {
	private static class Nodo<E>{
		E info;
		Nodo<E> next;
	}
	private Nodo<T> first=null;
	private int size=0;
	
	public int size() { return size; }
	
	public boolean contains( T elem ) {
		Nodo<T> cor=first;
		while( cor!=null ) {
			if( cor.info.equals(elem) ) return true;
			cor=cor.next;
		}
		return false;
	}//contains
	
	public void clear() {
		first=null;
		size=0;
	}//clear
	
	public void push( T x ) {
		Nodo<T> n=new Nodo<>();
		n.info=x; n.next=first;
		first=n;
		++size;
	}//push
	
	public T pop() {
		if( first==null ) throw new NoSuchElementException();
		T elem=first.info;
		first=first.next;
		--size;
		return elem;
	}//pop
	
	public T top() {
		if( first==null ) throw new NoSuchElementException();
		return first.info;
	}//top
	
	public Iterator<T> iterator(){
		return new LinkedListIterator();
	}//iterator
	
	private class LinkedListIterator implements Iterator<T>{
		private Nodo<T> pre=null, cor=null;
		
		public boolean hasNext() {
			if( cor==null ) return first!=null;
			return cor.next!=null;
		}//hasNext
		
		public T next() {
			if( !hasNext() ) throw new NoSuchElementException();
			if( cor==null ) cor=first;
			else {
				pre=cor; cor=cor.next;
			}
			return cor.info;
		}//next
		
		public void remove() {
			if( pre==cor ) throw new IllegalStateException();
			if( cor==first ) first=first.next;
			else {
				pre.next=cor.next;
			}
			cor=pre;
			--size;
		}//remove
	}//LinkedListIterator
}//LinkedStack

