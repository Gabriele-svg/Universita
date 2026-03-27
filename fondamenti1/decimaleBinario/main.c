#include <stdio.h>
#include <stdbool.h>
#include <math.h>
#include <stdlib.h>

int *toBinary(int x);

int *toBinary(int x)
{   int dim = ceil(log2(x)); //la funzione ceil ci da il logaritmo approssimato per eccesso
    int *ret = malloc(dim * sizeof(int));
    for(int i = dim - 1; x >= 1; x/=2)
    {   int y = x % 2;
        ret[i] = y;
        i--;
    }
    return ret; //ricordarsi nel main di liberarla
}


int main(void)
{   int n = 137;
    int *f = toBinary(n);
    int dimensione = ceil(log2(n));
    for(int i = 0; i < dimensione; i++)
    {   printf("%d", f[i]);
    }
    free(f);
}   