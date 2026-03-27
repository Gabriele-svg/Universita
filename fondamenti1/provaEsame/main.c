#include "utilita.h"

typedef struct 
{   char codice[5];
    int passeggeri;
    float consumoPerKm;
}Aeromobile;

typedef struct
{   Aeromobile *aeromobili;
    int nAeromobili;
    int **distanze;
    int nAeroporti;    
}Compagnia;

int minimoDist(int **distanze, int nAeroporti);
float minimoCons(Aeromobile *aeromobili, int nAeromobili);
bool verifica(Compagnia c);
bool codiciDistinti(Aeromobile *aeromobili, int nAeromobili);
bool disugTriang(int **distanze, int nAeroporti);
float consumoPercorso(Compagnia c, char codiceAeromobile[5], int *percorso, int lunghezzaPercorso);

float trattaEconomica(Compagnia c)
{   int distanzaMinima = minimoDist(c.distanze, c.nAeroporti);
    float consumoMinimo = minimoCons(c.aeromobili, c.nAeromobili);
    return distanzaMinima * consumoMinimo;
}

int minimoDist(int **distanze, int nAeroporti)
{   int ret = distanze[0][1];
    for(int i = 0; i < nAeroporti - 1; i++)
    {   for (int j = i + 1 ; j < nAeroporti; j++)
        {   if(distanze[i][j] < ret)
            {   ret = distanze[i][j];
            }
        }  
    }
    return ret;
}

float minimoCons(Aeromobile *aeromobili, int nAeromobili)
{   float ret = aeromobili[0].consumoPerKm;
    for (int i = 0; i < nAeromobili; i++)
    {   if(aeromobili[i].consumoPerKm < ret)
        {   ret = aeromobili[i].consumoPerKm;
        }
    }
    return ret;
}

bool verifica(Compagnia c)
{   return codiciDistinti(c.aeromobili, c.nAeromobili)&&
                    disugTriang(c.distanze, c.nAeroporti);

}

bool codiciDistinti(Aeromobile *aeromobili, int nAeromobili)
{   for (int i = 0; i < nAeromobili; i++)
    {   char codice[5] = aeromobili[i].codice;
        for (int j = i + 1 ; j < nAeromobili; j++)
        {   if(strcmp(codice, aeromobili[j].codice) == 0)
            {   return false;
            }                
        }        
    }
    return true;
}

bool disugTriang(int **distanze, int nAeroporti)
{   for (int i = 0; i < nAeroporti; i++)
    {   for (int j = 0; j < nAeroporti; j++)
        {   for (int k = 0; k < nAeroporti; k++)
            {   if(distanze[i][j] > distanze[i][k] + distanze[k][j])
                {   return false;
                }                       
            }           
        }
    }
    return true;
}

float consumoPercorso(Compagnia c, char codiceAeromobile[5], 
                        int *percorso, int lunghezzaPercorso)
{   float consumo = 0;
    for(int i = 0; i < c.nAeromobili; i++)
    {   if(strcmp(c.aeromobili[i].codice, codiceAeromobile) == 0)
        {   consumo = c.aeromobili[i].consumoPerKm;
        }
    }
    int distanzaTotale = 0;
    for(int i = 0; i < lunghezzaPercorso - 1; i++)
    {   int aeroportoPartenza = percorso[i];
        int aeroportoDestinazione = percorso[i + 1];
        distanzaTotale = c.distanze[aeroportoPartenza][aeroportoDestinazione];
    }
    return consumo * distanzaTotale;
}
