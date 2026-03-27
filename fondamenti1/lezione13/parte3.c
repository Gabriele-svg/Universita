#include "utilita.h"

//quando dobbiamo definire un concetto e nella sua definizione usiamo il concetto stesso, questo si chiama definizione ricorsiva
//quando questo concetto si applica alle funzioni abbiamo le funzioni ricorsive
//in c possiamo usare le funzioni ricorsive:

int fattoriale(int n);

int fattoriale(int n) //creazione della funzione fattoriale
{   if(n == 1)
    {   return 1;
    }
    return n * fattoriale(n-1); //utilizzo ricorsivo della funzione fattoriale all'interno della funzione stessa
}

int fibonacci(int n) //creazione della funzione fibonacci
{ if(n ==1 || n == 2)
    {   return 1;
    }
    return fibonacci(n-1)+fibonacci(n-2); //utilizzo ricorsivo doppio della funzione fibonacci
}

//la ricorsivita della funzione fibonacci è altamente inefficente perché calcola molteplici volte la stessa cosa

//1) la ricorsione non aggiunge niente in termini di potere espressivo, ricorsione e iterazione sono equivalenti
//2) nella maggior parte dei casi un programma iterativo è più veloce di uno ricorsivo, l'invocazione di una funzione ha un costo 
//   in termini di performance, dunque rallenta leggermente il processo
//3) in alcuni casi scrivere un algoritmo con la forma ricorsiva permette di scrivere soluzioni più semplici


int main(void)
{   int risultato = fattoriale(4);
    printf("Il risultato è: %d.\n", risultato);
    return EXIT_SUCCESS;
    int risultato2 = fibonacci(7);
    printf("Il risultato 2 è: %d. \n", risultato2);
}