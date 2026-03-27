package poo.ricorsione;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.StringTokenizer;

public class ColoraNazioni
{
	private enum Colori
	{	GIALLO, ROSSO, VERDE, NERO
	};

	private int n;
	private Set<Integer>[] confinanti; // per ogni nazione c'è un set di nazioni confinanti
	private Set<Integer>[] stessoColore; // per ogni colore c'è un set di nazioni che hanno ricevuto quel colore
	private int nr_sol = 0;

	public ColoraNazioni(Set<Integer>[] confinanti)
	{	this.n = confinanti.length;
		this.confinanti = confinanti;
		stessoColore = new HashSet[Colori.values().length];
		for (int c = 0; c < stessoColore.length; c++)
			stessoColore[c] = new HashSet<Integer>();
	}// costruttore

	private void coloraNazione( int nazione ) {
		Colori[] colori=Colori.values();
		for( Colori colore: colori ) {
			if(assegnabile(nazione, colore))
			{	assegna(nazione, colore);
				if(nazione == n - 1)
				{	scriviSoluzione();
				}
				else
					coloraNazione(nazione + 1);
				deassegna(nazione, colore);
			}

		}
	}// coloraNazione

	private boolean assegnabile(int nazione, Colori colore)
	{	Set<Integer> confinantiI = confinanti[nazione];
		Set<Integer> copiaConfinanti = new HashSet<>();
		for(Integer x: confinantiI) copiaConfinanti.add(x); // copio il set per non modificarlo fisicamente con retainAll
		Set<Integer> stessoColoreI = stessoColore[colore.ordinal()];
		copiaConfinanti.retainAll(stessoColoreI);
		if (copiaConfinanti.isEmpty())
			return true;
		return false;
	}// assegnabile

	private void assegna(int nazione, Colori colore)
	{	stessoColore[colore.ordinal()].add(nazione);
	}// assegna

	private void deassegna(int nazione, Colori colore)
	{	stessoColore[colore.ordinal()].remove(nazione);
	}// deassegna

	private void scriviSoluzione()
	{	nr_sol++;
		System.out.println("Soluzione nr " + nr_sol);
		for (int nazione = 0; nazione < n; nazione++)
		{
			Colori[] col = Colori.values();
			for (Colori c : col)
			{
				if (stessoColore[c.ordinal()].contains(nazione))
				{
					System.out.println("Nazione: " + nazione + " Colore: " + c);
					break;
				}
			} // for
		} // for-esterno
		System.out.println();
		if (nr_sol == 10)
			System.exit(0);
	}// scriviSoluzione

	public void risolvi()
	{	coloraNazione(0);
	}

	public static void main(String[] args) throws IOException
	{	ColoraNazioni m;
		System.out.println("Colorazione di una mappa di nazioni con soli 4 colori.");
		System.out.print("Quante nazioni ? ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		Set<Integer>[] confinanti = new HashSet[n];
		for (int i = 0; i < n; i++)
			confinanti[i] = new HashSet<Integer>();

		System.out.println("Introduci ora " + n + " righe/nazioni");
		System.out.println("specificando sulla riga h-esima i numeri");
		System.out.println("delle nazioni confinanti con h.");
		System.out.println("I numeri delle nazioni vanno da 0 a " + (n - 1));
		String linea;
		StringTokenizer st;
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		for (int nazione1 = 0; nazione1 < n; nazione1++)
		{	System.out.print("Nazioni/celle confinanti con " + nazione1 + "> ");
			linea = br.readLine();
			st = new StringTokenizer(linea, " ");
			while (st.hasMoreTokens())
			{
				int nazione2 = Integer.parseInt(st.nextToken());
				confinanti[nazione1].add(nazione2);
			}
		}
		m = new ColoraNazioni(confinanti);
		m.risolvi();
		sc.close();
	}// main

}// ColoraNazioni
