package poo.giochi;

import java.util.Scanner;

public class Guess{
	public static void main( String[] args ){
		System.out.println("Programma Guess");
		Scanner sc=new Scanner( System.in );
		System.out.println("Ho pensato un numero tra 1 e 10");
		int num=(int)Math.round((Math.random()*9+1));
		System.out.print("Quale ? ");
		int scelta=sc.nextInt(); sc.nextLine();
		if( scelta==num )
			System.out.println("BRAVO! Si! Proprio "+num);
		else
			System.out.println("Mi spiace! Avevo pensato "+num+" non "+scelta);
		sc.close();
   }//main
}//Guess