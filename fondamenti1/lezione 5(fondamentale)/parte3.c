#include <stdio.h>
#include <stdbool.h>

int main(void){
    int n[5];
    int somma=0;
    for (int i = 0; i < 5; i++){ // in questo modo riconosco subito il numero di elementi nel for, più comodo di fare i<= n-1
        scanf("%d",&n[i]);
        somma += n[i];
    }

    printf("La tua somma è uguale a %d", somma);

    return 0;
}