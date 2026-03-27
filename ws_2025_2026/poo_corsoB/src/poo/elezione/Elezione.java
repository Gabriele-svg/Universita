package poo.elezione;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public interface Elezione extends Iterable<int[]>
{	default int numeroCandidati() //ritorna il numero di candidati
	{	Iterator<int[]> it = this.iterator();
		if(!it.hasNext())
		{	throw new IllegalArgumentException("Non ci sono votanti");
		}
		else
		{	return it.next().length;
		}
			
	}//numeroCandidati
	default int numeroVotanti()//numero delle schede valide
	{	int c = 0;
		for(int []e: this)
		{	++c;
		}
		return c;
	}//numeroVotanti
	default int maggioranzaAssoluta() { return (numeroVotanti() / 2) + 1; }
	int schedeNulle();
	default int[]	scrutinio()
	{	Map<Integer,Integer> voti = new HashMap<>();
		Map<Integer, Integer> eliminati = new HashMap<>();
		List<Integer> minimiVotati;
		int[] ret = {-1, -1};
		int faseConteggio = 0;
		int minimoValore = 0;
		while(true) //itero fino a quando non trovo un vincitore o fin quando non finisco i votanti
		{	for(int[] e: this) //qui aggiungo i voti ai candidati
			{	if(eliminati.isEmpty()) 
				{	if(!voti.containsKey(e[0]))
					{	voti.put(e[0], 1);
					}
					else // in caso opposto incremento il valore
					{	voti.put(e[0], voti.get(e[0]) + 1);
					}
				}
				else if(eliminati.containsKey(e[faseConteggio - 1]) && !eliminati.containsKey(e[faseConteggio]))
				{	int numPreferenza = eliminati.get(e[faseConteggio]);
					voti.put(e[numPreferenza], voti.get(e[numPreferenza]) + 1);		
				}
			}
			if(voti.isEmpty()) return ret;
			Set<Integer> chiavi = voti.keySet();
			Iterator<Integer> it = chiavi.iterator();
			minimiVotati = new ArrayList<>();
			if(it.hasNext()) // prendo un valore di riferimento per il minimo e inizio a cercare un possibile vincitore
			{	int temp = it.next();
				if(voti.get(temp) > maggioranzaAssoluta())
				{	ret[0] = temp; ret[1] = voti.get(temp);
					return ret;
				}
				minimoValore = voti.get(temp);
				minimiVotati.add(temp);
			}
			while(it.hasNext()) // e dopo cerco il/i valore/valori minimo/minimi nella mappa dei voti e continuo la ricerca del possibile vincitore
			{	int temp = it.next();
				if(voti.get(temp) > maggioranzaAssoluta())
				{	ret[0] = temp; ret[1] = voti.get(temp);
					return ret;
				}
				if(voti.get(temp) < minimoValore) //se è minore di quelli possibili trovati fin'ora svuoto la lista dei minimi e aggiungo il nuovo valore trovato
				{	minimiVotati.clear();
					minimiVotati.add(temp);
					minimoValore = voti.get(temp);
				}
				else if(voti.get(temp) == minimoValore) //se hanno stesso valore aggiungo semplicemente il nuovo valore
					minimiVotati.add(temp);
			}
			for(int e: minimiVotati)
			{	voti.remove(e);
				eliminati.put(e, faseConteggio + 1);
			}
			++faseConteggio;
		}
	} //scrutinio
}//Elezione
