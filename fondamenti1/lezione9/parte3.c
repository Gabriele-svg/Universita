#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>
#include <ranlib.h>

void indovinaNumero(int n){
    bool indovinato = false;
    while(!indovinato){
        int numero = 0;
        printf("Inserisci il numero");
        scanf("%d", &numero);
        if(numero < n){
            printf("Troppo basso");
        }
        else if(numero > n){
            printf("Troppo alto");
        }
        else if(numero = n){
            printf("Hai indovinato!!");
            indovinato = true;
        }
    }
}

int main(void){
    indovinaNumero(421);
}