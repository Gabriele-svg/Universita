package poo.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedQueue<T> extends AbstractQueue<T> {
	private static class Nodo<E>{
		E info;
		Nodo<E> next, previous;
	}
	private Nodo<T> first=null, last=null;
	private int size=0;
	public int size() { return size; }
	
	public boolean contains( T x ) {
		Nodo<T> cor=last; //scansione a ritroso come esempio
		while( cor!=null ) {
			if( cor.info.equals(x) ) return true;
			cor=cor.previous;
		}
		return false;
	}//contains
	
	public void clear() { first=last=null; size=0; }//clear
	
	public void add( T x ) {
		Nodo<T> n=new Nodo<>();
		n.info=x; n.next=null;
		if( first==null ) {//lista vuota
			first=n;
		}
		else {
			last.next=n;
			n.previous=last;
		}
		last=n;
		++size;
	}//add
	
	public void offer( T x ) { add(x); }
	
	public T remove() {
		if( first==null ) throw new NoSuchElementException();
		T elem=first.info;
		first=first.next;
		if( first==null ) {
			last=null;
		}
		else
			first.previous=null;
		--size;
		return elem;
	}//remove
	
	public Iterator<T> iterator(){
		return new LinkedQueueIterator();
	}//iterator
	
	private class LinkedQueueIterator implements Iterator<T>{
		private Nodo<T> cor=null;
		private boolean rimuovibile=false;
		public boolean hasNext() {
			if( cor==null ) return first!=null;
			return cor.next!=null;
		}//hasNext
		public T next() {
			if( !hasNext() ) throw new NoSuchElementException();
			if( cor==null ) cor=first;
			else cor=cor.next;
			rimuovibile=true;
			return cor.info;
		}//next
		public void remove() {
			if( !rimuovibile ) throw new IllegalArgumentException();
			rimuovibile=false;
			if( cor==first ) {//togliere 1 elemento
				first=first.next;
				if( first==null ) last=null;
				else first.previous=null;
			}
			else if( cor==last ) {
				cor.previous.next=null;
				last=cor.previous;
			}
			else {
				cor.previous.next=cor.next;
				cor.next.previous=cor.previous;
			}
			cor=cor.previous;
			--size;
		}//remove
	}//LinkedQueueIterator
	
}//LinkedQueue

/*
public class LinkedQueue<T> extends AbstractQueue<T> {
	private static class Nodo<E>{
		E info;
		Nodo<E> next;
	}
	private Nodo<T> first=null, last=null;
	private int size=0;
	public int size() { return size; }
	
	public boolean contains( T x ) {
		Nodo<T> cor=first;
		while( cor!=null ) {
			if( cor.info.equals(x) ) return true;
			cor=cor.next;
		}
		return false;
	}//contains
	
	public void clear() { first=last=null; size=0; }//clear
	
	public void add( T x ) {
		Nodo<T> n=new Nodo<>();
		n.info=x; n.next=null;
		if( first==null ) {//lista vuota
			first=n;
		}
		else {
			last.next=n;
		}
		last=n;
		++size;
	}//add
	
	public void offer( T x ) { add(x); }
	
	public T remove() {
		if( first==null ) throw new NoSuchElementException();
		T elem=first.info;
		first=first.next;
		if( first==null ) last=null;
		--size;
		return elem;
	}//remove
	
	public Iterator<T> iterator(){
		return new LinkedQueueIterator();
	}//iterator
	
	private class LinkedQueueIterator implements Iterator<T>{
		Nodo<T> pre=null, cor=null;
		public boolean hasNext() {
			if( cor==null ) return first!=null;
			return cor.next!=null;
		}//hasNext
		public T next() {
			if( !hasNext() ) throw new NoSuchElementException();
			if( cor==null ) cor=first;
			else { pre=cor; cor=cor.next; }
			return cor.info;
		}//next
		public void remove() {
			if( pre==cor ) throw new IllegalArgumentException();
			if( cor==first ) {//togliere 1 elemento
				first=first.next;
				if( first==null ) last=null;
			}
			else if( cor==last ) {
				pre.next=null;
				last=pre;
			}
			else {
				pre.next=cor.next;
			}
			cor=pre;
			--size;
		}//remove
	}//LinkedQueueIterator
	
}//LinkedQueue
*/
