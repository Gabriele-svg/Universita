#include "utilita.h"

typedef struct{
    char nome[30];
    char cognome[30];
    int annoNascita;
} Persona;

void f(Persona p){
    //
}



int main(void){
    Persona persone[3];
    strcpy(persone[0].nome, "Ciro");
    strcpy(persone[0].cognome, "Rossi");
    persone[0].annoNascita = 1998;
}