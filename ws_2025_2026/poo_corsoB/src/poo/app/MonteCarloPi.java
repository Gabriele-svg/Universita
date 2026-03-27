package poo.app;

import poo.geometria.Punto;

public class MonteCarloPi{
	public static void main( String[] args ){
		System.out.println("Approssimazione Monte Carlo di PI");
		final int N=1_000_000;
		int M=0;
		Punto origine=new Punto();
		for( int i=0; i<N; ++i ){
			double x=Math.random()*2-1;
			double y=Math.random()*2-1;
			Punto p=new Punto(x,y);
			double d=origine.distanza(p);
			if( d<=1 ) ++M;
		}
		double pi=4*((double)M/N);
		System.out.printf("Valore approssimato di Pi=%8.5f%n",pi);
		System.out.printf("Math.PI=%8.5f%n",Math.PI);
	}//main
}//MonteCarloPi