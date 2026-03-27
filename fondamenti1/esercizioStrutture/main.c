#include "utilita.h"

typedef struct {
    int codice; // Identificativo del libro
    char titolo[50]; // Titolo del libro
    char autore[30]; // Nome dell'autore
} Libro;

typedef struct {
    int codiceLibro; // Codice del libro preso in prestito
    char nomeUtente[30]; // Nome dell'utente che prende il prestito
    char dataPrestito[11]; // Data di prestito (formato "dd/mm/yyyy")
} Prestito;

typedef struct {
    Libro *libri; // Array dinamico di libri
    int numLibri; // Numero di libri presenti
    Prestito *prestiti; // Array dinamico di prestiti
    int numPrestiti; // Numero di prestiti registrati
} Biblioteca;


void inserisciLibro(Biblioteca b, Libro l);
void registraPrestito(Biblioteca b, Prestito prest);
void stampaElencoLibro(Biblioteca b);
void stampaPrestiti(Biblioteca b);

void inserisciLibrio(Biblioteca b, Libro l)
{   b.numLibri++;
    realloc(b.libri, b.numLibri);
    b.libri[b.numLibri].codice = l.codice;
    strcpy(b.libri[b.numLibri].titolo, l.titolo);
    strcpy(b.libri[b.numLibri].autore, l.autore);
}

void stampaElencoLibro(Biblioteca b)
{   for(int i = 0; i < b.numLibri; i++)
    {   printf("%d ,", b.libri[i].codice);
        printf("%s ", b.libri[i].titolo);
        printf("%s \n", b.libri[i].autore);
    }
}


int main(void)
{

}