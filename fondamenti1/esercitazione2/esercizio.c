#include "utilita.h"

int *generaArray(const int *array1,const int *array2, int len);

int *generaArray(const int *array1, const int *array2, int len){
    int *ret = malloc(len * sizeof(int));
    for(int i = 0; i < len; i++){
        if(i % 2 == 0 && i != len-1){
            int somma = 0;
            for(int j = i+1; j < len; j++){
                somma += array1[j];
            }
            ret[i] = somma;
        }
        else if(i % 2 != 0 && i != len-1){
            int prodotto = 1;
            for(int j = i+1; j < len; j++){
                prodotto *= array2[j];
            }
            ret[i] = prodotto; 
        }
        else{
            ret[i] = 0;
        }
    }
    return ret;
}

int main(void){
    int vet[4] = {4 ,1 ,2 ,3}; 
    int vet2[4] = {3 ,1 ,3, 5};
    int *vet3 = generaArray(vet, vet2, 4);
    for(int i = 0; i < 4; i++){
        printf("%d\n", vet3[i]);
    }

    free(vet3);
}   