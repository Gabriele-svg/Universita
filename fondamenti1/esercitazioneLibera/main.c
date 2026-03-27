#include <stdio.h>
#include <stdlib.h>
#include <math.h>
#include <string.h>


typedef struct
{   char marca[30];
    char modello[30];
    int cilindrata;
    int annoImmatricolazione;
    char nomeProprietario[30];
    char congnomeProprietario[30];
} Automobile;

typedef struct 
{   Automobile *automobili;
    int nAutomobili;
} Autosalone;

void venditaAuto(Autosalone a , char modello[], char nomeAquirente[], char cognomeAquirente[])
{   for(int i = 0; i < a.nAutomobili; i++)
    {   if(strcmp(modello, a.automobili[i].modello))
        {   printf("L'auto è disponibile in negozio");
            strcpy(a.automobili[i].nomeProprietario, nomeAquirente);
            strcpy(a.automobili[i].congnomeProprietario, cognomeAquirente);
        }
    }    
}

void visualizzaProprietariCilindrataSuperiore(Autosalone a)
{   for(int i = 0; i < a.nAutomobili; i++)
    {   if(a.automobili[i].cilindrata >= 1800)
        {   printf("%s\n", a.automobili[i].congnomeProprietario);
        }
    }   
}