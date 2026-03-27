#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>
//scrivere una funzione che dato n mi dice se è perfetto o no(i numeri perfetti sono quei numeri che possono essere scritti come la somma dei divisori)

bool ePerfetto(int n);
int sommaDivisori(int x);

bool ePerfetto(int n){
    return n == sommaDivisori(n);
}

int sommaDivisori(int x){
    int somma = 0;
    for(int d = 1; d <= x/2; d++){
        if(x % d == 0){
            somma +=d;
        }
    }
    return somma;
}

int main(void){
    for( int i = 1; i<=50; i++){
        if(ePerfetto(i)){
            printf("%d\n", i);
        }
    }

    return EXIT_SUCCESS;
}