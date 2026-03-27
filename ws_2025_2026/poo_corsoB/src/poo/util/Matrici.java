package poo.util;

import java.util.Scanner;

public final class Matrici
{

	private Matrici()
	{
	};

	public static void leggi(double[][] a)
	{
		// a o e' quadrata o rettangolare
		Scanner sc = new Scanner(System.in);
		System.out.println("Fornisci gli elementi " + a.length + "x" + a[0].length + " di una matrice di reali");
		for (int i = 0; i < a.length; ++i)
			for (int j = 0; j < a[i].length; ++j)
			{
				System.out.print("a[" + i + "][" + j + "] =");
				a[i][j] = sc.nextDouble();
				sc.nextLine();
			}
		sc.close();
	}// leggi

	public static void scrivi(double[][] m)
	{
		for (int i = 0; i < m.length; ++i)
		{
			for (int j = 0; j < m[i].length; ++j)
				System.out.printf("%10.2f", m[i][j]);
			System.out.println();
		}
	}// scrivi

	public static double[][] add(double[][] a, double[][] b)
	{
		if (a.length != b.length || a[0].length != b[0].length)
			throw new IllegalArgumentException("Matrici incompatibili per l'addizione");
		double[][] somma = new double[a.length][a[0].length];
		for (int i = 0; i < a.length; ++i)
			for (int j = 0; j < a[i].length; ++j)
				somma[i][j] = a[i][j] + b[i][j];
		return somma;
	}// add

	public static double[][] mul(double s, double[][] a)
	{
		double[][] ris = new double[a.length][a[0].length];
		for (int i = 0; i < a.length; ++i)
			for (int j = 0; j < a[i].length; ++j)
				ris[i][j] = s * a[i][j];
		return ris;
	}// mul

	public static double[][] mul(double[][] a, double[][] b)
	{
		if (a[0].length != b.length)
			throw new IllegalArgumentException("Matrici incompatibili per la moltiplicazione");
		double[][] prod = new double[a.length][b[0].length];
		for (int i = 0; i < prod.length; ++i)
			for (int j = 0; j < prod[i].length; ++j)
			{
				double ps = 0;
				for (int k = 0; k < a[i].length; ++k)
					ps = ps + a[i][k] * b[k][j];
				prod[i][j] = ps;
			}
		return prod;
	}// mul

	public static double[][] minore(double[][] a, int r, int c)
	{
		// a puo' essere indifferentemente quadrata o rettangolare
		// si ammette che tutte le righe di a abbiano la stessa lunghezza
		// Suggerisco di controllare anche questa proprieta'
		if (r < 0 || r >= a.length || c < 0 || c >= a[0].length)
			throw new IllegalArgumentException("Indici r e/o c illegali");

		double[][] m = new double[a.length - 1][a[0].length - 1]; // matrice minore

		for (int i = 0; i < a.length; ++i)
			for (int j = 0; j < a[i].length; ++j)
			{
				if (i < r && j < c)
					m[i][j] = a[i][j];
				else if (i < r && j > c)
					m[i][j - 1] = a[i][j];
				else if (i > r && j < c)
					m[i - 1][j] = a[i][j];
				else if (i > r && j > c)
					m[i - 1][j - 1] = a[i][j];
			}

		return m;
	}// minore

	public static double determinanteL(double[][] a)
	{
		// determinante secondo la regola di Laplace
		for (int i = 0; i < a.length; ++i)
			if (a[i].length != a.length)
				throw new IllegalArgumentException("La matrice non e' quadrata");
		if (a.length == 1)
			return a[0][0]; // matrice degenere con un solo elemento
		if (a.length == 2)
			return a[0][0] * a[1][1] - a[0][1] * a[1][0];
		int i = 0; // certamente esiste la riga 0
		double d = 0;
		for (int j = 0; j < a.length; ++j)
		{
			int segno = (i + j) % 2 == 0 ? 1 : -1;
			d = d + segno * a[i][j] * determinanteL(minore(a, i, j));
		}
		return d;
	}// determinanteL
	
	public static double determinanteG(double [][]m)
	{	for(int i = 0; i < m.length; i++)	
		{	if(m.length != m[i].length)	throw new IllegalArgumentException("La matrice non e' quadrata");
		}
		double d = 1;
		for(int i = 0; i < m.length; i++)
		{	double pivot = m[i][i];
			for(int j = i + 1; j < m.length; j++)
			{	double divisore = m[j][i] / pivot;
				for(int k = i; k < m.length; k++)
				{	m[j][k] = m[j][k] / divisore - m[i][k];	
				}
			}
			d+=m[i][i];
		}
		return d;
	}//determinanteG

	public static double[][] trasposta(double[][] a)
	{
		// a puo' essere indifferentemente quadrata o rettangolare
		// fare ii dovuti controlli
		double[][] t = new double[a[0].length][a.length];
		for (int i = 0; i < a.length; ++i)
			for (int j = 0; j < a[i].length; ++j)
				t[j][i] = a[i][j];
		return t;
	}// trasposta

	public static double[][] matriceInversa(double[][] a)
	{
		// a deve essere quadrata
		for (int i = 0; i < a.length; ++i)
			if (a[i].length != a.length)
				throw new IllegalArgumentException("La matrice non e' quadrata");
		double detA = determinanteL(a);
		if (detA == 0)
			throw new IllegalArgumentException("Determinante nullo. Non esiste la matrice inversa");
		int n = a.length; // per semplificare la notazione
		double[][] cA = new double[n][n];
		for (int i = 0; i < n; ++i)
			for (int j = 0; j < n; ++j)
			{
				int segno = (i + j) % 2 == 0 ? 1 : -1;
				cA[i][j] = (segno * determinanteL(minore(a, i, j))) / detA;
			}
		return trasposta(cA);
	}// matriceInversa

	public static void main(String[] args)
	{
		System.out.println("Algebra di matrici");
		double[][] a =
		{
				{ 2, 5, -1 },
				{ 3, 5, 0 },
				{ 4, 8, 2 } };
		double[][] b = new double[3][3];
		leggi(b);
		System.out.println("Matrice a");
		scrivi(a);
		System.out.println("Matrice b");
		scrivi(b);
		double[][] s = add(a, b);
		double[][] p = mul(a, b);
		System.out.println("Matrice somma");
		scrivi(s);
		System.out.println("Matrice prodotto");
		scrivi(p);
		double[][] m = minore(a, 0, 1);
		System.out.println("Matrice minore di a quando r=0 c=1");
		scrivi(m);
	}// main
}// Matrici