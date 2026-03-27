#include "utilita.h"

bool eSimmetrico(int *array, int dimensione);

bool eSimmetrico(int *array, int dimensione){
    for(int i = 0; i < dimensione/2; i++){
        if(array[i] != array[dimensione -1 -i]){
            return false;
        }
    }
    return true;
}

int main(void){

}