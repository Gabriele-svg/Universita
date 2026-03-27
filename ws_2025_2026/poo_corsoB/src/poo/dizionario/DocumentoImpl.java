package poo.dizionario;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.StringTokenizer;

public class DocumentoImpl extends DocumentoAstratto
{	private Set<String> ts;
	private int size = 0;
	private BufferedReader diz;
	private BufferedReader test;
	private ArrayList<String> paroleDizionario = new ArrayList<>();
	private ArrayList<String> paroleTesto = new ArrayList<>();
	
	public DocumentoImpl(String file1, String file2) throws IOException
	{	diz = new BufferedReader(new FileReader(file1));
		test = new BufferedReader(new FileReader(file2));
		StringTokenizer st;
		String line = test.readLine();
		while(line != null)
		{	st = new StringTokenizer(line, " .,:;-_");
			while(st.hasMoreTokens())
				paroleTesto.add(st.nextToken());
			line = test.readLine();
		}
		ts = new HashSet<>();
		dizionario();
		elaboraBrano();
		diz.close();
		test.close();
	}
	
	public int size() { return size; }
	
	
	@Override
	public void dizionario() throws IOException
	{	String line = diz.readLine();
		while(line != null)
		{	paroleDizionario.add(line);	
			line = diz.readLine();	
		}//ciclo lettura parole dal Dizionario
	}
	
	@Override
	public void elaboraBrano()
	{	for(String e: paroleTesto)
		{	if(paroleDizionario.contains(e))
			{	ts.add(e);
				size++;
			}
		}
	}
	
	@Override
	public Iterator<String> iterator()
	{	return ts.iterator();
	}
	
	public static void main(String[] args)
	{
	    try
	    {
	        BufferedReader in = new BufferedReader(
	                new java.io.InputStreamReader(System.in));

	        System.out.print("Nome file dizionario: ");
	        String nomeDiz = in.readLine();

	        System.out.print("Nome file testo: ");
	        String nomeTesto = in.readLine();

	        DocumentoImpl doc = new DocumentoImpl(nomeDiz, nomeTesto);

	        System.out.println("\nParole corrette trovate:");
	        System.out.println(doc);

	    }
	    catch (IOException e)
	    {
	        System.err.println("Errore di I/O: " + e.getMessage());
	    }
	}

}
