//designated initializers

#include "utilita.h"

int main(void){
    int a[50] = {[6] = 20, [12] = 10}; //in questo modo all'elemento 6 dell'array ci sarà 20, al 12 10 mentre gli altri sono 0
    // int a[50] = {[6] = 20, 12 ,13} // in questo modo al 6 abbiamo 20 mentre 12 e 13 saranno nelle posizioni 7 e 8
    //se non specfichiamo la dimensione avrà la dimensione dell'ultimo indice +1
    stampaArray(a, 50);

    return EXIT_SUCCESS;
}