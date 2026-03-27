package poo.agenda;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class AgendinaSet extends AgendaAstratta
{	private Set<Nominativo> tabella = new TreeSet<>(); //non servono costruttori perché ci sono quelli di default se l'utente non ne mette neanche uno

	public int size(){	return tabella.size(); }
	
	public void svuota() { tabella.clear(); }
	
	public Iterator<Nominativo> iterator() { return tabella.iterator(); }
	
	public void aggiungi(Nominativo n)
	{	tabella.remove(n); //ricordarsi per i prossimi codici di non fare controlli inutili, questa è un'ottima opzione
		tabella.add(n);
	}
	
	public void rimuovi(Nominativo n)
	{	tabella.remove(n);
	}
	
	
	
}
