package poo.agenda;

public class Nominativo implements Comparable<Nominativo>
{	private String nome, cognome, prefisso, telefono;
	public Nominativo(String nome, String cognome, String prefisso, String telefono)
	{	this.nome = nome;
		this.cognome = cognome;
		this.prefisso = prefisso;
		this.telefono = telefono;
	} //Nominativo
	
	public String getNome() { return nome; }
	public String getCognome() { return cognome; }
	public String getPrefisso() { return prefisso; }
	public String getTelefono() { return telefono; }
	
	@Override
	public int compareTo(Nominativo n)
	{	if(	this.cognome.compareTo(n.cognome) < 0 ||
			this.cognome.equals(n.cognome) &&
			this.nome.compareTo(n.nome) < 0)
			return -1;
		return 1;
	} //compareTo
	
	public String toString()
	{	return cognome+" "+nome+" "+prefisso+" "+telefono;
		
	} //toString
	
	public boolean equals(Object x)
	{	if( !( x instanceof Nominativo) )
		{	return false;
		}
		if( x == this)
		{	return true;
		}
		Nominativo n = (Nominativo)x;
		return(nome == n.nome && cognome == n.cognome);
	} //equals
	
	public int hashcode()
	{	final int M = 13;
		int h = 0;
		h = h * M + cognome.hashCode();
		h = h * M + nome.hashCode();
		return h;
	} //hashCode
} //Nominativo

