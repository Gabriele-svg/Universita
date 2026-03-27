package poo.util;

import java.util.Iterator;

public abstract class AbstractVector<T> implements Vector<T>{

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
	
	public boolean equals( Object o ) {
		if( !( o instanceof Vector) ) return false;
		if( o==this ) return true;
		Vector<T> v=(Vector)o;
		if( this.size()!=v.size() ) return false;
		for( int i=0; i<size(); ++i )
			if( !get(i).equals(v.get(i)) ) return false;
		return true;
	}//equals
	
	public int hashCode() {
		final int M=43;
		int h=0;
		for( int i=0; i<size(); ++i )
			h=h*M+get(i).hashCode();
		return h;
	}//hashCode
	
}//AbstractVector
