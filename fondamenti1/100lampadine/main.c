#include <stdio.h>
#include <stdbool.h>
#include <math.h>

int main(void){
    int lamp[100] = {0};
    for(int divisore = 1; divisore < 100; divisore++){
        for(int i = 0; i <= 100; i++){
            if(i % divisore == 0){
                lamp[i] = !lamp[i];
            }
        }
    }
    for (int j = 0; j <= 100; j++){
        printf("%d , %d\n",j, lamp[j]);
    }
    return 0;
}