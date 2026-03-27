#include <stdio.h>
#include <stdlib.h>
#include <math.h>
#include <time.h>

int *merge_sort(int *arr, int arrDim);
int *merge(int *sinistra, int *destra, int dimSinistra, int dimDestra);

int *merge_sort(int *arr, int arrDim)
{   if (arrDim <= 1)
    {   return arr;
    }
    int dimSinistra = arrDim / 2;
    int dimDestra = arrDim - dimSinistra;
    int *sinistra = malloc(dimSinistra * sizeof(int));
    for(int i = 0; i < arrDim / 2; i++)
    {   sinistra[i] = arr[i];
    }

    int *destra = malloc(dimDestra * sizeof(int));
    int j = 0;
    for(int i = arrDim / 2; i < arrDim; i++)
    {   destra[j] = arr[i];
        j++;
    }

    int *sinistraOrdinata = merge_sort(sinistra, dimSinistra);
    int *destraOrdinata = merge_sort(destra, dimDestra);
    int *ret = merge(sinistraOrdinata, destraOrdinata, dimSinistra, dimDestra);

    free(sinistra);
    free(destra);
    free(sinistraOrdinata);
    free(destraOrdinata);

    return ret;
}

int *merge(int *sinistra, int *destra, int dimSinistra, int dimDestra)
{   int *ret = malloc((dimSinistra + dimDestra) * sizeof(int));
    int i1 = 0;
    int i2 = 0;
    int iRet = 0;
    while(i1 < dimSinistra && i2 < dimDestra)
    {   if (sinistra[i1] <= destra[i2])
        {   ret[iRet] = sinistra[i1];
            i1++;
            iRet++;
        }
        else if (destra[i2] < sinistra[i1])
        {   ret[iRet] = destra[i2];
            i2++;
            iRet++;
        }
    }
    while(i1 < dimSinistra)
    {   ret[iRet] = sinistra[i1];
        i1++;
        iRet++;
    }
    while(i2 < dimDestra)
    {   ret[iRet] = destra[i2];
        i2++;
        iRet++;
    }
    return ret;
}

int main()
{   srand(time(NULL));
    int size = 1000000000;
    int *random = malloc(size * sizeof(int));
    for(int i = 0; i < size; i++)
    {   random[i] = rand() % size;  
    }
    clock_t startTime = clock();
    int *randomSorted = merge_sort(random, size);
    clock_t endTime = clock();
    double totTime = (double)(endTime - startTime) / CLOCKS_PER_SEC;
    printf("%f seconds", totTime);
    return 0;
}