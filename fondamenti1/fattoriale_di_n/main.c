#include <stdio.h>

int main(void){
    int n;
    int r=1;
    printf("Inserisci il numero;");
    scanf("%d", & n);

    for(int i=0; i<n; i++){
        r=r*(n-i);
    }

    printf("Il fattoriale di %d, è %d", n , r);
    return 0;
}