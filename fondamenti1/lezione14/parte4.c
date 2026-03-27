#include "utilita.h"

 int sommaMatrice(int **M, int numRighe, int numColonne);
/*
int sommaMatrice(int **M, int numRighe, int numColonne)
{   int ret = 0;
    for(int k = 0; k < numRighe * numColonne; k++)
    {   ret += M[k/numColonne][k % numColonne];
    }
    return ret;
} */

int sommaMatrice(int **M, int numRighe, int numColonne)
{   int ret = 0;
    int i = 0;
    int j = 0;
    for(int k = 0; k < numRighe * numColonne; k++ )
    {   ret += M[i][j];
        if(j != numColonne-1)
        {   j++;
        }
        else
        {   i++;
            j = 0;
        }
    }

}

int sommaAdicenti(int **M, int numRighe, int numColonne,int i, int j)
{   int ret = 0;

    if(i != 0)
    {   ret += M[i - 1][j];
        if(j != 0)
        {   ret += M[i - 1][j - 1];
        }
        if(j != numColonne-1)
        {   ret += M[i - 1][j - 1];
        }
    }
    if (i != numRighe-1)
    {   ret += M[i + 1][j];
        if(j != 0)
        {   ret += M[i + 1][j - 1];
        }
        if(j != numColonne-1)
        {   ret += M[i + 1][j + 1];
        }
    }
    if(j != 0)
    {   ret += M[i][j - 1];
    }
    if(j != numColonne-1)
    {   ret += M[i][j + 1];
    }
    return ret;
}

int main(void)
{   int **M = creaMatriceCasuale(5, 8);
    int *p = {1,0,0,0,0,0,0,0};
    int *c = prodottoMatriceVettore(M, 5, 8 , p);

    stampaArray(c, 8);

    eliminaMatrice(M, 5);
    free(c);

}