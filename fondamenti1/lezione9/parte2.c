#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>

void stampaIstogramma(int *valori, int numValori);
void stampaBarra(int val);

void stampaBarra(int val){
    for(int i = 0; i < val ; i++){
        printf("x");
    } 
    puts("");
}

void stampaIstogramma(int *valori, int numValori){
    for (int i = 0; i < numValori; i++){
        stampaBarra(valori[i]);
    }
}

int main(void){
    int valori[5] = {1, 2 , 4 , 6 , 3} ;
    stampaIstogramma(valori, 5);

    return EXIT_SUCCESS;
}

//il metodo di pugliese è risolvere la funzione che risolve il problema con delle invocazioni a funzioni che svilupperemo dopo
//partire dalla funzione che risolve il problema e poi aggiungere quelle più specifiche, programmazione top-down

//la versione opposta ovvero risolvere le funzioni più specifiche e infine quella genereale si chiama bottom-up