package poo.speelingchecker;


public class Similarita
{	public static int lev(String p1, String p2) //la chiave sarà la parola simile, e il valore sarà il numero di differenze
	{	if(p2.length() == 0)
			return p1.length();
		if(p1.length() == 0)
			return p2.length();
		if(p1.charAt(0) == p2.charAt(0))
			return lev(p1.substring(1), p2.substring(1));
		else
		{	int lev1 = lev(p1.substring(1), p2); // differenza tail(a), b
			int lev2 = lev(p1, p2.substring(1)); // differenza a, tail(b)
			int lev3 = lev(p1.substring(1), p2.substring(1)); //differenza tail(a) , tail(b)
			int min = Integer.min(lev1, lev2); // prendo il minimo tra questi tre valori
			min = Integer.min(min, lev3);
			return 1 + min; // lo restituisco con una differenza sicura
		}
	}
}
