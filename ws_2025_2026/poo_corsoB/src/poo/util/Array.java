package poo.util;
import java.util.Scanner;

public final class Array{

	private Array(){};

	public static void leggi( double[] a ){
		Scanner sc=new Scanner( System.in );
		System.out.println("Fornisci gli "+a.length+" elementi di un vettore di reali");
		for( int i=0; i<a.length; ++i ){
			System.out.print("a["+i+"] =");
			a[i]=sc.nextDouble(); sc.nextLine();
		}
		sc.close();
	}//leggi

	public static void leggi( int[] a ){
		Scanner sc=new Scanner( System.in );
		System.out.println("Fornisci gli "+a.length+" elementi di un vettore di reali");
		for( int i=0; i<a.length; ++i ){
			System.out.print("a["+i+"] =");
			a[i]=sc.nextInt(); sc.nextLine();
		}
		sc.close();
	}//leggi

	public static void scrivi( double[] v ){
		for( int i=0; i<v.length; ++i ){
			System.out.printf("%10.2f",v[i]);
		}
		System.out.println();
	}//scrivi

		public static void scrivi( int[] v ){
			for( int i=0; i<v.length; ++i ){
				System.out.printf("%8d",v[i]);
			}
			System.out.println();
	}//scrivi

	public static int ricercaLineare( int[] a, int x ){
		//array a ordinato/disordinato
		//si ritorna l'indice della prima occorrenza di x in a, o -1 se x non si trova in a
		for( int i=0; i<a.length; ++i )
			if( a[i]==x ) return i;
		return -1;
	}//ricercaLineare


	public static int ricercaLineare( double[] a, double x ){
		//array a ordinato/disordinato
		//si ritorna l'indice della prima occorrenza di x in a, o -1 se x non si trova in a
		for( int i=0; i<a.length; ++i )
			if( a[i]==x ) return i;
		return -1;
	}//ricercaLineare

	public static int ricercaBinaria( int[] a, int x ){
		//a e' atteso ordinato. Si ritorna l'indice della prima
		//occorrenza di x in a, o -1 se la ricerca fallisce
		int inf=0, sup=a.length-1;
		while( inf<=sup ){
			int med=(inf+sup)/2;
			if( a[med]==x ) return med;
			if( a[med]>x ) sup=med-1;
			else inf=med+1;
		}
		return -1;
	}//ricercaBinaria

	public static int ricercaBinaria( double[] a, double x ){
		//a e' atteso ordinato. Si ritorna l'indice della prima
		//occorrenza di x in a, o -1 se la ricerca fallisce
		int inf=0, sup=a.length-1;
		while( inf<=sup ){
			int med=(inf+sup)/2;
			if( a[med]==x ) return med;
			if( a[med]>x ) sup=med-1;
			else inf=med+1;
		}
		return -1;
	}//ricercaBinaria
/*
	public static void bubbleSort( double[] v ){
		if( v.length<=1 ) return;
		boolean scambi=true; //pessimismo
		while( scambi ){
			scambi=false; //ottimismo
			for( int i=1; i<v.length; ++i )
				if( v[i-1]>v[i] ){
					double park=v[i-1];
					v[i-1]=v[i]; v[i]=park;
					scambi=true;
				}
		}
	}//bubbleSort

	public static void bubbleSort( int[] v ){
		if( v.length<=1 ) return;
		boolean scambi=true; //pessimismo
		while( scambi ){
			scambi=false; //ottimismo
			for( int i=1; i<v.length; ++i )
				if( v[i-1]>v[i] ){
					int park=v[i-1];
					v[i-1]=v[i]; v[i]=park;
					scambi=true;
				}
		}
	}//bubbleSort
*/
	public static void bubbleSort( int[] v ){
		if( v.length<=1 ) return;
		boolean scambi=true; //pessimismo
		int ius=v.length; //per partire
		while( scambi ){
			scambi=false; //ottimismo
			int j=ius;
			for( int i=1; i<j; ++i )
				if( v[i-1]>v[i] ){
					int park=v[i-1];
					v[i-1]=v[i]; v[i]=park;
					scambi=true;
					ius=i; //indice dell'ultimo scambio
				}
		}
	}//bubbleSort

		public static void bubbleSort( double[] v ){
			if( v.length<=1 ) return;
			boolean scambi=true; //pessimismo
			int ius=v.length; //per partire
			while( scambi ){
				scambi=false; //ottimismo
				int j=ius;
				for( int i=1; i<j; ++i )
					if( v[i-1]>v[i] ){
						double park=v[i-1];
						v[i-1]=v[i]; v[i]=park;
						scambi=true;
						ius=i; //indice dell'ultimo scambio
					}
			}
	}//bubbleSort

	public static void selectionSort( double[] v ){
		if( v.length<=1 ) return;
		for( int j=v.length-1; j>0; --j ){
			int iMax=0; //indice del massimo
			for( int i=1; i<=j; ++i )
				if( v[i]>v[iMax] ) iMax=i;
			//scambia v[iMax] con l'ultimo elemento disordinato v[j]
			double park=v[j];
			v[j]=v[iMax]; v[iMax]=park;
		}
	}//selectionSort

	public static void selectionSort( int[] v ){
		if( v.length<=1 ) return;
		for( int j=v.length-1; j>0; --j ){
			int iMax=0; //indice del massimo
			for( int i=1; i<=j; ++i )
				if( v[i]>v[iMax] ) iMax=i;
			//scambia v[iMax] con l'ultimo elemento disordinato v[j]
			int park=v[j];
			v[j]=v[iMax]; v[iMax]=park;
		}
	}//selectionSort

	public static void insertionSort( double[] v ){
		if( v.length<=1 ) return;
		for( int i=1; i<v.length; ++i ){
			//"togliamo l'elemento" v[i]
			double x=v[i];
			int j=i;
			while( j>0 && v[j-1]>x ){//sposta in avanti v[j-1]
				v[j]=v[j-1];
				--j;
			}
			//poni x in v[j]
			v[j]=x;
		}
	}//insertionSort

	public static void insertionSort( int[] v ){
		if( v.length<=1 ) return;
		for( int i=1; i<v.length; ++i ){
			//"togliamo l'elemento" v[i]
			int x=v[i];
			int j=i;
			while( j>0 && v[j-1]>x ){//sposta in avanti v[j-1]
				v[j]=v[j-1];
				--j;
			}
			//poni x in v[j]
			v[j]=x;
		}
	}//insertionSort

	public static double distanza( double[] v1, double[] v2 ){
		//un array di n elementi reali costituisce un punto nello spazio R^n, in cui
		//gli elementi rappresentano le coordinate del punto.
		//costruire e ritornare la distanza Euclidea tra v1 e v2
		return 0; //TODO
	}//distanza
	
	
	public static <T extends Comparable<? super T>> int ricercaBinaria(Vector<T> v, T x) //quando siamo nella creazione di un metodo si usa sempre extends mai implements
	//T deve essere una classe di java che disponga della comparabilità presente anche in una sua superclasse
	{	int inf = 0, sup = v.size() - 1;	
		while(inf < sup)
		{	int med = (inf + sup) / 2;
			if(v.get(med).equals(x)) return med;
			if(v.get(med).compareTo(x) > 0) sup = med - 1;
			else inf = med + 1;
		}
		return -1;
	} //ricercaBinaria
	
	public static <T extends Comparable<? super T>> void heapSort(T []array)
	{	Heap<T> heap = new Heap<>(array.length);
		for(int i = 0; i < array.length; i++)
		{	heap.add(array[i]);			
		}
		for(int i = 0; i < array.length; i++)
		{	array[i] = heap.remove();
		}
	}//heapSort
}//Array