#include <stdio.h>
#include <string.h>

int main(void){
    //le costanti stringhe non vanno nello stack, ma finiscono nella sezione dati
    //la seziobe dati è immutabile
    //quando vogliamo lavorare con le stringhe le mettiamo in array di caratteri
    char s[6] = {'C','i','a','o','!','\0'}; //aggiungere sempre un valore in più per il terminatore
    //quando chiediamo la lunghezza della stringa C non conta il terminatore
    int lunghezza = strlen(s);
    printf("La lunghezza della stringa è %d\n", lunghezza);  //la codifica di \n è \12 perché è 10 in base otto

    int lung = 0;

    for(int i = 0; s[i]!='\0'; i++){  //questa è la funzione equivalente di strlen()
        lung++;
    }

    printf("%d\n", lung);

    //per le stringhe la cosa più comoda è
    char saluto[] = "Ciao!";
    char *p = "Ciao!"; // il risultato qui è che la stringa è presente nella sezione dati, ovvero è immutabile 



    printf("%s\n", saluto);
    saluto[1] = 'x';
    printf("%s\n", saluto);
    return 0;
}