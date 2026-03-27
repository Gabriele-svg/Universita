package poo.dizionario;

import java.io.File;
import java.io.IOException;

public interface Documento extends Iterable<String>
{	default int size()
	{	int c = 0;
		for(String e: this)
			c++;
		return c;
	}
	void dizionario() throws IOException;
	void elaboraBrano();
}//Documento
