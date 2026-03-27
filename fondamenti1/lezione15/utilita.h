#ifndef UTILITA_H //in questo modo vediamo se è stata gia inclusa (if not defined)
#define UTILITA_H //se non lo è stata la definiamo


#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>
#include <math.h>
#include <time.h>

int **creaMatrice(int numRighe, int numColonne);
int **creaMatriceCasuale(int numRighe, int numColonne);
int **creaMatriceNulla(int numRighe, int numColonne);
int **creaMatriceQuadrata(int ordine);
int **creaMatriceIdentita(int ordine);
int **creaMatriceCasuale(int numRighe, int numColonne);
void eliminaMatrice(int **matrice, int numRighe);
void stampaMatrice(int **matrice, int numRighe, int numColonne);
int *estraiRiga(int **matrice, int numColonne, int i);
int *estraiColonna(int **matrice, int numRighe, int j);
void scambiaRighe(int **matrice, int i1, int i2);
void scambiaColonne(int **matrice, int numRighe, int j1, int j2);
int **prodottoMatriceScalare(int **matrice, int numRighe, int numColonne, int scalare);
int *prodottoMatriceVettore(int **M, int numRigheM, int numColonneM, int *vettore);
int **prodottoMatrici(int **M1, int numRigheM1, int numColonneM1,
                        int **M2, int numColonneM2);

int *prodottoVettoreScalare(int *vettore, int dimensione, int scalare);
int prodottoScalare(int *vettore1, int *vettore2, int dimensione);
void stampaArray(int *array, int dimensione);
void invertiArray(int *array, int dimensione);

#endif //terminiamo ifndef