package poo.bag;

import java.util.Comparator;
import java.util.Iterator;

public interface Bag<T> extends Iterable<T>,Comparable<T>
{	default int cardinality() { //usa la tua fantasia
		int c = 0;
		for(T x: this)
			++c;
		return c;
	}

	default void clear() { //usa la tua fantasia
		Iterator<T> it = this.iterator();
		while(it.hasNext())
		{	it.next();
			it.remove();
		}
	}
	
	int	multiplicity( T x ); //ritorna il numero di volte in cui x è presente in this, di seguito abbreviata m(x)
	void add( T x ); //aggiunge una singola occorrenza di x 
	void add( T x, int multiplicity ); //usa la tua fantasia
	void addAll( Bag<T> b ); //usa la tua fantasia
	boolean remove( T x ); //rimuove una singola occorrenza di x e restituisce true se this è modificato
	boolean removeAll( T x ); //rimuove tutte le occorrenze di x in this
	Bag<T> factory(); //usa la tua fantasia 
	Bag<T> factory( Comparator<T> c ); //crea un factor da mantenere ordinato secondo c 
	boolean included( Bag<T> b ); //ritorna true se this  b, ossia: ∀ xthis: this.m(x)≤b.m(x)
	Bag<T> union( Bag<T> b ); //ritorna il bag contenente gli x di this e di b, e con: max(this.m(x),b.m(x))
	Bag<T> difference( Bag<T> b ); //ritorna un nuovo bag this-b: ∀xthis: max(this.m(x)-b.m(x),0)
	Bag<T> intersection( Bag<T> b );//ritorna un bag con gli elem. comuni x, e con min(this.m(x),b.m(x))


}
