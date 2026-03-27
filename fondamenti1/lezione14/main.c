#include "utilita.h"

int main(void){
    int **mat = creaMatriceIdentita(8);
    
    int **p = prodottoMatriceScalare(mat, 8, 8, 5);
    stampaMatrice(p, 8,8);

    eliminaMatrice(mat, 8);
    eliminaMatrice(p, 8);
}