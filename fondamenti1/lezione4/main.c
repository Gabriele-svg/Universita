#include <stdio.h>
#include <stdbool.h>

int main(void){
    int x = 5;
    do{ //con il do while la condizione viene vista dopo quindi eseguiamo almeno un'iterazione
        puts("abc");
        x++;
    }
    while (x<5);

    int giorno = 3;

    switch(giorno){ //si usa la variabile su cui vogliamo basarci
        case 1: // ogni caso si scrive direttamente il possibile valore della variabile
            puts("Lunedi'");
            break; //interrompe i cicli
        case 2: 
            puts("Martedi");
            break;
        case 3:
            puts("Mercoledì");
            break;
        case 4:
            puts("Giovedi");
            break;
        case 5:
            puts("Venerdì");
            break;
        case 6:
            puts("Sabato");
            break;
        case 7:
            puts("Domenica");
            break;
        default:
            puts("Non e' un giorno");
    }

    return 0;
}