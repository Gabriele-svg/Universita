#include <stdio.h>
#include <stdbool.h>
#include <string.h>

int main(void){
    int eta = 0;
    printf("Quanti anni hai?");
    scanf("%d", &eta);

    /* if(eta >= 18){
        pust("Sei maggiorenne");
    }
    else{
        puts("Sei minorenne");
    } */

    puts(eta >= 18 ? "Sei maggiorenne" : "Sei minorenne"); //espressine condizonale(sui libri è anche trovata come operatore ternario)

    return 0;
}