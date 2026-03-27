#include "utilita.h"

double determinanteMatrice(int **M, int ordine);
int rigaPiuZeri(int **M, int ordine);
int **eliminaRigaColonna(int **M, int ordine, int i, int j);

double determinanteMatrice(int **M, int ordine) // qui imposto la funzione principale
{   double ret = 0;
    int i = rigaPiuZeri(M, ordine);
    if(ordine > 2)
    {   for(int j = 0; j < ordine; j++)
        {   int **sottoMatrice = eliminaRigaColonna(M, ordine, i, j);
            ret += M[i][j] * pow(-1, i+j) * determinanteMatrice(sottoMatrice, ordine - 1);
            eliminaMatrice(sottoMatrice, ordine - 1);
        }
    }
    else if(ordine == 2) //caso d'uscita della ricorsione
    {   ret = (M[0][0] * M[1][1]) - (M[0][1] * M[1][0]);
    }
    else if(ordine ==1) 
    {   ret = M[0][0];
    }
    return ret;
}

int rigaPiuZeri(int **M, int ordine) // in questa funzione vedo quale riga di una matrice ha più zeri per scegliere il determinante più veloce da calcolare
{   int max = 0;
    int ret = 0;
    for(int i = 0; i < ordine; i++)
    {   int c = 0;
        for(int j = 0; j < ordine; j++)
        {   if(M[i][j] == 0)
            {   c++;
            }
        }
        if(c > max)
        {   max = c;
            ret = i;
        }
    }
    return ret;
}

int **eliminaRigaColonna(int **M, int ordine, int indiceRiga, int indiceColonna) //funzione che elimina una riga e una colonna
{   int **ret = creaMatriceQuadrata(ordine - 1);
    int r = 0;
    int c = 0;
    for(int i = 0; i < ordine; i++)
    {   if(i == indiceRiga) continue;
        c = 0;
        for(int j = 0; j < ordine; j++)
        {   if(j == indiceColonna) continue;
            ret[r][c] = M[i][j];
            c++;
        }   
        r++;
    }
    return ret;
}


int main(void)
{   int **Mat = creaMatriceCasuale(7, 7);
    stampaMatrice(Mat, 7, 7);
    int **sottoMatrice = eliminaRigaColonna(Mat, 7, 3, 5);
    double det = determinanteMatrice(Mat, 7);
    printf("Il determinante della matrice e' %f", det);
    eliminaMatrice(Mat, 7);
}