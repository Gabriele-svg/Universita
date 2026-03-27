//ricevere un array e verifica che tutti gli elementi siano uguali tra di loro 
#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <math.h>
#include <stdlib.h>

bool sonoUguali(int *array, int numElementi);
bool consecutiviUguali(int *array, int numElementi);

bool sonoUguali(int *array, int numElementi)
{   int x = array[0];
    for(int i = 1; i < numElementi; i++){
        if(array[i] != x){
            return false;
        }
    }
    return true;
}

bool consecutiviUguali(int *array, int numElementi){
    for(int i = 0 ; i < numElementi-1; i++){
        if(array[i] == array[i+1]){
            return true;
        }
    }
    return false;
}

int main(void)
{   int a[4] = {2, 2, 2, 2};
    sonoUguali(a, 4);

    return EXIT_SUCCESS;
}