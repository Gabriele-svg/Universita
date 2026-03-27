package poo.app;

import java.util.Scanner;

public class CognomeNome
{	public static void main(String[] args)
	{	System.out.println("Fornisci cognome e nome di una persona");
		Scanner sc = new Scanner(System.in);
		String linea = sc.nextLine();
		linea = linea.trim();
		int i = linea.indexOf(' ');
		String cognome = linea.substring(0, i);
		
		/*
		int j = i + 1;
		while(j < linea.length() && linea.charAt(j) == ' ') j++; //così in caso di più di uno spazio dopo il cognome 
		*/
		
		int j = linea.lastIndexOf(' '); //altro metodo per togliere gli spazi di mezzo
		String nome = linea.substring(j + 1); //sino a length()
		sc.close();
	}

}
