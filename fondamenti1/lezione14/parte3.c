#include "utilita.h"

int main(void){
    int **mat = creaMatriceCasuale(5,8);
    int **mat2 = creaMatriceIdentita(8);
    int **matriceRisultato = prodottoMatrici(mat, 5, 8, mat2, 8);

    stampaMatrice(mat2, 8, 8);
    stampaMatrice(matriceRisultato, 5, 8);

    eliminaMatrice(mat, 5);
    eliminaMatrice(mat2, 8);
    eliminaMatrice(matriceRisultato, 5);
}