package poo.util;

import java.util.Iterator;

public abstract class AbstractQueue<T> implements Queue<T> {
	
	public String toString() {
		StringBuilder sb=new StringBuilder(100);
		sb.append("[");
		Iterator<T> it=this.iterator();
		while( it.hasNext() ) {
			sb.append( it.next() );
			if( it.hasNext() ) sb.append(", ");
		}
		sb.append("]");
		return sb.toString();
	}//toString
	
	public boolean equals( Object x ) {
		if( !(x instanceof Queue) ) return false;
		if( x==this ) return true;
		Queue<T> s=(Queue<T>)x;
		if( this.size()!=s.size() ) return false;
		Iterator<T> it1=this.iterator(), it2=s.iterator();
		while( it1.hasNext() ) {
			if( !it1.next().equals(it2.next()) ) return false;
		}
		return true;
	}//equals
	
	public int hashCode() {
		final int M=83;
		int h=0;
		for( T x: this )
			h=h*M+x.hashCode();
		return h;
	}//hashCode
	
}//AbstractQueue
