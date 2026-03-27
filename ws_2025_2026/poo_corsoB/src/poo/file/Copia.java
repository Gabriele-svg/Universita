package poo.file;
import java.io.*;
public class Copia{
	public static void main( String []args ) throws IOException {
	    int dato=-1; //int e non byte
	    try( InputStream source=new FileInputStream("c:\\poo-file\\f3.dat");
	    		 OutputStream dest=new FileOutputStream("c:\\poo-file\\f4.dat");){
	    		 for(;;){
	    			dato=source.read();
	    			if( dato==-1 ) break; //end of file di f1
	    			dest.write( dato );
	    		 }//for
	    }
	}//main
}//Copia
