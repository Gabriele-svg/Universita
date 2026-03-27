package poo.elezione;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.StringTokenizer;

public class ElezioneImpl extends ElezioneAstratta
{	//consiglio usare linked list
	int schedeNulle = 0;
	int n;
	List<int[]> schede;
	
	public ElezioneImpl(int n, String nomeFile) throws IOException
	{	if(n <= 1) throw new IllegalArgumentException("Numero schede non valido");
		schede = new LinkedList<>();
		this.n = n;
		String CONTROLLO = "(\\d+\\s+){" + (n - 1) + "}\\d+";
		BufferedReader br = new BufferedReader(new FileReader(nomeFile));
		String linea = br.readLine();
		while(linea != null)
		{	linea = linea.trim();
			if(!linea.matches(CONTROLLO))
			{	++schedeNulle;
			}
			else
			{	StringTokenizer st = new StringTokenizer(linea, " ");
				int[] scheda = new int[n];
				int indiceScheda = 0;
				while(st.hasMoreTokens())
				{	scheda[indiceScheda] = Integer.parseInt(st.nextToken());
					++indiceScheda;
				}
				boolean schedaValida = true;
				for(int i = 0; i < this.n && schedaValida; i++)
				{	if(scheda[i] <= 0 || scheda[i] > n)
					{	++schedeNulle;
						schedaValida = false;
					}
					for(int j = i + 1; j < this.n && schedaValida; j++)
					{	if(scheda[i] == scheda[j])
						{	++schedeNulle;
							schedaValida = false;
						}
					}	
				}
				if(schedaValida) schede.add(scheda);
			}
			linea = br.readLine();
		}
		br.close();
	}

	@Override
	public int schedeNulle()
	{	return schedeNulle;
	}

	@Override
	public Iterator<int[]> iterator()
	{	return schede.iterator();
	}
	
	public static void main(String []args)
	{	Scanner sc = new Scanner(System.in);
		System.out.println("Dammi l'indirizzo del file di testo contente le schede");
		String nomeFile = sc.nextLine();
		System.out.println("Dammi il numero di candidati presenti");
		int candidati = sc.nextInt();
		sc.close();
		try
		{	ElezioneImpl ei = new ElezioneImpl(candidati, nomeFile);
			System.out.println("Il sistema di votazioni è il seguente: ");
			System.out.println(ei);
			int []vincitore = ei.scrutinio();
			if(vincitore[0] == -1 && vincitore[1] == -1)
				System.out.println("PARITA'");
			else
			{	System.out.println("Il vincitore è il candidato numero <<" + vincitore[0] + ">> con <<" + vincitore[1] + ">> voti.");
				
			}
		} catch(IOException e)
		{	System.out.println("File inserito corrotto");
		}
	}
}//ElezioneImpl
