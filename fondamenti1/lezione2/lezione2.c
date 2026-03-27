#include <stdio.h>
#include <stdbool.h>

int main(void){
    printf("fghi\n");//quando bisogna stampare delle stringhe è buona abitudine non usare printf
    puts("abcde\n"); //puts si usa per stampare delle stringhe
    printf("%s", "abcde\n");//in questo modo abbiamo lo stesso risultato ma è più corretto

    int a = 5; //i nomi delle variabili non possono iniziare con un numero
    int A = 5; //la variabile a e la variabile A sono diverse
    //int eta = 50; //DEVI usare nomi significagtivi per le variabili

    const float pigreco = 3.14; //per far rimanere invariato il valore di una variabile si usa una parola(chiamata modificatore di accesso): const

    //float reddito_pers = 50.2; primo metodo per scrivere variabili con più parole
    float redditoPersonale = 50.2; //CAMEL CASING separare le parole con una maiuscola

    //%d viene chiamato specifica di conversione
    //stampare i valori da 1 a 4
    printf("1 2 3 4 \n");
    printf ("%d %d %d %d \n", 1, 2, 3, 4);
    printf("1 ");
    printf("2 ");
    printf("3 ");
    printf("4 \n"); 

    //esercizio se l'eta è minore di 40 = sei giovane se l'eta è maggiore uguale di 40 = sei vecchio
    int eta;
    scanf("%d", &eta);
    if(eta < 40){
        puts("Sei giovane. \n");
    }
    else{
        puts("Sei vecchio \n");
        puts("Molto vecchio!");
    }

    int eta2 = 30;
    bool maggiorenne = eta >= 18;
    if (!maggiorenne){ //scrivere così è uguale a scrivere maggiorenne == false, solo che è più leggibile
        puts("chiamo p-diddy");
    }

    int numero = 1;
    while(numero <= 5){ //iterazione, in c le variabili sono locali al blocco quindi se dichiarassimo una variabile all'interno del while al di fuori non esisterebbe
        printf("%d \n", numero);
        numero++;
    }
    printf("Dopo l'iterazione la variabile vale %d \n", numero);
    // la sintassi x+= y è la stessa cosa di scrivere x=x+y

    numero = 1;
    puts("Numero\tQuadrato\tCubo");// \t serve per la tabulazione

    while(numero <= 5){
        printf("%d\t%d\t\t%d\t \n", numero, numero*2, numero*numero);
        numero++;
    }
    return 0;
}