package poo.date;

import java.util.GregorianCalendar;

public record Data(int g, int m, int a) implements Comparable<Data>{
	public enum Campo{ GIORNO, MESE, ANNO }
	private static GregorianCalendar gc = new GregorianCalendar();
	
	public Data{ //costruttore compatto
		if( g<=0 || m<=0 || m>12 || a<0 || g>durata(m,a) )
			throw new IllegalArgumentException();
	}
	
	public Data( Data d ) {
		this(d.g(), d.m(), d.a());
	}
	
	public Data() {
		this(gc.get( GregorianCalendar.DAY_OF_MONTH ), 
				gc.get( GregorianCalendar.MONTH )+1, 
				gc.get( GregorianCalendar.YEAR ));
	}
	
	public static int durata( int m, int a ) {	
		if( m<=0 || m>12 || a<0 )
			throw new IllegalArgumentException("Dati illegali.");
		int d=0;
		switch( m ) {
			case 1: case 3: case 5: case 7: 
			case 8: case 10: case 12: d=31; break;
			case 2: d=bisestile(a)?29:28; break;
			default: d=30;
		}
		return d;
	}//durata
	
	public static boolean bisestile( int a ) {
		if( a<0 ) throw new IllegalArgumentException("Anno illegale.");
		if( a%4!=0 ) return false;
		if( a%100==0 && a%400!=0 ) return false;
		return true;
	}//bisestile
	
	public Data giornoDopo() {
		int g1=g, m1=m, a1=a;
		if( g==durata(m,a) ) {
			g1=1;
			if( m==12 ) {
				m1=1; ++a1;
			}
			else {
				++m1;
			}
		}
		else {
			++g1;
		}
		Data d=new Data( g1, m1, a1 );
		return d;
	}//giornoDopo
	
	public int distanza( Data d ) {
		//ritorna il numero di giorni che ci sono tra this e d
		Data d1=this, d2=d; //ipotesi d1 < d2
		if( this.compareTo(d)>0 ) { d1=d; d2=this; }
		int cg=0;
		Data tmp=d1; //si inizializza con aliasing su d1
		while( tmp.compareTo(d2)<0 ) {
			++cg;
			tmp=tmp.giornoDopo(); //tmp ora riferisce un nuovo oggetto Data restituito da giornoDopo()
		}
		return cg;
	}//distanza
	
	public int compareTo( Data x ) {
		Data d=(Data)x;
		//confronta this con d
		if( a<d.a || a==d.a && m<d.m || a==d.a && m==d.m && g<d.g ) return -1;
		if( a==d.a && m==d.m && g==d.g ) return 0;
		return 1;
	}//compareTo
	
	public static void main( String[] args ) {
		Data oggi=new Data();
		System.out.println(oggi);
		
		System.out.println("oggi instanceof Data? "+(oggi instanceof Data));
		
		Data data=new Data(31,12,2024);
		System.out.println(data);
		Data domani=oggi.giornoDopo();
		System.out.println("Domani dovrebbe essere il "+domani);
		System.out.println("Il giorno dopo di "+data+" e' "+data.giornoDopo());
		int dist=oggi.distanza(data);
		System.out.println("Numero di giorni tra "+oggi+" e "+data+"="+dist);
		
		int giorno=oggi.g();
		System.out.println("Giorno di oggi="+giorno);
	}//main
	
}//Data
