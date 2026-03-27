package poo.ricorsione;

import java.util.Iterator;
import java.util.Set;

public class ColoraNazione
{	public static class Nazione
	{	public Colori colore = null; //enum di colori dichiarata nell'outer-class
		public Set<Nazione> confinanti;
		
		public Nazione(Set<Nazione> confinanti)
		{	this.confinanti = confinanti;	
		}//Nazione
	}

	private enum Colori {ROSSO, GIALLO, VERDE, BLU};
	private int n, numSol = 0;
	private Nazione []nazioni;
	
	public ColoraNazione(Nazione []nazioni)
	{	n = nazioni.length;
		this.nazioni = nazioni;
	}//ColoraNazione
	
	public void risolvi() { coloraNazioni(0); }
	
	private void coloraNazioni(int indiceNazione)
	{	Colori[] colori = Colori.values();
		Nazione nazione = nazioni[indiceNazione];
		for(Colori colore: colori)
		{	if(assegnabile(nazione, colore))
			{	assegna(nazione, colore);
				if(indiceNazione == n - 1)
				{	numSol++;
					scriviSoluzione();
				}
				else coloraNazioni(indiceNazione + 1);
				deassegna(nazione);
			}
		}
	}//coloraNazioni
	
	private boolean assegnabile(Nazione nazione, Colori colore)
	{	Iterator<Nazione> it = nazione.confinanti.iterator();
		while(it.hasNext())
		{	Nazione confinanteI = it.next();
			if(colore.equals(confinanteI.colore))
				return false;	
		}
		return true;
	}//assegnabile
	
	private void assegna(Nazione nazione, Colori colore)
	{	nazione.colore = colore;	
	}//assegna
	
	private void deassegna(Nazione nazione)
	{	nazione.colore = null;
	}//deassegna
	
	private void scriviSoluzione()
	{	System.out.println("Soluzione numero: "+ numSol);
		for(int i = 0; i < n; i++)
		{	System.out.println("La nazione "+ i + "ha colore:" + nazioni[i].colore);
		}
	}//scriviSoluzione
	
	public static void main(String[] args) {

	    Nazione[] n = {
	        new Nazione(new java.util.HashSet<>()),
	        new Nazione(new java.util.HashSet<>()),
	        new Nazione(new java.util.HashSet<>()),
	        new Nazione(new java.util.HashSet<>()),
	        new Nazione(new java.util.HashSet<>())
	    };

	    n[0].confinanti.add(n[1]); n[0].confinanti.add(n[2]);
	    n[1].confinanti.add(n[0]); n[1].confinanti.add(n[3]);
	    n[2].confinanti.add(n[0]); n[2].confinanti.add(n[3]); n[2].confinanti.add(n[4]);
	    n[3].confinanti.add(n[1]); n[3].confinanti.add(n[2]);
	    n[4].confinanti.add(n[2]);

	    new ColoraNazione(n).risolvi();
	}

}
