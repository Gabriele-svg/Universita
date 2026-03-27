package poo.ricorsione;

public class NRegine
{	private int n, numSol;
	private boolean [][]board;
	
	public NRegine(int n)
	{	if(n <= 3)
		{	throw new IllegalArgumentException();
		}
		board = new boolean[n][n];
		for(int i = 0; i < n; i++)
		{	for(int j = 0; j < n; j++)
			{	board[i][j] = false;
			}
		}
	}
	
	public void risolvi()
	{	collocaRegina(0);
	}
	
	private void collocaRegina(int rig) //tentativo
	{	for(int col = 0; col < n; col++)
		{	if(assegnabile(rig, col))
			{	assegna(rig, col);
				if(rig == n - 1)
				{	stampaSoluzione();
				numSol++;
				}
				else
				{	collocaRegina(rig + 1);
				}
				deassegna(rig, col);
			}
		}
			
	}

	private void deassegna(int rig, int col)
	{	board[rig][col] = false;
	}

	private void stampaSoluzione()
	{	for(int i = 0; i < n; i++)
		{	for(int j = 0; j < n; j++)
			{	if(board[i][j] == false)
				{	System.out.print("* ");
				}
				else
				{	System.out.print("R ");
				}
			}
			System.out.println("");
		}
		System.out.println("numero soluzioni = " + numSol);
	}

	private void assegna(int rig, int col)
	{	board[rig][col] = true;
	}

	private boolean assegnabile(int rig, int col)
	{	for(int i = rig - 1; i >= 0; i--)
			if(board[i][col] == true)
				return false;
		for(int i = rig - 1, j = col + 1; i >= 0 && j < n; i --, j++)
			if(board[i][j] == true)
				return false;
		for(int i = rig - 1, j = col - 1; i >= 0 && j >= 0; i --, j--)
			if(board[i][j] == true)
				return false;
		return true;
	}
}