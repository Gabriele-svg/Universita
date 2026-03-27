#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <math.h>
#include <stdlib.h>

/*
int main(void)
{   //in c le matrici si rappresenteranno come array di righe, quindi array di array, o puntatori a puntatori
    int matrice[3][5] = { {1,2,3,4,5} , {10,20,30,40,50} , {100,80,60,40}};

    int somma = 0; 

    for(int i = 0; i < 3; i++){
        for (int j = 0; j < 5; j++){
            somma += matrice[i][j];
        }
    }

    printf("%d", somma);

    return EXIT_SUCCESS;
}
*/

int main(void){   
    int **MH = malloc(3 * sizeof(int*));   // creiamo le tre righe
    MH[0] = malloc( 5 * sizeof(int));      // per ogni riga creiamo le colonne
    MH[1] = malloc ( 5 * sizeof(int));
    MH[2] = malloc (5 * sizeof(int));

    //in c il puntatore a void restituisce un puntatore che non sa a che oggetto punta (void*)
    // a void posso assegnare qualsiasi tipo di puntatore
    //con i void non si può fare l'artimetica sui puntatoris
    //c quando è possibile fa un casting implicito(ovvero lo fa in automatico)

    for(int i = 0 ; i < 3; i++){
        for(int j = 0; j < 5; j++){
            scanf("%d", &MH[i][j]);
        }
    }

    for(int i = 0 ; i < 3; i++){
        for(int j = 0; j < 5; j++){
            printf("%d ", MH[i][j]);
        }
        puts("");
    }

    free(MH[0]);
    free(MH[1]);
    free(MH[2]);
    free(MH);  //liberiamo sempre la memoria nell'heap 

    MH = NULL;
    return EXIT_SUCCESS;
}