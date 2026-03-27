package poo.geometria;

public class Punto{
	private double x, y; //variabili di istanza o campi
	public Punto(){//costruttore di default
		this(0,0);
	}
	public Punto( double x, double y ){//costruttore normale
		this.x=x; this.y=y;
	}
	public Punto( Punto p ){//costruttore di copia
		x=p.x; y=p.y;
	}
	//metodi accessori
	public double getX(){ return x; }//getX
	public double getY(){ return y; }//getY

	public double distanza( Punto p ){
		return Math.sqrt( (p.x-this.x)*(p.x-this.x)+(p.y-this.y)*(p.y-this.y) );
	}//distanza

	//metodi mutatori
	public void muovi( double x, double y ){
		this.x=x; this.y=y;
	}//muovi

	public String toString(){
		return "Punto("+String.format("%1.2f",x)+","+String.format("%1.2f",y)+")";
	}//String

	public static void main( String[] args ){
		Punto p0=new Punto();
		Punto p1=new Punto( 3.5,-4.789321 );
		Punto p2=new Punto( 4, 5 );
		Punto p3=new Punto( p2 );
		Punto p4=p0;

		System.out.println("p0="+p0);
		p0.muovi( -1, -2 ); //invio del messaggio muovi all'oggetto p0

		System.out.println("p0="+p0);
		System.out.println("p4="+p4);

		double d=p2.distanza(p1); //p1.distanza(p2);
		System.out.println("d="+d);

		System.out.println("p1="+p1+" p1.getX()="+p1.getX());


	}//main

}//Punto