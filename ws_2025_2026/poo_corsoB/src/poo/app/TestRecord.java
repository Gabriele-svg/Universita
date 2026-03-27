package poo.app;

record Pair(int a , double b)
{	public Pair //nei record posso costruirmi dei construttori compatti, che non mettono lista dei parametri ma li usano implicitamente, che vengono eseguiti prima del costruttore canonico, i costruttori canonici partono sempre
	{	if (a < 0)
		{	throw new IllegalArgumentException();
		}
	}
	public Pair()
	{	this(0,0);
	}
	public int compareTo(Pair p)
	{	if (this.a < p.a || this.a == p.a && this.b == p.b) return -1;
		if (this.equals(p)) return 0;
		return 1;	
	}
}


public class TestRecord
{	public static void main(String []args)
	{	Pair p = new Pair(2, 4.5); // costruttore canonico
		System.out.println(p);
	
	}

}
