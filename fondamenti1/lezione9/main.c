#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>

void scacchiera(int n, char c1, char c2);
bool posizioneScacchiera(int i, int j);
void triangoloInferiore(int l, char c1, char c2);

bool posizioneScacchiera(int i, int j){ // può essere utile metterla in una funzione diversa perché se nel nostro programma servirà da un'altra parte l'abbiamo codificata in una funzione 
    return (i+j) % 2 == 0;
}

void scacchiera(int n, char c1, char c2){
    for(int i = 0; i <= n; i++){
        for(int j = 0; j <= n; j++){
            if(posizioneScacchiera(i,j)){
                printf("%c", c1);
            }
            else{
                printf("%c", c2);
            }
        }
        puts("");
    }
}

void triangoloInferiore(int l, char c1, char c2){
    for(int i = 0; i < l; i ++){
        for(int j = 0; j < l; j++){
            if(i >= j){
                printf("%c", c1);
            }
            else{
                printf("%c", c2);
            }
        }
        puts("");
    }
}


int main(void){
    triangoloInferiore(5, 'x', 'o');

}

//il metodo risolutivo in questi esercizi è analizzare il risultato e determinare la casistica generale, comodo usare exel