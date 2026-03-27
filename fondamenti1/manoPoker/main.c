#include "utilita.h"

typedef enum 
{   asso, due, tre, quattro, cinque, sei, sette, otto, nove, dieci, jack, donna, re
}Valore;

typedef enum
{   picche, cuori, fiori, quadri
}Seme;


typedef struct
{   Valore valore;
    Seme seme;
} Carta;

void insertionSort(int *array, int numElementi);
void scambia(int *array, int i1, int i2);


Carta *generaMano(void)
{   srand(time(NULL));
    Carta *ret = malloc(5 * sizeof(Carta));
    for(int i = 0; i < 5; i++)
    {   ret[i].valore = rand() % 13;
        switch (rand() % 4)
        {   case 1:
                strcpy(ret[i].seme, "Picche");
                break;
            case 2:
                strcpy(ret[i].seme, "Cuori");
                break;
            case 3:
                strcpy(ret[i].seme, "Fiori");
                break;
            case 4:
                strcpy(ret[i].seme, "Quadri"); 
                break;   
        }
        if(i != 0)
        {   for(int j = 0; j < 5; j++)
            {   if(j != i && ret[j].valore == ret[i].valore && ret[j].seme == ret[i].seme)
                {   i--;
                }
            }
        }
    }
    return ret;
}

bool contieneScala(Carta *mano)
{   insertionSort(, 5)

}

void insertionSort(int *array, int numElementi)
{   for(int i = 1; i < numElementi; i++)
    {   int valore = array[i];
        int j = i - 1;
        while(j >= 0 && array[j] > valore)
        {   array[j + 1] = array[j];
            j--;
        }
        array[j + 1] = valore;
    }
}

void scambia(int *array, int i1, int i2)
{   int t = array[i1];
    array[i1] = array[i2];
    array[i2] = t;
}


int main(void)
{   Carta *set = generaMano();

    for(int i = 0; i < 5; i++)
    {   printf("Carta %d %d %s", i, set[i].valore, set[i].seme);
    }


    free(set->valore);
    free(set->seme);
    free(set);
}