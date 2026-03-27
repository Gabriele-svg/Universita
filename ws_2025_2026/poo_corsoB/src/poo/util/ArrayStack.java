package poo.util;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayStack<T> extends AbstractStack<T>
{	private T[] stack;
	private int size = 0;
	public ArrayStack(int capacita) //size = cima
	{	if(capacita <= 0)
			throw new IllegalArgumentException();
		stack =(T[]) new Object[capacita];
	}
	
	public ArrayStack() { this(17); }
	
	public int size() { return size; }
	
	public void push(T e)
	{	if(size == stack.length)
			stack = Arrays.copyOf(stack, size * 2);
		stack[size] = e;
		size++;
	}//push
	
	public Iterator<T> iterator(){ return new StackIterator(); }
	
	private class StackIterator implements Iterator<T>{
		private int cur=size;
		private boolean rimuovibile=false;
		public boolean hasNext() {
			return cur>0;
		}//hasNext
		
		public T next() {
			if( !hasNext() ) 
				throw new NoSuchElementException();
			--cur;
			T elem=stack[cur];
			rimuovibile=true;
			return elem;
		}//next
		
		public void remove() {
			if( !rimuovibile )
				throw new IllegalStateException();
			rimuovibile=false;
			//left shift from size-1 to cur
			for( int i=cur+1; i<size; ++i )
				stack[i-1]=stack[i];
			--size;
			//cur ora punta al penultimo elemento gia' restituito, se esiste
		}//remove
	}//StackIterator
}