package poo.razionali;

import poo.util.Mat;

public class Razionale{
	private int num, den; //variabili di istanza o campi dell'oggetto
	private static int contAdd, contAll; //variabili di classe

	public Razionale( int num, int den ){
		if( den==0 ) throw new IllegalArgumentException("Denominatore null!");

		if( num==0 ){
			this.num=num;
			this.den=(den<0)?den*(-1):den;
			return;
		}

		final int MCD=Mat.mcd(Math.abs(num), Math.abs(den));

		this.num=num/MCD; this.den=den/MCD;
		if( den<0 ){
			this.den=this.den*(-1);
			this.num=this.num*(-1);
		}
	}

	public Razionale( Razionale r ){
		this.num=r.num; this.den=r.den;
	}

	public int getNum(){ return num; }
	public int getDen(){ return den; }

	public Razionale add( Razionale r ){
		++contAdd; ++contAll;
		int MCM=Mat.mcm( this.den,r.den );
		return new Razionale( (MCM/this.den)*this.num+(MCM/r.den)*r.num, MCM );
	}//add

	public Razionale mul( Razionale r ){
		++contAll;
		return new Razionale( this.num*r.num, this.den*r.den );
	}//mul

	public Razionale mul( int s ){
		++contAll;
		return new Razionale( this.num*s, this.den );
	}//mul

	public Razionale div( Razionale r ){
		++contAll;
		return new Razionale( this.num*r.den, this.den*r.num );
	}//div

	public String toString(){
		++contAll;
		if( num==0 ) return "0";
		return ""+num+"/"+den;
	}//toString
	
	public static double statisticaAdd() {
		return (double)contAdd/contAll;
	}//statisticaAdd
	
}//Razionale