#include "utilita.h"

int **prodottoMatriciale(int **M1, int numRigheM1,int numColonneM1,
                         int **M2, int numColonneM2)
{   int **ret = creaMatrice(numRigheM1, numColonneM2);
    for(int i = 0; i < numRigheM1; i++)
    {   for(int j = 0; j < numColonneM2; j++)
        {   int prodottoScalareRigaM1iColonnaM2j = 0;
            for(int k = 0; k < numColonneM1; k++)
            {   prodottoScalareRigaM1iColonnaM2j += M1[i][k] * M2[k][j]; 
            }
            ret[i][j] = prodottoScalareRigaM1iColonnaM2j;
        }
    }
    return ret;
}

int main(void)
{   int **P = creaMatriceCasuale(5,8);
    int **I = creaMatriceIdentita(8);

    stampaMatrice(P, 5, 8);
    int **T = prodottoMatriciale(P, 5, 8, I, 8);
    stampaMatrice(T, 5, 8);

    eliminaMatrice(P,5);
    eliminaMatrice(I,8);
    eliminaMatrice(T,5);
}