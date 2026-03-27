package poo.app;
import java.util.Scanner;

public class Mate{

	static long fattoriale( int n ){
		if( n<0 ) throw new RuntimeException(n+" invalido!");
		if( n==0 ) return 1;
		long fat=1;
		for( int i=2; i<=n; ++i ) fat=fat*i;
		return fat;
	}//fattoriale

	static int potenza( int a, int n ){
		if( n<0 ) throw new RuntimeException("L'esponente dev'essere non negativo!");
		int pot=1;
		for( int i=1; i<=n; ++i ) pot=pot*a;
		return pot;
	}//potenza

	public static void main( String[] args ){
		System.out.println("Calcoli matematici");
		Scanner sc=new Scanner( System.in );
		System.out.print("Fornisci N per calcolare N! : ");
		int n=sc.nextInt(); sc.nextLine();
		long f=fattoriale(n);
		System.out.println(n+"!="+f);
		System.out.print("Fornisci base a intera per calcolo potenza : ");
		int a=sc.nextInt(); sc.nextLine();
		System.out.print("Fornisci esponente intero n non negativo : ");
		n=sc.nextInt(); sc.nextLine();
		int pot=potenza(a,n);
		System.out.println(a+"^"+n+"="+pot);
		sc.close();
   }//main
}//Mate