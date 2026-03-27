package poo.agenda;


import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class AgendinaMap extends AgendaAstratta
{	private Map<Nominativo,Nominativo> tabella = new TreeMap<>(); //come chiave sfrutto cognome e nome, come valore sfrutto tutti i suoi campi
	
	public int size() { return tabella.size(); }
	
	public void svuota() { tabella.clear(); }
	
	public void aggiungi(Nominativo n)
	{	tabella.put(n, n);
	}
	
	public void rimuovi(Nominativo n)
	{	tabella.remove(n);
	}
	
	public Iterator<Nominativo> iterator() { 
		return tabella.values().iterator();
	}

}//AgendinaMap
