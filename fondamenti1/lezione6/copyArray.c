#include <stdio.h>
#include <string.h> //funzione che serve per copiare gli array

int main(void){
    int a[4] = {1 ,7 ,3 ,6};
    int b[4] = {0};

    for(int i = 0; i < 4; i++){
        b[i] = a[i];
    }

    //for(int i = 0; i < 5; i++){
    //    *(b + i) = *(a + i); 
    //}   questi due metodi sono equivalenti ma il secondo è molto meno leggible

    //funzione per fare la copia
    memcpy(b, a, 4 * sizeof(int)); //dobbiamo dare la destinazione, la sorgente e la quantità di byte da copiare, scrivendo il numero di volte dell'elemento da copiare è più leggibile

    return 0;
}

int copyStr(void){ //copia di una stringa
    char saluto[] = "Ciao!";
    char altroSaluto[100];
    strcpy(altroSaluto, saluto);
    printf("%s", altroSaluto);

    return 0;
}