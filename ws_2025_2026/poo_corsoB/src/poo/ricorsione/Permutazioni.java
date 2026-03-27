package poo.ricorsione;

public class Permutazioni{
	
   public static void main( String []args ){
      int a[]={1, 2, 3};
      permuta( a, 0 );
   }//main
   
   static void permuta( int []a, int i ){
      if( i==a.length-1 ) 
    	  	System.out.println( java.util.Arrays.toString(a) );
      else{
          for( int j=i; j<a.length; ++j ){
              int park=a[i]; a[i]=a[j]; a[j]=park; //scambia a[i] con a[j]
              permuta( a, i+1 );
              park=a[i]; a[i]=a[j]; a[j]=park; 
	    }
      }
   }//permuta
   
}//Permutazioni


