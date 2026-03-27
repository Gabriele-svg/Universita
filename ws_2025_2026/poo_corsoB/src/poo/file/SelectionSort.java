package poo.file;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class SelectionSort
{	/*public static void selection(String nome) throws IOException
	{	DataInputStream dis = new DataInputStream(new FileInputStream(nome));
		DataOutputStream temporaneo1 = new DataOutputStream(new FileOutputStream("src//poo//file//tmp1"));
		DataOutputStream temporaneo2 = new DataOutputStream(new FileOutputStream("src//poo//file//tmp2"));
		int min = 0;
		try
		{	min = dis.readInt();	
		} catch(EOFException e)
		{	dis.close(); temporaneo1.close(); temporaneo2.close();
			return;
		}
		for(;;)
		{	try
			{	int x = dis.readInt();
				if(x < min)
				{	min = x;
				}
				else
				{	temporaneo1.writeInt(x);	
				}
			
			} catch(EOFException e)
			{	temporaneo2.writeInt(min);
				dis.close(); temporaneo1.close(); temporaneo2.close();
				File sorg = new File(nome);
				sorg.delete();
				File tmp = new File("tmp1");
				tmp.renameTo(sorg);
				selection(nome);
			}
		}//for
	}//selection ricorsivo*/
	
	public static void selection(String nome) throws IOException
	{	DataInputStream dis = new DataInputStream(new FileInputStream(nome));
		DataOutputStream temporaneo1 = new DataOutputStream(new FileOutputStream("src//poo//file//tmp1"));
		DataOutputStream temporaneo2 = new DataOutputStream(new FileOutputStream("src//poo//file//tmp2"));
		int min = 0;
		try
		{	min = dis.readInt(); //prendo il primo valore come minimo
		} catch(EOFException e) // se la lista e' vuota e' gia' ordinata
		{	dis.close(); temporaneo1.close(); temporaneo2.close();
			return;
		}
		for(;;) //ciclo continua fino alla fine della lista
		{	try
			{	int x = dis.readInt();
				if(x < min) //trovo il nuovo minimo
				{	min = x;
				}
				else
				{	temporaneo1.writeInt(x); // metto tutti gli elementi più grandi nel file temporaneo 1
				}
			
			} catch(EOFException e1)
			{	temporaneo2.writeInt(min); //inserisco sicuramente il minimo su tmp2
				dis.close(); temporaneo1.close();
				File sorg = new File(nome); //pulisco il file sorgente per farlo diventare il temporaneo della prossima iterazione
				sorg.delete();
				dis = new DataInputStream(new FileInputStream("src//poo//file//tmp1"));
				temporaneo1 = new DataOutputStream(new FileOutputStream(nome));
				try
				{	dis.readInt();
				}catch(EOFException e2) //se sono finiti i valori maggiori del minimo trovato allora ho finito
				{	break;
				}
			}
		}//for
		dis.close(); temporaneo1.close(); temporaneo2.close();
	}//selection iterative

}
