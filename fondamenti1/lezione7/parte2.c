#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h> 

int main(void){
    int a[5];
    int *pA = a; // in questo caso la & commerciale non la mettiamo perché gli array sono dei puntatori 
    int b = 0;
    int *pB = &b; //qui all'indirizzo
    // quando mandiamo in esecuzione un programma la memoria viene divisa in 3 parti
    //stack dove vengono inserite tutte le variabili, in questo caso in una sezione dedicata al main, ogni sezione si chiama stack frame
    //nello stack la dimensione dell'array deve essere nota a tempo di compilazione 
    //nello stack l'operazione di riservare uno spazio per una variabile viene chiamata allocazione, l'allocazione statica si ha quando la dimensione a tempo di compilazione
    //poi abbiamo la data section
    // e infine l'heap(mucchio), in quest'area non ci sarà ordine e soffre infatti di frammentazione
    //l'heap per i nostri fini serve a due cose:
    //primo: prendere degli elementi la cui dimensione non è nota a tempo di compilazione
    //nell'heap l'allocazione è dinamica
    //nell'heap possiamo continuare a chiedere memoria per il programma
    //nell'heap la memoria non viene pulita automaticamente
    //alla fine del programma la memoria va de-allocata

    int *p = malloc(1 * sizeof(int)); //operazione di memory allocation per l'heap, la sintassi più corretta è numero di oggetti*sizeof(oggetto)
    *p = 100; // EQUIVALENTE p[0]=100
    free(p); // questo è per liberare la parte di memoria presente nell'heap
    //*p in questo caso è un puntatore appeso, perché punta ad una zona di memoria che non è più nostra
    p = NULL;

    int *f = calloc(5, sizeof(int)); //in questo caso specifichiamo il numero degli elementi e il size di ogni elementi
    f[0] = 100;
    f[1] = 200;
    free(f);
    f = NULL;


    
    return EXIT_SUCCESS;
}