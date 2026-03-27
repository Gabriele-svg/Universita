package poo.geometria;

public class Disco extends Punto implements FiguraPiana{
	private double raggio;
	public Disco( double raggio ) {
		super(); //invoco il costruttore di default di Punto
		this.raggio=raggio;
	}
	public Disco( double x, double y, double raggio ) {
		super(x,y);
		this.raggio=raggio;
	}
	public Disco( Disco d ) {
		super( d.getX(), d.getY() );
		raggio=d.raggio;
	}
	public Disco( Punto p, double raggio ) {
		super(p.getX(),p.getY());
		this.raggio=raggio;
	}
	
	public double getRaggio() { return raggio; }
	
	public double perimetro() { return 2*Math.PI*raggio; }
	
	public double area() { return raggio*raggio*Math.PI; }
	
	public String toString() {
		return "Disco("+super.getX()+","+super.getY()+" raggio="+raggio+")";
	}//toString
	
	public static void main( String[] args ) {
		Punto p=new Punto(3,7);
		
		Disco d=new Disco( 2,9,5 );
		
		System.out.println(d);
		double per=d.perimetro();
		double area=d.area();
		System.out.println("perimetro="+per+" area="+area);
		
		double dist=d.distanza(p); //p.distanza(d);
		
		System.out.println("distanza tra "+p+" e disco "+d+" ="+dist);
		
		p=d;
		System.out.println(p);
		System.out.println("p e' istanza di Disco ?"+(p instanceof Disco));
		
		Disco d1=(Disco)p;
		System.out.println("area="+d1.area());
		
	}
}//Disco
