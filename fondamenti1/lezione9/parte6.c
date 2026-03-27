#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>
#include <ranlib.h>
#include <string.h>
/*
int main(void){
    char *frutta[3]; //in questo modo possiamo creare un array di array

    char f1[5] = "mela"; // creiamo degli array per ogni elemento
    char f2[5] = "pera";
    char f3[7] = "banana";

    frutta[0] = f1; // usiamo un puntatore per legare i 2 array
    frutta[1] = f2;
    frutta[2] = f3;

    printf("%s\n", frutta[0]);
    printf("%s\n", frutta[1]);
    printf("%s\n", frutta[2]);

    frutta[0][0] = 'M';  //modifichiamo nella posizione 0 dell'array di frutta l'elemento 0 di f1
    frutta[1][0] = 'P';
    frutta[2][0] = 'b'; 

    return EXIT_SUCCESS;
}
*/

int main(void){
    //ARRAY DI STRINGHE
    //ARRAY DI PUNTATORI A CARATTERE
    //PUNTATORE DI PUNTATORE A CARATTERE
    char **frutta = malloc(3 * sizeof(char*));  //creiamo il puntatore di puntatori
    frutta[0] = malloc(5 * sizeof(char)); //creaiamo il primo array
    frutta[1] = malloc(5 * sizeof(char)); //il secondo 
    frutta[2] = malloc(7 * sizeof(char)); //il terzo

    strcpy(frutta[0], "Mela");
    strcpy(frutta[1], "Pera");
    strcpy(frutta[2], "Banana");

    printf("%s\n", frutta[0]);
    printf("%s\n", frutta[1]);
    printf("%s\n", frutta[2]);

    frutta[0][0] = 'M';  //modifichiamo nella posizione 0 dell'array di frutta l'elemento 0 di f1
    frutta[1][0] = 'P';
    frutta[2][0] = 'b';

    free(frutta[0]);
    free(frutta[1]);
    free(frutta[2]);
    free(frutta); 

    frutta = NULL;
    
    return EXIT_SUCCESS;
}