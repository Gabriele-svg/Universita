package poo.app;

import java.util.*;

public class TestTokenizer
{	public static void main(String[] args)
	{	Scanner sc = new Scanner(System.in);
		System.out.println("Inserire una nuova stringa");
		String stringa = sc.nextLine();
		StringTokenizer st = new StringTokenizer(stringa, ",;:. ");
		
		while(st.hasMoreTokens())
		{	String tk = st.nextToken();
			System.out.println("Token successivo:" + tk);
		}	
	}

}
