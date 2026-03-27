#include "utilita.h"

bool eUgualeSommaRighe(int **matrice, int numRighe, int numColonne);
bool confrontaRighe(int *riga1, int *riga2, int numColonne);
int *sommaRighe(int *riga1, int *riga2, int numColonne);


bool eUgualeSommaRighe(int **matrice, int numRighe, int numColonne){ //la funzione serve per vedere se una riga di una matrice è uguale alla somma di altre 2 
    for(int i = 0; i < numRighe; i++){  //con l'indice di questo for prendiamo la riga da verificare
        for(int j = i + 1; j < numRighe; j++){ //con l'indice j prendiamo la prima riga da sommare
            int *riga1 = malloc(numColonne * sizeof(int)); //creazione nell'heap del vettore riga da esaminare
            riga1 = estraiRiga(matrice, numColonne, i); //estriamo la riga da verificare 
            for(int k = j+1; k < numRighe; k++){ //con l'indice k prendiamo la seconda riga da sommare
                int *rigaSomma = malloc(numColonne * sizeof(int)); // creazione nell'heap del vettore riga somma
                rigaSomma = sommaRighe(estraiRiga(matrice, numColonne, j), estraiRiga(matrice, numColonne, k), numColonne); //inseriamo in un vettore la somma delle righe con indice j e k 
                if(confrontaRighe(riga1, rigaSomma, numColonne)){ //infine verifichiamo se la riga con indice i è uguale alla somma delle righe con indice j e ka
                    return true; //se il risultato della funzione confrontaRighe è True, rimandiamo True nel main
                }
                free(rigaSomma);
            }
            free(riga1);
        }
    }
    return false; //se completiamo tutti i cicli senza aver mai trovato due righe vere rimandiamo False nel main
}

bool confrontaRighe(int *riga1, int *riga2, int numColonne){ // in questa funzione prendiamo due righe e confrontiamo gli elementi dello stesso indice per vedere se sono uguali
    for(int i = 0; i <numColonne; i++){
        if(riga1[i] != riga2[i]){
            return false;
        }
    }
    return true;
}

int *sommaRighe(int *riga1, int *riga2, int numColonne){ //in questa funzione sommiamo due vettori riga e mettiamo il risultato in un altro vettore
    int *ret = malloc(numColonne * sizeof(int));
    for(int i = 0; i < numColonne; i++){
        ret[i] = riga1[i] + riga2[i];
    }
    return ret;
}


int main(void){
    int **matrice = creaMatrice(3,3);
    matrice[0][0] = 2;
    matrice[0][1] = 7;
    matrice[0][2] = 7;

    matrice[1][0] = 1;
    matrice[1][1] = 4;
    matrice[1][2] = 2;

    matrice[2][0] = 1;
    matrice[2][1] = 3;
    matrice[2][2] = 5;
    
    printf(eUgualeSommaRighe(matrice, 3, 3) ? "True" : "False");

    eliminaMatrice(matrice, 3);
}