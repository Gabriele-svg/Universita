package poo.matricesparsa;

public interface MatriceSparsa
{	int nr_righe();
	int nr_colonne();
	double get(int i, int j);
	void set(int i, int j, double v);
	default MatriceSparsa add(MatriceSparsa ms)
	{	if(nr_righe() != ms.nr_righe() || nr_colonne() != ms.nr_colonne()) 
			throw new IllegalArgumentException("Matrici di dimensioni diverse");
		MatriceSparsa ret = copia();
		for(int i = 0; i < nr_righe(); i++)
		{	for(int j = 0; j < nr_colonne(); j++)
			{	ret.set(i, j, ret.get(i, j) + ms.get(i, j));
			}
		}
		return ret;
	}//add
	default MatriceSparsa mul(MatriceSparsa ms)
	{	if(nr_righe() != ms.nr_righe() || nr_colonne() != ms.nr_colonne()) 
			throw new IllegalArgumentException("Matrici di dimensioni diverse");
		MatriceSparsa ret = copia();
		for(int i = 0; i < nr_righe(); i++)
		{	double elementoI = 0;
			for(int j = 0; j < nr_colonne(); j++)
			{	for(int k = 0; k < nr_colonne(); k++)
				{	elementoI = ret.get(i, j) * ret.get(j, k);
				}
				ret.set(i,j, elementoI);
			}
		}
		return ret;	
	}//mul
	default MatriceSparsa mul(double scalare)
	{	MatriceSparsa ret = copia();
		for(int i = 0; i < nr_righe(); i++)
		{	for(int j = 0; j < nr_colonne(); j++)
			{	ret.set(i, j, ret.get(i, j) * scalare);
			}
		}
	return ret;		
	}//mul
	MatriceSparsa factory(int nr_righe, int nr_colonne);
	MatriceSparsa copia();
	default double determinanteG()
	{	if(nr_righe() != nr_colonne())
			throw new IllegalArgumentException(); 
		double d = 1;
		int n_scambi = 0;
		MatriceSparsa ms = copia();
		for(int i = 0; i < ms.nr_righe(); i++)
		{	double pivot = ms.get(i, i);
			for(int j = i; j < ms.nr_righe(); j++)
			{	double divisore = ms.get(j, i) / pivot;
				for(int k = i; j < ms.nr_colonne(); k++)
				{	++n_scambi;
					ms.set(j, k, get(j, k) / divisore - get(i, k));
				}
			}
		}
		return ((n_scambi % 2 == 0) ? d : -d);
	}//determinanteG
}//MatriceSparsa
