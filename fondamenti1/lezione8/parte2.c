#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>
#include <math.h>

void scambia(int *x, int *y);

void scambia(int *x, int *y){
    int t = *x;
    *x = *y;
    *y = t;
}

int main(void){
    int a = 10;
    int b = 25;

    printf("A vale %d, B vale %d\n",a , b);
    scambia(&a,&b);
    printf("A vale %d, B vale %d",a , b);

    return EXIT_SUCCESS;
}