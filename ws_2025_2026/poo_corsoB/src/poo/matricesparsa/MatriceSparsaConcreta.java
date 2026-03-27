package poo.matricesparsa;

public class MatriceSparsaConcreta extends MatriceSparsaAbstract
{	private double [][]mat;

	MatriceSparsaConcreta(int i, int j)
	{	if(i < 1 || j < 1)
			throw new IllegalArgumentException();
		mat = new double[i][j];
	}//MatriceSparsaConcreta
	
	@Override
	public int nr_righe()
	{	return mat.length;
	}//nr_righe

	@Override
	public int nr_colonne()
	{	return mat[0].length;
	}//nr_colonne

	@Override
	public double get(int i, int j)
	{	return mat[i][j];
	}//get

	@Override
	public void set(int i, int j, double v)
	{	mat[i][j] = v;
	}//set

	@Override
	public MatriceSparsaConcreta factory(int nr_righe, int nr_colonne)
	{	return new MatriceSparsaConcreta(nr_righe, nr_colonne);
	}//factory

	@Override
	public MatriceSparsa copia()
	{	MatriceSparsa ms = new MatriceSparsaConcreta(nr_righe(), nr_colonne());
		for(int i = 0; i < nr_righe(); i++)
		{	for(int j = 0; j < nr_colonne(); j++)
			{	ms.set(i, j, get(i, j));
			}
		}
		return ms;
	}//copia	

}
