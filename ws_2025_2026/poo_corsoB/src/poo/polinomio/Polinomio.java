package poo.polinomio;

import java.util.Iterator;

public interface Polinomio extends Iterable<Monomio>{
	
	default int size() {
		int c=0;
		for( Iterator<Monomio> i=iterator(); i.hasNext(); i.next(),c++ );
		return c;
	}//size
	
	void add( Monomio m ); //astratto
	
	Polinomio factory(); //astratto
	
	default Polinomio add( Polinomio p ) {
		Polinomio somma=factory();
		for( Monomio m: this ) somma.add(m);
		for( Monomio m: p ) somma.add(m);
		return somma;
	}//add
	
	default Polinomio mul( Monomio m ) {
		Polinomio prodotto=factory();
		for( Monomio m1: this ) prodotto.add( m.mul(m1) );
		return prodotto;
	}//mul
	
	default Polinomio mul( Polinomio p ) {
		Polinomio prodotto=factory();
		for( Monomio m: this )
			prodotto=prodotto.add( p.mul(m) );
		return prodotto;
	}//mul
	
	default Polinomio derivata() {
		Polinomio d=factory();
		for( Monomio m: this )
			if( m.grado()>0 )
				d.add( new Monomio( m.coeff()*m.grado(), m.grado()-1 ) );
		return d;
	}//derivata
	
	default double valore( double x ) {
		double v=0.0D;
		for( Monomio m: this )
			v=v+m.coeff()*Math.pow(x, m.grado());
		return v;
	}//valore
	
}//Polinomio

