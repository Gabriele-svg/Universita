#include "utilita.h"

typedef struct{
    char *nome;
    char *cognome;
    int annoNascita;
} Persona;

void f(Persona p){
    strcpy(p.nome, "Luigi");
}

int main(void){
    Persona p;
    p.nome = malloc(30 * sizeof(char));
    p.cognome = malloc(30 * sizeof(char));  
    p.annoNascita = 1998;


    printf("nome: %d. \n", sizeof(p.nome));
    printf("cognome: %d. \n", sizeof(p.cognome));
    printf("annoNascita: %d. \n", sizeof(p.annoNascita));
    printf("persona: %d.\n", sizeof(p));
    //quando creiamo una struttura c'è da aspettarsi che la sua dimensione sia diversa dalla somma delle dimensioni degli elementi che la compongono

    free(p.nome);
    free(p.cognome);

    Persona *persone = malloc(10 * sizeof(Persona));

    free(persone);

    //PADDING: aggiungere una parte inutile di memoria ad un elemento, quindi memoria persa

    return EXIT_SUCCESS;
}