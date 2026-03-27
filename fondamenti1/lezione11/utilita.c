#include "utilita.h"

int **creaMatrice(int numRighe, int numColonne){ 
    int **ret = malloc(numRighe * sizeof(int*));  
    for(int i = 0; i< numRighe; i++){
        ret[i] = malloc(numColonne * sizeof(int));
    }
    return ret;
}

void stampaMatrice(int **matrice, int numRighe, int numColonne){
    for(int i = 0; i < numRighe; i++){
        for(int j = 0; j < numColonne; j++){
            printf("%4d ", matrice[i][j]); 
        }
        puts("");
    }
}

void eliminaMatrice(int **matrice, int numRighe){ 
    for(int i = 0; i < numRighe; i++){
        free(matrice[i]);
    }
    free(matrice);
}

int **creaMatriceQuadrata(int ordine){ 
    return creaMatrice(ordine, ordine);
}

int**creaMatriceNulla(int numRighe, int numColonne){
    int **ret = creaMatrice(numRighe, numColonne);
    for(int i = 0; i < numRighe; i++){
        for(int j = 0; j< numColonne; j++){
            ret[i][j] = 0;
        }
    }
    return ret;
}

int **creaMatriceIdentita(int ordine){
    int **ret = creaMatriceQuadrata(ordine);
    for(int i = 0; i < ordine; i++){
        for(int j = 0; j < ordine; j++){
            ret[i][j] = (i == j ? 1 : 0);
        }
    }
    return ret;
}

int *prodottoVettoreScalare(int *vettore, int dimensione, int scalare){
    int *ret = malloc(dimensione * sizeof(int));
    for(int i = 0; i < dimensione; i++){
        ret[i] = vettore[i] * scalare;
    }
    return ret;
} 

void stampaVettore(int *vettore, int dim){
    printf("[");
    for(int i = 0; i < dim; i++){
        printf(i != dim ? "%d, " : "%d ", vettore[i]);
    }
    puts("]");
}

