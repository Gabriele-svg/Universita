package poo.file;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

public class MergeFile
{	public static void merge(String nome1, String nome2) throws IOException
	{	try(RandomAccessFile f1 = new RandomAccessFile(new File(nome1), "rw");
		RandomAccessFile f2 = new RandomAccessFile(new File(nome2), "rw");
		DataOutputStream f3 = new DataOutputStream(new FileOutputStream("f3")))
		{	long pos1 = 0;
			long pos2 = 0;
			while(pos1 < f1.length() && pos2 < f2.length())
			{	int x = f1.readInt();
				int y = f2.readInt();
				if(x <= y)
				{	f3.writeInt(x);
					f2.seek(pos2);
					pos1 = f1.getFilePointer();
				}
				else
				{	f3.writeInt(y);
					f1.seek(pos1);
					pos2 = f2.getFilePointer();
				}
			}
			while(pos1 < f1.length())
			{	f3.writeInt(f1.readInt());
				pos1 = f1.getFilePointer();
			}	
			while(pos2 < f2.length())
			{	f3.writeInt(f2.readInt());
				pos2 = f2.getFilePointer();
			}
		}
		try (DataInputStream leggiF3 = new DataInputStream(new FileInputStream("f3")))
		{
			for(;;)
			{	try
				{	leggiF3.readInt();
				} catch(EOFException e){ break; }
			
		}
		}
	}
}
