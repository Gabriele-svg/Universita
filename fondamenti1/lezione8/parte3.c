#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>
#include <math.h>

void stampaArray(const int *array, int numElementi);
int *creaArrayDiCinqueZeri();

void stampaArray(const int *array, int numElementi){ // un array passato ad una funzione decade a puntatore, quindi è comodo dichiararlo come puntatore nella funzione
    //quando riceviamo un array e non lo modifichiamo nella nostra funzione è meglio metterci const prima, per evitare di modificarlo
    for(int i = 0; i <  numElementi ; i++){
        printf("Il numero in posizione %d è %d\n", i+1 , array[i]);
    }
        
}

int *creaArrayDiCInqueZeri(){
    return calloc(5, sizeof(int)); // si può fare direttamente senza dichiarare la variabile perché restituisce una quantità di memoria da assegnare
    /*int *a = callolc(5, sizeof(int));
    return a;*/
}


int main(void){
    int a[5] = {1,2,3,4,5};  
    stampaArray(a,5);


    int *array = *creaArrayDiCInqueZeri();
    free(array);
    array = NULL;

    return EXIT_SUCCESS;
}