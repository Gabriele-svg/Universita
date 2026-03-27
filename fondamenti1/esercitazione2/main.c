#include "utilita.h"

void controllaArray(int *array, int len);

void controllaArray(int *array, int len){
    int max = array[0];
    int min = array[0];
    int indiceMax = 0;
    int indiceMin = 0;
    int numUguali = 0;

     for(int i = 1; i < len; i++){
        if(array[i] == array[i-1]){
            numUguali++;
            continue;
        }
        if(array[i] > max) {
            max = array[i];
            indiceMax = i;
        }
        else if (array[i] < min){
            min = array[i];
            indiceMin = i;
        }    
    }
    if(numUguali == len-1){
        printf("Gli elementi del vettore sono tutti uguali e il valore e': %d", *array);
    }
    else{
        printf("Il massimo e': %d e il suo indice e': %d.\n", max, indiceMax);
        printf("Il minimo e': %d. e il suo indice e': %d", min, indiceMin);
    }
}


int main(void){
    int vettore[5] = {3 ,4 ,1 ,4505005 ,3 };
    controllaArray(vettore, 5);

    return EXIT_SUCCESS;
}