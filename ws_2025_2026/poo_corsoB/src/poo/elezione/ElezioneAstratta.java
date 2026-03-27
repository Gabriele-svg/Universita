package poo.elezione;

public abstract class ElezioneAstratta implements Elezione
{	public String toString()
	{	StringBuilder sb = new StringBuilder(300);
		sb.append("Numero votanti = " + numeroVotanti());
		sb.append("  Maggioranza assoluta = " + maggioranzaAssoluta() + "\n");
		for(int []e : this)
		{	sb.append("[");
			for(int i = 0; i < e.length; i++)
			{	sb.append(e[1]);
				if(i != e.length - 1)
				{	sb.append(", ");
				}
			}
			sb.append("]\n");
		}
		return sb.toString();
	}

}
