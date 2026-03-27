package poo.app;
import poo.util.Array;

public class TestArray{
	public static void main( String[] args ){
		int[] v={10,9,8,7,6,5,4,3,2,1}; //esempio
		Array.scrivi( v );
		Array.bubbleSort(v);
		Array.scrivi( v );
		int x=5;
		int p=Array.ricercaBinaria(v,x);
		if( p<0 ) System.out.println(x+" non si trova nell'array");
		else System.out.println(x+" esiste in posizione "+p+" dell'array");
    }//main
}//TestArray