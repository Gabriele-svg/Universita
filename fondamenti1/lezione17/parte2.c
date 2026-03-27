#include "utilita.h"

int main(void)
{   FILE *pFile = fopen("prova.txt", "w"); //apertura in scrittura (writing) w, lettura(reading) r, aggiunta(append) a
    //il puntatore di tipo FILE si chiama file handle
    fprintf(pFile,"%s\n", "Ciao,mondo!"); //file printf funzione per scrivere qualcosa nei file
    fprintf(pFile, "%s\n", "Fondamenti_di_informatica_I_gruppo_B");

    //fscanf  la funzione diventa lo scanf per i file e dobbiamo passare il puntatore

    fclose(pFile);
    pFile = NULL;

    pFile = fopen("prova.txt", "r");
    char s[50];
    fscanf(pFile, "%s\n", s);
    printf("%s\n", s);

    return EXIT_SUCCESS;
}