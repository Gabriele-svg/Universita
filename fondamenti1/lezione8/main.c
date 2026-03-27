#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>
#include <math.h>
// è buona norma dopo gli include e prima dell'inizio delle vere e proprie funzioni dichiarare tutte le funzioni nel file diverse dal main
//questa operazione viene definita come prototipo della funzione

void saluto(void);
int chiediEta(void);
bool isMaggiorenne(int etaPersona);

void saluto(void){
    printf("Ciao!!");
}

int chiediEta(void){
    int risposta = 0;
    printf("Inserisci la tua eta: ");
    scanf("%d", risposta);

    return risposta;
}

bool isMaggiorenne(int etaPersona){ // il parametro nell'intestazione si chiama parametro formale, quando prende un valore vero diventa parametro attuale
    //in c il passaggio dei parametri avviene per copia, perché vengono copiati i valori di un'altra funzione e inseriti in quella attuale
    //infatti la funzione lavora su una copia del parametero, non cambierà mai il valore nella funzione main 
    return etaPersona >= 18; // in questo modo il return restituisce già un valore booleano
}

int main(void){ // intestazione, interfaccia, segnatura questi sono i tre nomi di questa riga di codice, 
                //che specifica il nome, quello che riceve e il tipo di dati che rimanda indietro
    saluto();
    int eta = chiediEta(); // i frame sono associati alle esecuzioni delle funzioni e non alle funzioni stesse
    bool maggiorenne = isMaggiorenne(eta);

    printf(maggiorenne ? "Sei maggiorenne" : "Sei minorenne"); //espressione condizionale

    // printf (isMaggiorenne(eta) ? "Sei maggiorenne" : "Sei minorenne"); questa è un'altra versione possibile

    return EXIT_SUCCESS;
}