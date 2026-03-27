package poo.string;

import java.util.*;

public class Valutatore
{	private String expr;
	private StringTokenizer st;
	public Valutatore(String expr)
	{	//verificare che expr sia corretta e non vuota
		this.expr = expr; //si accetta l'aliasing quando le stringhe sono immutabili	
	}
	
	public int valutaOperando(StringTokenizer st) //qui o siamo su una parentesi tonda o su un numero
	{	String tk = st.nextToken();
		if(tk.charAt(0) == '(') return valutaEspressione(st);
		else return Integer.parseInt(tk);
	} //valutaOperando
	
	public int valutaEspressione(StringTokenizer st)
	{	int ris = valutaOperando(st);
		while(st.hasMoreTokens())
		{	char op = st.nextToken().charAt(0);
			if(op == ')') return ris; // già sviluppata una sotto espressione in ()
			//sicuramente dopo l'operatore c'è un altro operando
			int opnd = valutaOperando(st);
			switch (op)
			{	case '+': ris = ris + opnd; break;
				case '-': ris = ris - opnd; break;
				case '*': ris = ris * opnd; break;
				case '/': ris = ris / opnd; break;
				default : throw new RuntimeException("Espressione malformata." + op);
			}	
		}
		return ris;
	}
	
	public int valuta()
	{	st = new StringTokenizer(expr, "+-/*()", true);//con true chiedo anche di restituirmi i delimitatori	
		return valutaEspressione(st);
	}
	
	public String toString()
	{	return expr;
	}//toString
}

/*
 * Riceve un'espressione aritmetica tipo: 5+4*3-7/2+9
 * Per seguire la matematica metto tra parentesi le cose da fare prima
 * 5+(4*3)-(7/2)+9
 * 
 * 
 */
