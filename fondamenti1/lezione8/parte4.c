//prendere due array e verificare se sono uguali

#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>

bool sonoUguali(const int *x, const int *y, int numElementi );

bool sonoUguali(const int *x, const int *y, int numElementi ){
    for(int i = 0; i< numElementi; i++){
        if(x[i]!= y[i]){
            return false;
        }
    }
    return true;
}

int main(void){
    int a[5] = {1,2,3,4,5};
    int b[5] = {1,2,3,4,5};
    bool uguali = sonoUguali(a,b,5);
    printf(uguali ? "Sono uguali" : "Sono diversi");
    

    return EXIT_SUCCESS;
}
