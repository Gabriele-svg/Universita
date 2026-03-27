#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>

int **creaMatrice(int numRighe, int numColonne);
void stampaMatrice(int **matrice, int numRighe, int numColonne);
void eliminaMatrice(int **matrice, int numRighe);
int **creaMatriceQuadrata(int ordine);

int **creaMatrice(int numRighe, int numColonne){ //chiameremo la variabile che metteremo nel return: ret
    int **ret = malloc(numRighe * sizeof(int*));  //creiamo un array con elementi = numRighe e dimensione puntatore a intero
    for(int i = 0; i< numRighe; i++){
        ret[i] = malloc(numColonne * sizeof(int));
    }
    return ret;
}

void stampaMatrice(int **matrice, int numRighe, int numColonne){
    for(int i = 0; i < numRighe; i++){
        for(int j = 0; j < numColonne; j++){
            printf("%4d ", matrice[i][j]); //se tra la % e il tipo(in questo caso d), da lo stesso spazio per stampare a tutti
        }
        puts("");
    }
}

void eliminaMatrice(int **matrice, int numRighe){ //questa invece è la funzione per eliminare le matrici
    for(int i = 0; i < numRighe; i++){
        free(matrice[i]);
    }
    free(matrice);
}

int **creaMatriceQuadrata(int ordine){ //quando è possibile riusare del codice che abbiamo già creato è sempre meglio farlo
    return creaMatrice(ordine, ordine);
}

//se abbiamo un caso particolare di una funzione già creata riportiamoci a quella e completiamo l'esercizio

int main(void){
    int **matrice = creaMatrice(3,3);
    matrice[0][0] = 20;
    matrice[0][1] = 30;
    matrice[0][2] = 40;

    matrice[1][0] = 50;
    matrice[1][1] = 60;
    matrice[1][2] = 70;

    matrice[2][0] = 80;
    matrice[2][1] = 90;
    matrice[2][2] = 100;

    stampaMatrice(matrice, 3, 3);
    eliminaMatrice(matrice, 5);

    int **matrice2 = creaMatrice(8,10);
    for(int i = 0; i < 8; i++){
        for(int j = 0; j < 10; j++){
            matrice2[i][j] = i * j; 
        }
    }

    stampaMatrice(matrice2, 8, 10);
    eliminaMatrice(matrice2, 8);


    return EXIT_SUCCESS;
}