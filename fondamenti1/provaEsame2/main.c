#include "utilita.h"

typedef struct
{   char marca[10];
    char tipo[10];
    int prezzo
} Componente;

typedef struct 
{   Componente *componenti;
    int nComponenti;
    int **prodotti;
    int nProdotti;
} ProdottiComponenti; 

char *tipoEconomico(ProdottiComponenti pc);
int prezzoMedio(ProdottiComponenti pc, char *tipo);
bool budgetSufficiente(ProdottiComponenti pc, int b);
int prezzoProdotto(ProdottiComponenti pc, int prodotto);
bool verifica(ProdottiComponenti pc);
bool marcheTipoDiversi(ProdottiComponenti pc);
bool almenoUnCompoente(ProdottiComponenti pc);
bool colonnaNulla(pc, j);

char *tipoEconomico(ProdottiComponenti pc)
{   char tipoMinimo[10];
    strcpy(tipoMinimo, pc.componenti[0].tipo);
    float prezzoMedioMinimo = prezzoMedio(pc, pc.componenti[0].tipo);

    for(int i = 0; i < pc.nComponenti; i++)
    {   float prezzoMedioI = prezzoMedio(pc, pc.componenti[i].tipo);
        if(prezzoMedioI < prezzoMedioMinimo)
        {   prezzoMedioMinimo = prezzoMedioI;
            strcpy(tipoMinimo, pc.componenti[i].tipo);
        }   
    }
    char ret = malloc(10 * sizeof(char));
    strcpy(ret, tipoMinimo);
    return ret;
}

int prezzoMedio(ProdottiComponenti pc, char *tipo)
{   float sommaParziale = 0;
    int nElementi = 0;
    for(int i = 0; i < pc.nComponenti; i++)
    {   if(strcmp(pc.componenti[i].tipo, tipo) == 0) //strcmp confronta le due strighe e non ci sono differenze ritorna 0, minore di 0 stringa1<stringa2, maggiore di 0 stringa1>stringa2
        {   sommaParziale += pc.componenti[i].prezzo;
            nElementi++;
        }
    }  
    return sommaParziale / nElementi;
}

bool budgetSufficiente(ProdottiComponenti pc, int b)
{   for(int j = 0; j < pc.nProdotti; j++)
    {   int prezzoProdottoI = prezzoProdotto(pc, j);
        if(prezzoProdottoI < b)
        {   return true;
        }
    }
    return false;
}

int prezzoProdotto(ProdottiComponenti pc, int prodotto)
{   int sommaPrezzi = 0;
    for(int i = 0; i < pc.nComponenti; i++)
    {   sommaPrezzi += pc.prodotti[i][prodotto] * pc.componenti[i].prezzo;
    }
    return sommaPrezzi;
}

bool verifica(ProdottiComponenti pc)
{   return marcheTipoDiversi(pc) && almenoUnComponente(pc);
}

bool marcheTipoDiversi(ProdottiComponenti pc)
{   for(int i = 0; i < pc.nComponenti - 1; i++)
    {   for(int j =  i + 1; j < pc.nComponenti; j++)
        {   if((strcmp(pc.componenti[i].marca, pc.componenti[j].marca) == 0) && 
                (strcmp(pc.componenti[i].tipo, pc.componenti[j].tipo) == 0)) 
            {   return false;
            }
        }
    }
    return true;
}

bool almenoUnCompoente(ProdottiComponenti pc)
{   for(int j = 0; j < pc.nProdotti; j++)
    {   if(colonnaNulla(pc, j))
        {   return false;
        }
    }
    return true;
}

bool colonnaNulla(ProdottiComponenti pc, int j)
{   for(int i = 0; i < pc.nComponenti; i++)
    {   if(pc.prodotti[i][j] != 0)
        {   return false;
        }
    }
    return true;
}