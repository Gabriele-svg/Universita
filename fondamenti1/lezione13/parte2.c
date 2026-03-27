#include "utilita.h"

//quando i valori di una variabile sono limitati è una variabile del tipo enumerabile

typedef enum {LUNEDI, MARTEDI, MERCOLEDI, GIOVEDI, VENERDI, SABATO, DOMENICA} Giorno; //creazione della variabile enumerata giorno
//tutti i valori della varibile enumerata


typedef struct{ //creazione del tipo punot
    float x;
    float y;
} Punto;

typedef struct{ //creazione del tipo segmento che contiene due variabili del tipo punto
    Punto inizio;
    Punto fine;
} Segmento;


int main(void){
    Giorno g = DOMENICA;

    printf ("%d\n", g);

    return EXIT_SUCCESS;
}