#include <stdio.h>
#include <stdbool.h>
/*int main(void){
    printf("%d\n", 1);
    printf("%d\n", 1);
    int ultimo = 1;
    int penultimo = 1;

    for(int i = 0; i < 10; i++){
        int partialSum = ultimo+ penultimo;
        printf("%d\n", partialSum);
        penultimo = ultimo;
        ultimo = partialSum; //facciamo uno scambio dei valori 

    }

    return 0;
} */

int main(void){
    int n = 50;
    bool trovatoDivisore = false;
    
    for(int potenzialeDivisore= 2; potenzialeDivisore <= n/2 && !trovatoDivisore; potenzialeDivisore++){
        if(n%potenzialeDivisore==0){
            printf("%d non è primo\n", n);
            trovatoDivisore= true;
        }
    }
    if(trovatoDivisore){
        printf("%d non è primo", n);
    }
    else {
        printf("%d è primo", n);
    }

}

int suca(void){
    for(int i = 0; i < 5 ; i++){
        for(int j = 0; j < 3; j++){
            for(int k = 0; k < 4; k++){
                puts("*");
            }
            puts("");
        }
        puts("");
    }
}

int pisellini(void){
    int n = 42139;

    int prima = n / 10000;
    int seconda = n / 1000 % 10;
    int terza = n / 100 % 10;
    int quarta = n / 10 % 10;
    int quinta = n % 10;
}