package poo.app;
import poo.util.Matrici;

public class TestMatrici{
	public static void main( String[] args ){
		double[][] a={
			{1,5,3},
			{-2,4,7},
			{4,1,2}
		}; //esempio
		System.out.println("Matrice di partenza");
		Matrici.scrivi( a );
		double d=Matrici.determinanteL(a);
		System.out.println("determinante(a)="+d);
		double[][] inv=Matrici.matriceInversa(a);
		System.out.println("Matrice inversa di a");
		double[][] id=Matrici.mul(a,inv);
		System.out.println("Matrice mun(a,inv)");
		Matrici.scrivi(id);
    }//main
}//TestMatrici