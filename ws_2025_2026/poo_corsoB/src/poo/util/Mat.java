package poo.util;

public final class Mat {//classe di utilita'
	
	private Mat() {}
	
	private static double EPSILON=1.0E-7;
	
	public static int mcd( int n, int m ) {//algoritmo di Euclide
		if( n<=0 || m<=0 )
			throw new IllegalArgumentException("I parametri devono essere positivi.");
		int r=0; //fittizio
		do {
			r=n%m;
			n=m; m=r;
		}while( r!=0 );
		return n;
	}//mcd
	
	public static int mcm( int n, int m ) {
		if( n<=0 || m<=0 )
			throw new IllegalArgumentException("I parametri devono essere positivi.");		
		return (n*m)/mcd(n,m);
	}//mcm

	public static boolean sufficientementeProssimi( final double x, final double y ) {
		if( Math.abs(x-y)<=EPSILON ) return true;
		return false;
	}//sufficientementeProssimi
	
}//Mat
