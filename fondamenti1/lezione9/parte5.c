//numeri primi da 1 ad x

#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>
#include <ranlib.h>

int main(void){
    bool a[101];
    for(int i = 1; i < 100; i++ ){
        a[i] = true;
    }
    for(int i = 2; i <=50; i++){
        if(a[1]){
            for (int j = 2*i; j <= 100; j+= i){
                a[j]= false;
            }
        }
    }
    for(int i = 2; i<=100; i++){
        if(a[i]){
            printf("%d è primo", i);
        }
    }

    return EXIT_SUCCESS;
}