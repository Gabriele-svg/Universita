package poo.app;

import java.util.Scanner;

public class EquazioneDi2Grado{
	public static void main( String[] args ){
		System.out.println("Risoluzione di una equazione di 2 grado");
		double a=0, b=0, c=0;
		Scanner sc=new Scanner( System.in ); //apertura di sc sulla tastiera
		System.out.print("a=");
		a=sc.nextDouble(); sc.nextLine();
		System.out.print("b=");
		b=sc.nextDouble(); sc.nextLine();
		System.out.print("c=");
		c=sc.nextDouble(); sc.nextLine();
		double delta=b*b-4*a*c;
		if( delta>=0 ){
			if( delta==0 ) System.out.println("x1=x2="+(-b/(2*a)));
			else{
				double x1=(-b+Math.sqrt(delta))/(2*a);
				double x2=(-b-Math.sqrt(delta))/(2*a);
				System.out.println("x1="+x1+" x2="+x2);
			}
		}
		else{
			System.out.println("Non esistono radici reali");
		}
		sc.close();
	}//main
}//EquazioneDi2Grado