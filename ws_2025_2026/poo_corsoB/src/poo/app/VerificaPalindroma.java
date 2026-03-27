package poo.app;

import java.util.Scanner;
import java.util.Stack;

public class VerificaPalindroma
{	public static void main(String []args)
	{	Scanner sc = new Scanner(System.in);
		String LINEA = "\\w+\\$\\w+";
		System.out.println("Fornisci una linea fatta così string1$string2");
		String linea = sc.nextLine();
		sc.close();
		if(!linea.matches(LINEA))
			throw new IllegalArgumentException("La linea è stata forumlata in modo errato");
		Stack<Character> stack = new Stack<>(); 
		int i = linea.indexOf('$');
		int j = 0;
		while(j < i)
		{	char c = linea.charAt(j);
			stack.add(c);
			j++;
		}
		j = i + 1;
		while(j < linea.length())
		{	char c1 = linea.charAt(j);
			try
			{	char c2 = stack.pop();
				if(c1 != c2) {
					System.out.println(linea + " non è palindorma");
					System.exit(-1);
				}
				j++;
			}
			catch(RuntimeException e)
			{	System.out.println(linea + "non è palindroma");
				System.exit(-1);
			}
		}
		if(!stack.empty())
			System.out.println(linea + " non è palindroma");
		else System.out.println(linea + " è palindroma");
	}//main

}//VerificaPalindroma
