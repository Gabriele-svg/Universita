#include "utilita.h"

void bubbleSort(int *array, int dim);
void scambio(int *array, int i1, int i2);

//algoritmi di ordinamento quadratici = ordine di n^2 confronti dove n è la lunghezza dell'array
//Qual e' il numero minimo di confronti che devo fare per forza? 
//Per ordinare un'array di n elementi il numero minimo è n * log2(n)

void bubbleSort(int *array, int dim)
{   for(int i = 0; i < dim - 1; i++) //i è l'indice del numero dal quale dobbiamo partire a confrontare
    {   for(int j = dim - 1; j > i + 1; j--) // la j deve andare indietro fino all'elemento prima di quello da confrontare
        {   if(array[j] < array[j - 1]) //per ogni j ci chiediamo se l'elemento prima è maggiore
            {   scambio(array, j, j - 1);  //infine scambiamo
            } 
        }

    }
}

void scambio(int *array, int i1, int i2)
{   int t = array[i1];
    array[i1] = array[i2];
    array[i2] = t;
}

void selectionSort(int *array, int dim)
{   for(int i = 0; i < dim -1; i++) //creiamo un ciclo che va dal primo al penultimo, perché l'ultimo dopo tutte le operazioni sarà automaticamente sortato
    {   int indiceMinimo = i; //memorizziamo il primo indice minimo inizializzato ad i
        for(int j = i+1; j < dim; j++)  //per trovare un nuovo minimo creiamo il ciclo j che parte dall'elemento dopo l'iesimo
        {   if(array[j] < array[indiceMinimo]) //con l'if troviamo il nuovo indice minimo
            {   indiceMinimo = j;   //lo salviamo nella variabile indice minimo
            }
        }
        scambio(array, i, indiceMinimo);
    }
}

//considerare a partire dal primo elemento la parte ordinata e aumentare il size della parte ordinata una volta per  ciclo fino al numero massimo
//prendere il numero successivo alla parte ordinata
//confrontarlo a quelli della parte ordinata e se è minore di questi, stampare il numero della parte ordinata nell'indice a destra
//se invece è maggiore, stampare il numero stesso nello slot a destra

void insertionSort(int *array, int dim)
{   for(int i = 1; i < dim; i++) //in una lista il primo elemento sarà sempre la parte ordinata
    {   int t = array[i];   //salvare il numero a destra della parte ordinata
        int j = i - 1;      //prendere l'indice di j 
        while(j >= 0 && t < array[j]) //fintato che j è valido e t inferiore ai numeri della parte ordinata
        {   array[j + 1] = array[j]; //salva quei numeri a destra del loro slot
            j--;
        }
        array[j + 1] = t; //se no salva t nel suo slot a destra
    }
}



int main(void)
{   int v[5] = { 5, 7, 6, 9, 0};
    stampaArray(v, 5);
    insertionSort(v, 5);
    stampaArray(v, 5);

    return EXIT_SUCCESS;
}