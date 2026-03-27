#include "utilita.h"

int **prodottoMatriceScalare(int **matrice, int numRighe, int numColonne, int scalare);

int **prodottoMatriceScalare(int **matrice, int numRighe, int numColonne, int scalare){
    int **ret = creaMatrice(numRighe, numColonne);
    for(int i = 0; i < numRighe; i++){
        for(int j = 0; j < numColonne; j++){
            ret[i][j] = matrice[i][j] * scalare;
        }
    }
    return ret;
}

int main(void){
    int **matrice = creaMatrice(5, 5);
    for(int i = 0; i < 5; i++){
        for(int j = 0; j < 5; j++){
            matrice[i][j] = j;
        }
    }
    stampaMatrice(matrice, 5, 5);

    int **p = prodottoMatriceScalare(matrice, 5, 5 , 3);
    stampaMatrice(p, 5 ,5 );
    eliminaMatrice(matrice, 5);
    eliminaMatrice(p, 5);
}