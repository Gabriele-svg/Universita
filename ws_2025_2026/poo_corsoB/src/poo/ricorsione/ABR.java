package poo.ricorsione;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Stack;

public class ABR<T extends Comparable<? super T>> implements Iterable<T>
{	private static class Nodo<E>
	{	E info = null;
		Nodo<E> figlioS = null;
		Nodo<E> figlioD = null;
		
		public Nodo() {};
		
		public Nodo(E info)
		{	this.info = info;
		}
	}//Nodo	
	private Nodo<T> radice = null;
	
	public int size()
	{	return size(radice);
	}//size
	private int size(Nodo<T> nodo)
	{	if(nodo == null)
		{	return 0;
		}
		return 1 + size(nodo.figlioS) + size(nodo.figlioD);
	}//size
	
	public boolean contains(T x)
	{	return contains(radice, x);
	}//contains
	private boolean contains(Nodo<T> nodo, T x)
	{	if(nodo == null) return false; 
		if(nodo.info.equals(x)) return true;
		if(nodo.info.compareTo(x) > 0) return contains(nodo.figlioS, x);
		return contains(nodo.figlioD, x);
	}//contains
	
	public void clear()
	{	radice = null;
		System.gc();
	}//clear
	
	public void add(T x)
	{	radice = add(radice, x);	
	}//add
	private Nodo<T> add(Nodo<T> nodo, T x)
	{	if(nodo == null) return new Nodo<T>(x);
		if(nodo.info.compareTo(x) > 0) nodo.figlioS = add(nodo.figlioS, x);
		nodo.figlioD = add(nodo.figlioD, x);
		return nodo;
	}//add
	
	public void remove(T x)
	{	radice = remove(radice, x);
	}//remove
	private Nodo<T> remove(Nodo<T> nodo, T x)
	{	if(nodo == null) return null;
		if(nodo.info.compareTo(x) > 0)
			nodo.figlioS = remove(nodo.figlioS, x);
		if(nodo.info.compareTo(x) < 0)
			nodo.figlioD = remove(nodo.figlioD, x);
		//da qui in poi abbiamo sicuramente trovato il nodo con il valore di interesse, controlliamo tutti i casi
		if(nodo.figlioS == null && nodo.figlioD == null) 
			return null;
		if(nodo.figlioS == null)
			return nodo.figlioD;
		if(nodo.figlioD == null)
			return nodo.figlioS;
		//ramo else, nodo con valore x e due figli
		T minimo = minimo(nodo.figlioD); 
		nodo.figlioD = remove(nodo.figlioD, minimo);
		nodo.info = minimo;
		return nodo;
	}//remove
	
	private T minimo(Nodo<T> nodo)
	{	if(nodo.figlioS == null)
			return nodo.info;
		return minimo(nodo.figlioS);
	}//minimo
	
	public void inOrder( List<T> lista ) {
		//inOrder( radice, lista );
		inOrder( radice, lista );
	}//inOrder
	
	private void inOrder( Nodo<T> nodo, List<T> lista) {
		if( radice!=null ) {
			inOrder( nodo.figlioS, lista );
			//visitiamo la radice
			lista.add( nodo.info );
			inOrder( nodo.figlioD, lista );
		}
	}//inOrder
	
	private enum Op{ VISITA, SCRIVI }
	
	public void postOrder_ite( Nodo<T> nodo ) 
	{	record AD<T>(Nodo<T> nodo, Op op) {}; //classe immutabile per simulare le aree dati delle chiamate ricorsive
		Stack<AD> stack = new Stack<>(); //che inserisco nello stack
		while(!stack.isEmpty())
		{	AD ad = stack.pop();
			if(ad.op() == Op.SCRIVI )
			{	System.out.println(ad.nodo() + " ");
			}
			else if(ad.nodo() != null)
			{	stack.push(new AD<T>(ad.nodo(), Op.SCRIVI));
				stack.push(new AD<T>(ad.nodo().figlioD, Op.VISITA));
				stack.push(new AD<T>(ad.nodo().figlioS, Op.VISITA));
			}
		}
	}
	
	public void preOrder( List<T> lista ) {
		preOrder( radice, lista );
	}//preOrder
	
	private void preOrder( Nodo<T> radice, List<T> lista ) {
		if( radice!=null ) {
			lista.add( radice.info );
			preOrder( radice.figlioS, lista );
			preOrder( radice.figlioD, lista );
		}
	}//preOrder
	
	public void postOrder( List<T> lista ) {
		postOrder( radice, lista );
	}//postOrder
	
	private void postOrder( Nodo<T> radice, List<T> lista ) {
		if( radice!=null ) {
			postOrder( radice.figlioS, lista );
			postOrder( radice.figlioD, lista );
			lista.add( radice.info );
		}
	}//postOrder
	
	public void visitaPerLivelli( List<T> lista ) {
		Queue<Nodo<T>> coda=new LinkedList<>();
		if( radice==null ) return;
		coda.offer( radice );
		while( !coda.isEmpty() ) {
			Nodo<T> r=coda.poll();
			lista.add( r.info );
			if( r.figlioS!=null ) coda.offer(r.figlioS);
			if( r.figlioD!=null ) coda.offer(r.figlioD);
		}
	}//visitaPerLivelli
	
	public String toString() {
		var li=new LinkedList<T>();
		inOrder( li );
		var sb=new StringBuilder(200);
		sb.append("[");
		for( T x: li ) {
			sb.append(x+", ");
		}
		if( sb.length()>1 ) sb.setLength( sb.length()-2 );
		sb.append("]");
		return sb.toString();
	}//toString
	
	public Iterator<T> iterator(){ return new ABR_Iterator(); }
	
	private class ABR_Iterator implements Iterator<T>{
		private List<T> lista=new LinkedList<>();
		private Iterator<T> it=null;
		private T cur=null;
		public ABR_Iterator() { 
			ABR.this.inOrder(lista);
			it=lista.iterator();
		}
		public boolean hasNext() {
			return it.hasNext();
		}//hasNext
		public T next() {
			if( !hasNext() ) throw new NoSuchElementException();
			cur=it.next();
			return cur;
		}//next
		public void remove() {
			if( cur==null ) throw new IllegalStateException();
			it.remove();
			ABR.this.remove(cur);
			cur=null;
		}//remove
	}//ABR_Iterator
	
	public static void main( String[] args ) {
		ABR<Integer> abr=new ABR<>();
		abr.add(12); abr.add(-2);
		abr.add(5); abr.add(3);
		abr.add(24); abr.add(15);
		//System.out.println(abr);
		
		var li=new LinkedList<Integer>();
		abr.inOrder(li);
		System.out.println("visita inOrder: "+li);
		li.clear();
		abr.preOrder(li);
		System.out.println("visita preOrder: "+li);
		li.clear();
		abr.postOrder(li);
		System.out.println("visita postOrder: "+li);
		li.clear();
		abr.visitaPerLivelli(li);
		System.out.println("visita per livelli: "+li);
		
		var it=abr.iterator();
		System.out.print("[");
		while( it.hasNext() ) {
			int x=it.next();
			System.out.print(x);
			if( it.hasNext() ) System.out.print(", ");
			it.remove();
		}
		System.out.println("]");
		System.out.println("abr="+abr);
		/*
		abr.remove(12);
		System.out.println(abr);
		*/
	}//main
}//ABR
