#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>
#include <math.h>

int **creaMatrice(int numRighe, int numColonne);
int **creaMatriceNulla(int numRighe, int numColonne);
int **creaMatriceQuadrata(int ordine);
int **creaMatriceIdentita(int ordine);
void eliminaMatrice(int **matrice, int numRighe);
void stampaMatrice(int **matrice, int numRighe, int numColonne);
int *estraiRiga(int **matrice, int numColonne, int i);
int *estraiColonna(int **matrice, int numRighe, int j);

int *prodottoVettoreScalare(int *vettore, int dimensione, int scalare);
int prodottoScalare(int *vettore1, int *vettore2, int dimensione);
void stampaArray(int *array, int dimensione);