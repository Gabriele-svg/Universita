package poo.geometria;

import poo.util.Mat;

public class Triangolo implements FiguraPiana{
	private Punto p1, p2, p3;
	private double a, b, c;
	
	public enum Tipo{ Equilatero, Isoscele, Scaleno, Rettangolo }; //solo 4 oggetti Tipo sono ammessi

	public Triangolo(Punto p1, Punto p2, Punto p3){//costruttore normale
		this.p1=new Punto(p1); this.p2=new Punto(p2); this.p3=new Punto(p3);
		a=p1.distanza(p2); b=p2.distanza(p3); c=p3.distanza(p1);
		if( a>=b+c || b>=a+c || c>=a+b )
			throw new IllegalArgumentException("Triangolo inesistente!");
	}

	public Triangolo( Triangolo t ){
		this.p1=new Punto(t.p1); this.p2=new Punto(t.p2); this.p3=new Punto(t.p3);
		this.a=t.a; this.b=t.b; this.c=t.c;
	}

	public double perimetro(){
		return a+b+c;
	}//perimetro

	public double area(){
		double s=(a+b+c)/2;
		return Math.sqrt( s*(s-a)*(s-b)*(s-c) );
	}//area

	public Punto[] vertici(){
		Punto[] v=new Punto[3];
		v[0]=new Punto(p1); v[1]=new Punto(p2); v[2]=new Punto(p3);
		return v;
	}//vertici

	public String toString(){
		return "Triangolo("+p1+","+p2+","+p3+")";
	}//toString

	public Tipo tipo() {
		if( Mat.sufficientementeProssimi(a,b) && Mat.sufficientementeProssimi(b,c) ) 
			return Tipo.Equilatero;
		if( Mat.sufficientementeProssimi(a,b)||Mat.sufficientementeProssimi(b,c)|| Mat.sufficientementeProssimi(a,c) )
			return Tipo.Isoscele;
		//if ( rettangolo ) return Tipo.Rettangolo; //TODO
		return Tipo.Scaleno;
	}////tipo

	public static void main( String[] args ){
		Punto p=new Punto(2,5);
		Punto q=new Punto(3,7);
		Punto r=new Punto(0,4);
		Triangolo t=new Triangolo(p,q,r); //p,q,r sono argomenti o parametri attuali
		System.out.println(t);
		p.muovi(0,0); q.muovi(-3,-6);
		System.out.println(t);
		double area=t.area();
		double perimetro=t.perimetro();
		System.out.printf("area=%1.2f perimetro=%1.2f%n",area,perimetro);
		System.out.println(t);
		System.out.println( t.tipo() );
	}//main

}//Triangolo