#include "utilita.h"

//pensare ai problemi in piccole funzioni semplifica il ragionamento

bool tuttiEDistinti(int ** matrice, int ordine)
{   int c = 0;
    for(int k = 1 ; k <= pow(ordine,2); k++)
    {   if(!contiene(matrice, ordine, k))
        {   return true;
        }         
    }
    return false;
}

bool contiene(int **matrice, int n, int x)
{   for(int i = 0; i < n; i++)
    {   for(int j = 0; j < n; j++)
        {   if(matrice[i][j] == x)
            {   return true;
            }
        }
    }
    return false;
}

int sommaRighe(int **matrice, int numRighe, int numColonne)
{   int ret = 0;
    for(int i = 0; i < numRighe; i++)
    {   int sommaRiga = 0;
        for(int j = 0; j < numColonne; j++)
        {   sommaRiga += matrice[i][j];
        }
        ret += sommaRiga;
    }
    return ret;
}

int sommaColonne(int **matrice, int numRighe, int numColonne)
{   int ret = 0;
    for(int j = 0; j < numColonne; j++)
    {   int sommaColonne = 0;
        for(int i = 0; i < numRighe; i++)
        {   sommaColonne += matrice[i][j];
        }
        ret += sommaColonne;
    }
    return ret;
}

int sommaDiagonaliMatriceQuadrata(int **matrice, int ordine)
{   int ret = 0;
    int sommaDP = 0;
    int sommaDS = 0;
    for(int i = 0; i < ordine; i++)
    {   sommaDP += matrice[i][i];   
        sommaDS += matrice[i][ordine - 1 - i];
    }
}

bool verificaMagica(int **matrice, int ordine)
{   if(tuttiEDistinti(matrice, ordine))
    {   int sommaCol = sommaColonne(matrice, ordine, ordine);
        int sommaRig = sommaRIghe(matrice, ordine, ordine);
        int sommaDiag = sommaDiagonaliMatriceQuadrata(matrice, ordine);
        if(sommaCol == sommaRig == sommaDiag)
        {   return true;
        }
    }
    else
    {   return false;
    }
}