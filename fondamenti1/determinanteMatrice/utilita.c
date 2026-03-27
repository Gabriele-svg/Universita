#include "utilita.h"

int **creaMatrice(int numRighe, int numColonne)
{   int **ret = malloc(numRighe * sizeof(int*));
    for(int i = 0; i < numRighe; i++)
    {   ret[i] = malloc(numColonne * sizeof(int));
    }
    return ret;
}

int **creaMatriceNulla(int numRighe, int numColonne)
{   int **ret = creaMatrice(numRighe,numColonne);
    for(int i = 0; i < numRighe; i++)
    {   for(int j = 0; j < numColonne; j++)
        {   ret[i][j] = 0;
        }
    }
    return ret;
}

int **creaMatriceQuadrata(int ordine)
{   return creaMatrice(ordine, ordine);
}

int **creaMatriceIdentita(int ordine)
{   int **ret = creaMatriceQuadrata(ordine);
    for(int i = 0; i < ordine; i++)
    {   for(int j = 0; j < ordine; j++)
        {   ret[i][j] = (i == j ? 1 : 0);
        }
    }
    return ret;
}

int **creaMatriceCasuale(int numRighe, int numColonne)
{   int **ret = creaMatrice(numRighe, numColonne);
    srand(time(NULL));
    for(int i = 0; i < numRighe; i++)
    {   for(int j = 0; j < numColonne; j++)
        {   ret[i][j] = rand() % 101;
        }
    }
    return ret;
}

void eliminaMatrice(int **matrice, int numRighe)
{   for(int i = 0; i < numRighe; i++)
    {   free(matrice[i]);
    }
    free(matrice);
}    

void stampaMatrice(int **matrice, int numRighe, int numColonne)
{   for(int i = 0; i < numRighe; i++)
    {   for(int j = 0; j < numColonne; j++)
        {   printf("%5d ", matrice[i][j]);
        }
        puts("");
    }
}

int *estraiRiga(int **matrice, int numColonne, int i)
{   int *ret = malloc(numColonne * sizeof(int));
    for(int j = 0; j < numColonne; j++)
    {   ret[j] = matrice[i][j];
    }
    return ret;
}

int *estraiColonna(int **matrice, int numRighe, int j)
{   int *ret = malloc(numRighe * sizeof(int));
    for(int i = 0; i < numRighe; i++)
    {   ret[i] = matrice[i][j];
    }
    return ret;
}

void scambiaRighe(int **matrice, int i1, int i2)
{   int *t = matrice[i1];
    matrice[i1] = matrice[i2];
    matrice[i2] = t;
}

void scambiaColonne(int **matrice, int numRighe, int j1, int j2)
{   for(int i = 0; i < numRighe; i++)
    {   int t = matrice[i][j1];
        matrice[i][j1] = matrice[i][j2];
        matrice[i][j2] = t;
    }
}

int **prodottoMatriceScalare(int **matrice, int numRighe, int numColonne, int scalare)
{   int **ret = creaMatrice(numRighe,numColonne);
    for(int i = 0; i < numRighe; i++)
    {   for(int j = 0; j < numColonne; j++)
        {   ret[i][j] = matrice[i][j] * scalare;
        }
    }
    return ret;
}

int *prodottoMatriceVettore(int **M, int numRigheM, int numColonneM, int *vettore)
{   int *ret = malloc(numRigheM * sizeof(int));
    for(int i = 0; i < numRigheM; i++)
    {   int *rigaMi = estraiRiga(M,numColonneM,i);
        ret[i] = prodottoScalare(rigaMi, vettore, numColonneM);
    }
    return ret;
}

int **prodottoMatrici(int **M1, int numRigheM1, int numColonneM1,
                        int **M2, int numColonneM2)
{   int **ret = creaMatrice(numRigheM1, numColonneM2);
    for(int i = 0; i < numRigheM1; i++)
    {   for(int j = 0; j < numColonneM2; j++)
        {   /* ALTERNATIVA: 
            int *rigaM1i = estraiRiga(M1,numColonneM1,i);
            int *colonnaM2j = estraiColonna(M2, numColonneM1, j);
            ret[i][j] = prodottoScalare(rigaM1i, colonnaM2j, numColonneM1);
            free(colonnaM2j);
            free(rigaM1i);*/
            int prodottoScalareRigaM1iColonnaM2j = 0;
            for(int k = 0; k < numColonneM1; k++)
            {   prodottoScalareRigaM1iColonnaM2j += M1[i][k] * M2[k][j];
            }
            ret[i][j] = prodottoScalareRigaM1iColonnaM2j;
        }
    }
    return ret;
}

int **trasposta(int **M, int numRigheM, int numColonneM)
{   int **ret = creaMatrice(numColonneM, numRigheM);
    for(int i = 0; i < numRigheM; i++)
    {   for(int j = 0; j < numColonneM; j++)
        {   ret[j][i] = M[i][j];
        }
    }
    return ret;
}

bool eDiagonale(int **M, int ordine)
{   for(int i = 0; i < ordine; i++)
    {   for(int j = 0; j < ordine; j++)
        {   if(i != j && M[i][j] != 0)
            {   return false;
            }
        }
    }
    return true;
}

int *prodottoVettoreScalare(int *vettore, int dimensione, int scalare)
{   int *ret = malloc(dimensione * sizeof(int));
    for(int i = 0; i < dimensione; i++)
    {   ret[i] = vettore[i] * scalare;
    }
    return ret;
}

int prodottoScalare(int *vettore1, int *vettore2, int dimensione)
{   int ret = 0;
    for(int i = 0; i < dimensione; i++)
    {   ret += vettore1[i] * vettore2[i];
    }
    return ret;
}

void stampaArray(int *array, int dimensione)
{   printf("[");
    for(int i = 0; i < dimensione; i++)
    {   printf("%d", array[i]);
        if(i != dimensione - 1)
        {   printf(", ");
        }
    }
    puts("]");
}

void invertiArray(int *array, int dimensione)
{   for(int i = 0; i < dimensione / 2; i++)
    {   int t = array[i];
        array[i] = array[dimensione - 1 - i];
        array[dimensione - 1 - i] = t;
    }
}