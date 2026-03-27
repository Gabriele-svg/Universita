#include "utilita.h"
#include <limits.h>

int *massimi(int *array,int len, int x){
    int gruppi = len/x;
    int *ret = malloc(gruppi * sizeof(int));
    int j = 0;

    for(int i = 0; i < len; i+=x){
        int max = INT_MIN;
        for(int k = 0; k < x && k+i < len; k++){
            if(array[i+k] > max){
                max = array[i+k];
            }
        }
        ret[j] = max;
        j++;
    }

    return ret;
}


int main(void){
    int vet[12] = {-3, 2, 3, 8, 
                    9, 10, 128, 256, 
                    10, 15, 8, 3};
    int *vet2 = massimi(vet, 12, 4);
    for(int i = 0; i < 3; i++){
        printf("%d\n", vet2[i]);
    }
    free(vet2);

}