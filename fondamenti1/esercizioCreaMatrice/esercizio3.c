#include "utilita.h"

int **sottoMatrice(int **matrice, int numRighe, int numColonne)
{   if(numRighe == numColonne)
    {   return matrice;
    }
    else if(numRighe < numColonne)
    {   int dim = numRighe;
        int **ret = malloc(dim * sizeof(int*));
        for(int i = 0; i < dim; i++)
        {   ret[i] = malloc(dim * sizeof(int));
        }
        for(int i = 0; i < dim; i++)
        {   for(int j = 0; j < dim; j++)
            {   ret[i][j] = matrice[i][j];
            }
        }
    }

    else if(numColonne < numRighe)
    {   int dim = numColonne;
        int **ret = malloc(dim * sizeof(int*));
        for(int i = 0; i < dim; i++)
        {   ret[i] = malloc(dim * sizeof(int));
        }
        for(int i = 0; i < dim; i++)
        {   for(int j = 0; j < dim; j++)
            {   ret[i][j] = matrice[i][j];
            }
        }
    }

}