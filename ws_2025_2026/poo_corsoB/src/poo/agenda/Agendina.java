package poo.agenda;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.StringTokenizer;

public interface Agendina extends Iterable<Nominativo>{
	
	default int size() {
		int c=0;
		Iterator<Nominativo> it=this.iterator();
		while( it.hasNext() ) { it.next(); ++c; }
		return c;
	}//size
	
	default void svuota() {
		Iterator<Nominativo> it=this.iterator();
		while( it.hasNext() ) { 
			it.next(); it.remove();
		}		
	}//svuota
	
	void aggiungi( Nominativo n );
	
	default void rimuovi( Nominativo n ) {
		Iterator<Nominativo> it=this.iterator();
		while( it.hasNext() ) {
			Nominativo x=it.next();
			if( x.equals(n) ) { it.remove(); return; }
			if( x.compareTo(n)>0 ) return;
		}
	}//rimuovi
	
	default Nominativo cerca( Nominativo n ) {
		Iterator<Nominativo> it=this.iterator();
		while( it.hasNext() ) {
			Nominativo x=it.next();
			if( x.equals(n) ) return x;
			if( x.compareTo(n)>0 ) return null;
		}
		return null;
	}//cerca
	
	default Nominativo cerca( String prefisso, String telefono ) {
		Iterator<Nominativo> it=this.iterator();
		while( it.hasNext() ) {
			Nominativo x=it.next();
			if( x.getPrefisso().equals(prefisso) && x.getTelefono().equals(telefono) )
				return x;
		}
		return null;
	}//cerca
	
	default void salva( String nomeFile ) throws IOException{
		PrintWriter pw=new PrintWriter( new FileWriter(nomeFile) ); //apertura in scrittura
		Iterator<Nominativo> it=this.iterator();
		while( it.hasNext() ) {
			Nominativo n=it.next();
			pw.println(n); //invoca il toString di n
		}
		pw.close();
	}//salva
	
	default void ripristina( String nomeFile ) throws IOException{
		BufferedReader br=new BufferedReader( new FileReader(nomeFile) );
		String linea=null, cog=null, nom=null, pre=null, tel=null;
		this.svuota();
		for(;;) {
			linea=br.readLine();
			if( linea==null ) break;
			StringTokenizer st=new StringTokenizer( linea, " -" );
			cog=st.nextToken(); nom=st.nextToken(); pre=st.nextToken();
			tel=st.nextToken();
			Nominativo n=new Nominativo(cog,nom,pre,tel);
			this.aggiungi(n);
		}
		br.close();
	}//ripristina
	
}//Agendina
