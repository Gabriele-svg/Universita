package poo.file;

import java.io.*;
import java.util.*;

public class Crea{
	public static void main( String []args )throws IOException {
	   //per semplicita’ non si usa la bufferizzazione
       System.out.println("Fornisci una serie di interi uno per linea sino a linea vuota");
	   Scanner sc=new Scanner( System.in );
	   int x=0;
	   try( FileOutputStream f=new FileOutputStream("c:\\poo-file\\f3.dat");
			DataOutputStream dos=new DataOutputStream(f); ){
		   for(;;){
			   System.out.print("int>");
			   String linea=sc.nextLine();
			   if( linea.length()==0 ) break;
			   x=Integer.parseInt(linea); 
			   dos.writeInt( x );
		   }
	   }

   	   //visualizza contenuto di f3.dat
   	   DataInputStream dis=new DataInputStream( 
   			   new FileInputStream("c:\\poo-file\\f3.dat") ); //apre il file in lettura
   	   System.out.println();
   	   System.out.println("Contenuto del file");
   	   for(;;){
   		  try{
   		     x=dis.readInt();
   		  }catch( EOFException e ){ break; }
   		  System.out.println( x );
   	   }//for
   	   dis.close();
  }//main
}//Crea


