// creare tipi di variabili scelti da noi
#include "utilita.h"

//si fa nella parte iniziale del file fuori dalle funzioni

//strutture e oggetti sono diversi, gli oggetti sono delle strutture a cui possiamo chiedere di eseguire delle operazioni, queste operazioni si chiamano metodi

//typedef serve per definire un qualcosa che ha la struttura struct che definiamo
typedef struct {    //uso il comando struct e il tipo lo mettiamo con la lettera maiuscola
    float x;    // x e y sono attributi dati, membri o proprietà
    float y;
} Punto;  //ricordarsi di mettere il punto e virgola dopo la fine

typedef unsigned int InteroNonNegativo; //in questo modo nel programma ogni volta che abbiamo InteroNonNegativo c lo vedrà come un unsigned int

typedef struct {
    char nome[30];
    char cognome[30];
    int annoNascita;
} Persona;

bool puntiUguali(Punto p1, Punto p2);  // se la funzione usa il tipo punto dobbiamo metterla dopo la sua dichiarazione
double distanzaPunti(Punto p1, Punto p2);
void stampaCognome(const Persona *p);


bool puntiUguali(Punto p1, Punto p2){
    return p1.x == p2.x && p1.y == p2.y;
}

double distanzaPunti(Punto p1, Punto p2){
    return sqrt(pow(p1.x-p2.x, 2) + pow(p1.y-p2.y, 2));
}

void stampaCognome(const Persona *p){
    printf("%s\n", p->cognome);
}


int main(void){
    Punto p1; //per dichiarare la variabile con typedef usiamo  tipo variabile e p1, se non ci fosse typedef dovremmo scrivere struct
    Punto p2 = {0 ,1};

    //per individuare uno degli attributi dati scriviamo così
    p1.x = 0;
    p1.y = 0;

    p1.x < p2.x; //non possiamo confrontare i punti ma le loro variabili si   

    if(puntiUguali(p1, p2)){
        printf("Si i punti sono uguali");
    }


    printf("(%.2f, %.2f)", p1.x, p1.y);

    Persona MarioRossi = {
        .nome ="Mario",
        .cognome  = "Rossi",
        .annoNascita = 1985}; //per dichiarare possiamo anche fare così, è buona norma ricordare l'indentazione
        //in vista di strutture più grandi


    //le strutture si possono anche creare nell'heap
    Punto *pPunto = malloc(1 * sizeof(Punto));
    (*pPunto).x = 3;

    //quando abbiamo un puntatore a una struttura possiamo scrivere
    pPunto->x = 3; //questa scrittura è uguale a quella della riga 66

    (*pPunto).y = 5;

    pPunto->y = 5;

    free(pPunto);


    Persona p;
    strcpy(p.nome, "Mario");
    strcpy(p.cognome, "Rossi");
    p.annoNascita = 1998;

    stampaCognome(&p);

    return EXIT_SUCCESS;
}