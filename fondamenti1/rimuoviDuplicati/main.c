#include "utilita.h"
int *rimuoviDuplicati(int *array, int dim);
void bubbleSort(int *array, int dim);
void scambio(int *array, int i1, int i2);

int *rimuoviDuplicati(int *array, int dim)
{   bubbleSort(array,dim);
    int contaDuplicati = 0; 
    for(int i = 0; i < dim - 1; i++)
    {   if(array[i] == array[i + 1])
        {   contaDuplicati++;
        }
    }
    int dimensioneRet = dim - contaDuplicati;
    int *ret = malloc(dimensioneRet * sizeof(int));
    int indiceRet = 0;
    for(int i = 0; i < dim; i++)
    {   if(i != dim - 1)
        {
        if(array[i] != array[i + 1])
        {   ret[indiceRet] = array[i];
            indiceRet++;
        }
        }
        else
        {   if(array[i] != array[i - 1])
            {   ret[indiceRet] = array[i];
            }

        }
    }
    return ret;
}

void bubbleSort(int *array, int dim)
{   for(int i = 0; i < dim - 1; i++) //i è l'indice del numero dal quale dobbiamo partire a confrontare
    {   for(int j = dim - 1; j > i + 1; j--) // la j deve andare indietro fino all'elemento prima di quello da confrontare
        {   if(array[j] < array[j - 1]) //per ogni j ci chiediamo se l'elemento prima è maggiore
            {   scambio(array, j, j - 1);  //infine scambiamo
            } 
        }
    }
}

void scambio(int *array, int i1, int i2)
{   int t = array[i1];
    array[i1] = array[i2];
    array[i2] = t;
}


int main(void)
{   int a[6] = {3, 3, 6, 3, 5, 7};
    int *b = rimuoviDuplicati2(a , 6);
    for(int i = 0; i < 4; i++)
    {   printf("%d\n", b[i]);
    }

    return EXIT_SUCCESS;
}