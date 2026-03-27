#include "utilita.h"
//fare la somma degli elementi sulla diagonale principale

int sommaDiagonalePrincipale(int **matrice, int ordine){
    int somma = 0;
    for(int i = 0; i < ordine; i++){
        somma += matrice[i][i];
    }
    return somma;
}

int sommaDiagonaleSecondaria(int **matrice, int ordine){
    int somma = 0;
    for(int i = 0; i < ordine; i++ ){
        somma += matrice[i][ordine- 1 -i];
    }
}

int main(void){

}