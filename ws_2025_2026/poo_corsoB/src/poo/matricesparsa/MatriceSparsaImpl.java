package poo.matricesparsa;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class MatriceSparsaImpl extends MatriceSparsaAbstract
{	private Map<Integer, Map<Integer, Double>> hm;
	private int nr_righe, nr_colonne;
	
	
	public MatriceSparsaImpl(int i, int j, String nomeFile) throws IOException
	{	hm = new HashMap<>();
		nr_righe = i;
		nr_colonne = j;
		String CONTROLLO = "i=\\d+\\s+j=\\d+\\s+v=\\d+(\\.\\d+)?";
		BufferedReader br = new BufferedReader(new FileReader(nomeFile));
		String line = br.readLine();
		StringTokenizer st;
		double []val = new double[3];
		while(line != null)
		{	if(!line.matches(CONTROLLO))
				throw  new IllegalArgumentException("File Malformato");
			st = new StringTokenizer(line, "= ");
			int k = 0;
			while(st.hasMoreTokens())
			{	String token = st.nextToken();
				if(token.matches("(\\d+|\\d+\\.\\d+)"))
				{	val[k] = Double.parseDouble(token);
					k++;
				}
			}
			hm.put((int)val[0], new HashMap<>());
			Map<Integer, Double> hmInterna= hm.get((int)val[0]);
			hmInterna.put((int)val[1], val[2]);
			line = br.readLine();
		}
		br.close();
	}//MatriceSparsaImpl
	
	public MatriceSparsaImpl(int i, int j)
	{	nr_righe = i;
		nr_colonne = j;
		hm = new HashMap<>();
		for(int k = 0; k < nr_righe; k++)
		{	hm.put(k, new HashMap<>());
		}
	}

	@Override
	public int nr_righe()
	{	return nr_righe;
	}

	@Override
	public int nr_colonne()
	{	return nr_colonne;
	}

	@Override
	public double get(int i, int j)
	{	if(i < 0 || i > nr_righe || j < 0 || j > nr_colonne)
			throw new IndexOutOfBoundsException();
		Double elemento = hm.get(i).get(j);
		if(elemento == null) return 0D;
		return elemento;
	}

	@Override
	public void set(int i, int j, double v)
	{	if(i < 0 || i > nr_righe || j < 0 || j > nr_colonne)
			throw new IndexOutOfBoundsException();
		if(v == 0 && hm.containsKey(i))
		{	Map<Integer,Double> interna = hm.get(i);
			if(interna.containsKey(j)) interna.remove(j);
			return;
		}
		if(hm.containsKey(i))
		{	Map<Integer,Double> interna = hm.get(i);	
			interna.put(j, v);
			return;
		}
		hm.put(i, new HashMap<>());
		Map<Integer,Double> interna = hm.get(i);	
		interna.put(j, v);
	}

	@Override
	public MatriceSparsa factory(int nr_righe, int nr_colonne)
	{	return new MatriceSparsaImpl(nr_righe, nr_colonne);
	}

	@Override
	public MatriceSparsa copia()
	{	MatriceSparsa ret = new MatriceSparsaImpl(nr_righe, nr_colonne);
		for(int i = 0; i < nr_righe; i++)
		{	for(int j = 0; j < nr_colonne; j++)
			{	ret.set(i, j, get(i, j));
			}
		}
		return ret;
	}
}//MatriceSparsaImpl
