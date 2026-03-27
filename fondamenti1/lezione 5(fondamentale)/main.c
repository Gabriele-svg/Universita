#include <stdio.h>
#include <stdbool.h>

//lezione sui puntatori
int main(void){
// i cassetti della ram viene chiamato locazione di memoria, ogni cassetto può contenere un byte = 8 bit
// ogni cella della ram ha un indirizzo che è un numero intero positivo 

// nel nostro programma possiamo definire una variabile il cui contenuto è particolare, il puntatore
//in molte architetture occupa 8 byte, il contenuto della variabile è un indirizzo di memoria
//quando punto a un valore sto puntando al primo indirizzo della variabile

int x = 153;
char y = 'a';
int z = 344;  
// &x questa espressione significa l'indirizzo di x
int *pX = &x;  // la variabile puntatore si esprime spesso o con p(nome variabile), o con (nomevariabile)Ptr
// il tipo e int*, ma in c l'asterisco si mette sempre prima del nome della variabile

//derefrenziazione passare dall'indirizzo al valore

int t = *pX; // questa è la sintassi della dereferenziazione, ovvero assegnare a t il valore il valore presente nella cella indicata dal puntatore

printf("Indirizzo di x: %p\n" , pX);  //p esprime i puntatori in esadecimale, zu in decimale
printf("Valore di x: %d\n", *pX); // diverso rispetto alla riga precedente, questa stampa il valore non l'indirizzo
// se due puntatori seguono la stessa variabile si chiamano Alias

*pX = 200; //dereferenziazione, assegniamo quindi il valore alla variabile x 

int *pC = NULL; //per inizializzare un puntatore senza avere ancora un indirizzo possiamo usare null


int a = 10;
int *pA = &a; 

printf("Valore del puntatore prima %p \n", pA);
printf("Valore puntato dal puntatore prima %d \n" , *pA);
pA++;
printf("Valore del puntatore dopo %p \n", pA); // in c il puntatore aumenta del valore del tipo di variabile a cui sono legati
printf("Valore puntato dal puntatore dopo %d", *pA);

return 0;
}