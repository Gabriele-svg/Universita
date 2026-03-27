#include <stdio.h>

int main(void){

    int n = 5;

    for(int i = 0; i < n; i++){
        for(int j = n; j > i; j--){
            printf(" ");
        }
        for(int k = 0; k < i+1 ; k++){
            printf("*");
        }
        puts("");
    }

    return 0; 
}