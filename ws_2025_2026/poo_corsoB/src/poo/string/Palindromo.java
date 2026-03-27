package poo.string;

public class Palindromo {	
	String s;
	Palindromo(String stringa){ s = stringa; }
	
	
	public boolean ePalindromo() 
	{	return ePalindromo(0, s.length());
	}
	
	private boolean ePalindromo(int inizio, int fine)
	{	if(inizio >= fine)
			return true;
		else
		{	if(s.charAt(inizio) != s.charAt(fine))
				return false;
			return ePalindromo(inizio - 1, fine  - 1);
		}	
	}
}
