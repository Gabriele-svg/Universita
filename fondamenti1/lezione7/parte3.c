//congettura di collatz

#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>

int main(void){
    long long int n = 0;
    printf("Dammi il numero\n");
    scanf("%lld", &n);
    while(n != 1){
        if(n%2 == 0 || n!= 0 ){
            n /= 2;
        }
        else{
            n = (n*3)+1;
        }
        printf("%lld\n", n);
    }
}