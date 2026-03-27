package poo.app;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class TestCoda
{	public static void main(String []args)
	{	System.out.println("Simulazione di una fila d'attesa al supermercato");
		System.out.println("Comandi: aA nome INVIO pP INVIO qQ INVIO");
		Scanner sc = new Scanner(System.in);
		String COMANDO = "([aA]\\s+\\w+ | [pP] | [qQ])";
		Queue<String> coda = new LinkedList<>();
		loop: for(;;)
		{	System.out.print(">> ");
			String linea = sc.nextLine();
			if(!linea.matches(COMANDO))
			{	System.out.println("Linea di comando sconosciuta");
				continue;
			}
			char com = Character.toUpperCase(linea.charAt(0));
			switch(com)
			{	case 'Q':
					System.out.println("Situazione coda: "+ coda);
					break loop;
				case 'A':
					int i = linea.lastIndexOf(' ');
					String nick = linea.substring(i + 1);
					coda.offer(nick);
					System.out.println("Arriva: " + nick);
					break;
				default:
					if(coda.isEmpty()) 
						break;
					else
					{	String primo = coda.poll();
						System.out.println("Esce: " + primo);
						break;
					}
			}//switch
			System.out.println("Coda: " + coda);
					
		}//for
		sc.close();
	}//main
}//TestCoda
