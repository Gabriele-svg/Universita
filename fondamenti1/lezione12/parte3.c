#include "utilita.h"

typedef struct{
    char nome[30];
    char cognome[30];
    int annoNascita;
} Persona;

void piuGiovane(Persona *persone, int numPersone){
    int indicePiuGiovane = 0;
    for(int i = 1; i < numPersone; i++){
        if(persone[i].annoNascita > persone[indicePiuGiovane].annoNascita){
            int indicePiuGiovane = i;
        }
    }
    printf("La persona piu' giovane è (%s, %s)", persone[indicePiuGiovane].nome, 
                                                 persone[indicePiuGiovane].cognome);
}



int main(void){
    Persona persone[3];
    strcpy(persone[0].nome, "Ciro");
    strcpy(persone[0].cognome, "Rossi");
    persone[0].annoNascita = 1998;

    strcpy(persone[1].nome, "Pino");
    strcpy(persone[1].cognome, "Daniele");
    persone[1].annoNascita = 1952;

    strcpy(persone[2].nome, "Fratm");
    strcpy(persone[2].cognome, "Gino");
    persone[2].annoNascita = 2005;
}