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

float trattaEconomica(Compagnia c);
int minimoDist(int **distanze, int nAeroporti);
float minimoCons(Aeromobile *aeromobili, int nAeromobili);
bool verifica(Compagnia c);
bool codiciDistinti(Aeromobile *aeromobili, int nAeromobili);
bool disugTriang(int **distanze, int nAeroporti);
float consumoPercorso(Compagnia c, char codiceAeromobile[5], int *percorso, int lunghezzaPercorso);

float trattaEconomica(Compagnia c)
{   

}