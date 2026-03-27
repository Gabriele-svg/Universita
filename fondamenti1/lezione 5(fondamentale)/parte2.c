#include <stdio.h>
#include <stdbool.h>

int main(void){
    int n[5] = {1 , 2 , 3 , 4 , 5}; // in c gli array non si ricordano la loro dimensione, quindi possiamo scrivere un a[n], in un array di a[x] dove x<n
    //la dimensione dell'array non può essere calcolata durante l'esecuzione del programma. Regola di Pugliese
    for(int i = 0; i < 5; i++){
        printf("%d", n[i]);
    }
    
    int c[100];
    for (int j = 0; j<100; j++){
        scanf("%d", &c);
    }
    for (int i = 0; i < 100; i++){
        if(c[i]> 0){
            printf("%d \n",c[i]);
        }
    }
    return 0;
}
