#include <stdio.h>

int main(void){
    int n = 35;
    int somma=0;

    for(int i = 1; i <= n; i++){
        somma+=i;
    }
    printf("%d\n", somma);

    unsigned long long int fattoriale = 1;
    for (int i = n; i>0; i--){
        fattoriale *=i;
    } 
    printf("%llu", fattoriale);
}