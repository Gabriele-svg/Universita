package poo.app;

import java.util.Scanner;
public class GiornoDellaSettimana{
	public static void main( String[] args ){
		System.out.println("Giorno della settimana tra 1 e 7");
		Scanner sc=new Scanner( System.in );
		System.out.print("i=");
		int i=sc.nextInt(); sc.nextLine();
		if( i<1 || i>7 ){
			throw new IllegalArgumentException(i+" inatteso come giorno della settimana tra 1 e 7");
		}
		switch( i ){ //i e' il discriminante dello switch
		case 1: System.out.println("Lunedi"); break;
		case 2: System.out.println("Martedi"); break;
		case 3: System.out.println("Mercoledi"); break;
		case 4: System.out.println("Giovedi"); break;
		case 5: System.out.println("Venerdi"); break;
		case 6: System.out.println("Sabato"); break;
		default: System.out.println("Domenica"); break;
		}
		sc.close();
		System.out.println("Bye.");
	}//main
}//GiornoDellaSettimana