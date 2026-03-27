#include "utilita.h"

bool ricercaBinaria(int *array, int numElementi,  int x) //x è l'elemento da cercare
{   int inizio = 0; 
    int fine = numElementi - 1;
    while(inizio <= fine)
    {   int centro = (inizio+fine)/2;
        if(array[centro] == x)
        {   return true;
        }
        if(array[centro] > x)
        {   inizio = centro + 1;
        }
        if(array[centro] < x)
        {   fine = centro -1;
        }
    }
    return false;
}

bool ricercaBinariaRicorsiva(int *vettore, int valoreCercato, int inizio, int fine)
{   int centro = (inizio+fine) / 2;
    if(vettore[centro] == valoreCercato)
    {   return true;
    }
    if(vettore[centro] < valoreCercato)
    {   return ricercaBinariaRicorsiva(vettore, valoreCercato, centro + 1, fine);
    }
    if(vettore[centro] > valoreCercato)
    {   return ricercaBinariaRicorsiva(vettore, valoreCercato, inizio, centro - 1);
        
    }

}

bool ricercaBinaria2(int *array, int numElementi, int x)
{   return ricercaBinariaRicorsiva(array, x , 0, numElementi - 1);
}

int main(void)
{   int sciamn[] = {3,5,8,234,6,2,7,9,9,2,6};
    int c = 234; //valore da cercare
    bool x = ricercaBinaria(sciamn, 11, c);
    printf("%d", x);
    printf(x ? "Il numero %d è contenuto nel vettore" : "Il numero %d non è contenuto nel vettore", c);
}