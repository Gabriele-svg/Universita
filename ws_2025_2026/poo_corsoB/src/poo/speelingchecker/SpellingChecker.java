package poo.speelingchecker;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SpellingChecker
{	private static Set<String> dizionario = new HashSet<>();
	private static Set<String> documento = new HashSet<>();
	public static void main(String []args) throws IOException
	{	try(BufferedReader br = new BufferedReader(new FileReader("dizionario.txt"));
			DataInputStream dis = new DataInputStream(new FileInputStream("documento.txt")))
		{	String parola = br.readLine();
			while(parola != null)
			{	dizionario.add(parola);
				parola = br.readLine();
			}
			StringBuilder sb = new StringBuilder(200);
			for(;;)
			{	try
				{ 	char c = dis.readChar();
					if(c != ' ')
						sb.append(c); 
					else
					{	documento.add(sb.toString());
						sb.delete(0, sb.length() - 1);
					}
				} catch(EOFException e)
				{	break;
				}
			}
		}//Fase di lettura conlcusa
		try(BufferedWriter bw = new BufferedWriter(new FileWriter("proposte_editing.txt")))
		{	for(String st: documento)
			{	StringBuilder sb = new StringBuilder(100);
				String proposta = minDiff(st);
				sb.append("[ "+ st + " " + proposta + " ]");
				bw.write(sb.toString());
			}
		}//Fase di scrittura conclusa
	}
	
	public static String minDiff(String p1)
	{	Iterator<String> it = dizionario.iterator();
		if(!it.hasNext())
			new RuntimeException("Dizionario vuoto");
		String parMin = it.next();
		int min = Similarita.lev(p1, parMin);
		while(it.hasNext())
		{	String pTmp = it.next();
			int minTmp = Similarita.lev(p1, pTmp);
			if(minTmp < min)
			{	parMin = pTmp;
				min = minTmp;
			}
		}
		return parMin;
	}
}







