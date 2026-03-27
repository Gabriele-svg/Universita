#include <stdio.h>
#include <stdbool.h>
#include <stdlib.h>
#include <string.h>
#include <math.h>


int **creaMatrice(int numRighe, int numColonne);
int **creaMatriceQuadrata(int ordine);
int **creaMatriceNulla(int numRighe, int numColonne);
int **creaMatriceIdentita(int ordine);
void stampaMatrice(int **matrice, int numRighe, int numColonne);
void eliminaMatrice(int **matrice, int numRighe);

int *prodottoVettoreScalare(int *vettore, int dimensione, int scalare);
void stampaVettore(int *vettore, int dim);