package poo.file;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class InsertionSort {
	static void insertion( String nome, int x ) throws IOException{
		DataInputStream dis=new DataInputStream(
			new FileInputStream(nome) );
		DataOutputStream dos=new DataOutputStream(
			new FileOutputStream("c:\\poo-file\\tmp") );
		boolean flag=false;
		int y=0; //fittizio
		for(;;) {
			try {
				y=dis.readInt(); 
				if( y>=x ) {
					flag=true; break;
				}
				else 
					dos.writeInt(y);
			}catch( EOFException e ) {
				break;
			}
		}
		dos.writeInt(x);
		if( flag ) {//ricopia su dos il residuo di dis
			dos.writeInt(y); //y is pending
			for(;;) {
				try {
					y=dis.readInt();
					dos.writeInt(y);
				}catch( EOFException e ) {
					break;
				}
			}
		}
		dis.close(); dos.close();
		DataInputStream temporaneo=new DataInputStream(
			new FileInputStream("c:\\poo-file\\tmp")	);
		for(;;) {
			try {
				y=temporaneo.readInt();
				System.out.println(y);
			}catch( EOFException e) {
				break;
			}
		}
		temporaneo.close();	
		//operazioni di manutenzione
		File sorg=new File(nome);
		sorg.delete();
		File temp=new File("c:\\poo-file\\tmp");
		temp.renameTo(sorg);
	}//insertion
	public static void main( String[] args ) throws IOException{
		Scanner sc=new Scanner( System.in );
		System.out.print("Fornisci il nome esterno di un file di interi> ");
		String nomeFile=sc.nextLine();
		System.out.print("Fornisci l'intero da inserire in ordine nel file> ");
		int x=sc.nextInt(); sc.nextLine();
		insertion( nomeFile, x );
	}//main
}//InsertionSort
