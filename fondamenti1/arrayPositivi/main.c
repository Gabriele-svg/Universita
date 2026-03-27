#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>

int *arrayPositivi(int *dimRisultato, int *valori, int numValori);

int *arrayPositivi(int *dimRisultato, int *valori, int numValori){ //dichiaro anche un puntatore per la grandezza dell'array che restituiremo
    int cPositivi; //facciamo prima un conteggio dei numeri positivi
    for(int i = 0; i < numValori; i++){
        if(valori[i] > 0){
            cPositivi++;
        }
    }
    *dimRisultato = cPositivi; // al nostro puntatore dereferenziato assegniamo il valore della variabile dei numeri positivi
    int *ret = malloc(cPositivi * sizeof(int)); //creiamo il vettore risultato della dimensione dei numeri positivi
    int posLibera = 0; //dichiariamo una variabile per tenere conto degli indici del vettore risultato
    for(int i = 0; i < numValori; i++){
        if(valori[i] > 0){
            ret[posLibera] = valori[i];
            posLibera++;
        }
    }
    return ret;
}

int main(void){
    int a[] = {1 ,3 ,-5 , -7 , 6 , 2 ,4 };
    int dimPositivi= 0;
    int *positivi = arrayPositivi(&dimPositivi, a, 7);
    for(int i = 0; i < dimPositivi; i++){
        printf("%3d", positivi[i]);
    }
    free(positivi);
    
    return EXIT_SUCCESS;
}