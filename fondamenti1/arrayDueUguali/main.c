#include <stdio.h>
#include <stdbool.h>
#include <math.h>
#include <string.h>
#include <stdlib.h>

bool dueUguali(int *indice1, int *indice2, int *array,int numElementi);

bool dueUguali(int *indice1, int *indice2, int *array,int numElementi){ //per farsi dare anche gli indici dei numeri uguali dobbiamo farci dare due puntatori e inseririe gli indici li
    for(int i = 0; i < numElementi - 1; i++){
        for(int j = i+1; j < numElementi; j++){
            if(array[i]== array[j]){
                *indice1 = i;
                *indice2 = j;
                return true;
            }
        }
    }
    return false;
}


int main(void){
    int *a = malloc(5 * sizeof(int));
    a[0] = 1;
    a[1] = 2;
    a[2] = 3;
    a[3] = 3;
    a[4] = 4;
    int x;
    int y;
    
    if(dueUguali(&x, &y, a, 5)){
        puts("Il tuo array presenta due numeri uguali");
    }
    else {
        puts("Il tuo array non presenta due numeri uguali");
    }

    free(a);
    a = NULL;
}