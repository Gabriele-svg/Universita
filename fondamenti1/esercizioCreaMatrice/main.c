#include "utilita.h"

int **costruisciMatrice(int **matrice, int numRighe, int numColonne);
int sommaAdicenti(int **M, int numRighe, int numColonne,int i, int j);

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


int **costruisciMatrice(int **matrice, int numRighe, int numColonne)
{   bool **ret = malloc(numRighe * sizeof(bool*)); //creo la matrice di booleani 
    for(int i = 0; i < numRighe; i++)
    {   ret[i] = malloc(numColonne * sizeof(bool));
    }

    for(int i = 0; i < numRighe; i++)
    {   for(int j = 0; j < numColonne; j++)
        {   if(i == 0 || j == 0 || i == numRighe-1 || j == numColonne-1) //imposto un if per settare a false tutti gli elementi sulle colonne
            {   ret[i][j] = false;
            }
            else
            {   if(matrice[i][j] == sommaAdicenti(matrice, numRighe, numColonne, i , j)) //richiamo la matrice della somma degli adiacenti per gli altri elementi
                {   ret[i][j] = true; //se l'elemento sarà la somma degli adiacenti valore = vero
                }   
                else
                {   ret[i][j] = false; //se l'elemento non equivale alla somma degli adiacenti valore = falso
                }
            }
        }
    }
    return ret;
}

int main(void)
{   int **M  = creaMatriceIdentita(6);
    bool **R = costruisciMatrice(M, 6, 6);

    stampaMatrice(M, 6, 6);
    puts("");
    stampaMatrice(R, 6, 6);

    eliminaMatrice(M, 6);
    eliminaMatrice(R, 6);
}