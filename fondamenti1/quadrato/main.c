#include <stdio.h>

/*int main(void){
    int lato;

    printf("Inserisci la misura del lato");
    scanf("%d", &lato); 

    for(int i=0; i<lato; i++){ //stampa del lato superiore
        printf("*");
    }

    for(int i=0; i<lato-2; i++){ //ciclo per stampare gli asterischi dei lati verticali
        printf("\n*");
        for(int j=0; j<lato-2; j++){ //ciclo per stampare gli spazi
            printf(" ");
        }
        printf("*");
    }

    printf("\n");

    for(int i=0; i<lato; i++){//stampa del lato inferiore 
        printf("*");
    }
    return 0;
}  */

int main(void){  //quadrato pieno
    int lato;

    scanf("%d", &lato);
    
    for(int i=0; i<lato; i++){
        for(int j=0; j<lato; j++){
            printf("*");
        }
        puts("");
    }
    return 0;
}  
