//stampare 100 asterischi ma inserire uno ritorno a capo ogni 10 

#include <stdio.h>

int main(void){
    for (int i = 1; i<=100; i++){
        printf("*");
        if(i%10==0){
            puts(" ");
        }
    }
}