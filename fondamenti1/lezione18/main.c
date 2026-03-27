#include "utilita.h"

//passaggio di parametri al main

//la prassi del passaggio di matrici nello stack a funzioni prevede che si usi una sintassi propria del c 
void stMat(int numRighe, int numColonne, int matrice[numRighe][numColonne]) // questo vuol dire che il numero di righe e di colonne coincide con i parametri
{   for(int i = 0; i < numRighe; i++)
    {   for(int j = 0; j < numColonne; j++)
        {   printf("%d ", matrice[i][j]);
        }
        puts("");
    }

}

//creazione di matrici a puntatori

char ***creaMatriceStrighe(int numRighe, int numColonne, int maxLunghezza)
{   char ***ret = malloc(numRighe * sizeof(char**));
    for(int i = 0; i < numRighe; i++)
    {   char **riga = malloc(numColonne * sizeof(char*));
        ret[i] = riga;
        for(int j = 0; j < numColonne; j++)
        {   riga[j] = malloc(maxLunghezza * sizeof(char));
        }
    }
    return ret;
}

void eliminaMatriceStringhe(int numRighe, int numColonne, char ***matrice)
{   for(int i = 0; i < numRighe; i++)
    {   for(int j = 0; j < numColonne; j++)
        {   free(matrice[i][j]);
        }
        free(matrice[i]);
    }   
    free(matrice);
}

int main(void) //si passano dei valori standard, un array di stringhe e la sua dimensione int argc, char **argv
{   int M[2][3] = { {1,2,3}, {10,20,30} };
    stMat(2, 3 , M);
    return EXIT_SUCCESS;
}