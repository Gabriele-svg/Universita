#include "utilita.h"

#define SOMMA(X,Y) ((X)+(Y)) //quando facciamo i define per evitare problemi si aggiungono parentesi extra, per stare sicuri

#define casuale() rand() //possiamo usare anche define per cambiare il nome di alcune funzioni conosciute per comodità

#define and && //possiamo usare anche define per gli operatori logici
#define or || 

#define ABC //cosi sostituisco un simbolo che non associo a niente 

//per evitare che una libreria venga inclusa più volta nella libreria invento un simbolo che mi permetta successivamente di verificare se la libreria è già inclusa

int main(void)
{   int a = 3;
    int b = 5;
    int c = SOMMA(a,b) * 2; 

    return EXIT_SUCCESS;
}