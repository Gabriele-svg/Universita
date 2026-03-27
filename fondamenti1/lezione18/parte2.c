#include "utilita.h"

typedef struct
{   int numero;
    char intestatario[30];
    float saldoIniziale;
} ContoCorrente;

typedef struct 
{   int numeroContoPartenza;
    int numeroContoDestinazione;
    float ammontare;
} Movimento;

typedef struct 
{   ContoCorrente *contiCorrenti;
    int numContiCorrenti;
    Movimento *movimenti;
    int numMovimenti;
} Banca;

float saldo(Banca b, int numeroConto);
char *intestatarioContoPiuRicco(Banca b);
int numContoPiuMovimenti(Banca b);

float saldo(Banca b, int numeroConto)
{   float ret = 0;
    for(int i = 0; i < b.numContiCorrenti; i++)
    {   if(b.contiCorrenti[i].numero == numeroConto)
        {   ret = b.contiCorrenti[i].saldoIniziale;
            break;
        }
    }
    for(int j = 0; j < b.numMovimenti; j++)
    {   if(b.movimenti[j].numeroContoPartenza == numeroConto)
        {   ret -= b.movimenti[j].ammontare;
        }
        else if(b.movimenti[j].numeroContoDestinazione == numeroConto)
        {   ret += b.movimenti[j].ammontare;
        }   
    }
    return ret;
}

char *intestatarioContoPiuRicco(Banca b)
{   ContoCorrente contoMax = b.contiCorrenti[0]; //prendo come massimo il primo conto
    float saldoMax = saldo(b, b.contiCorrenti[0].numero); // e ne salvo il suo saldo
    for(int i = 1; i < b.numContiCorrenti; i++)
    {   float saldoContoI = saldo(b, b.contiCorrenti[i].numero); //prendo il saldo dell'iesimo conto
        if(saldoContoI > saldoMax) // lo confronto con quello massimo
        {   contoMax = b.contiCorrenti[i]; //se true lo salvo come contoMax
            saldoMax = saldoContoI; // e ne prendo come valore il suo saldo
        }
    }
    return contoMax.intestatario; //rimanderò indietro il suo intestatario
}

int numContoPiuMovimenti(Banca b)
{   ContoCorrente contoMax = b.contiCorrenti[0];
    int numMovimentiMax = contaMovimenti(b, b.contiCorrenti[0].numero);
    for(int i = 0; i < b.numContiCorrenti; i++)
    {   int numMovimentiI = contaMovimenti(b, b.contiCorrenti[i].numero);
        if(numMovimentiI > numMovimentiMax)
        {   contoMax = b.contiCorrenti[i];  
            numMovimentiMax = numMovimentiI;
        }
    }   
    return contoMax.numero;
}

int contaMovimenti(Banca b, int numeroConto)
{   int conta = 0;
    for(int i = 0; i < b.numMovimenti; i++)
    {   if(b.movimenti[i].numeroContoPartenza == numeroConto || 
        b.movimenti[i].numeroContoDestinazione == numeroConto)
        {   conta++;
        }
    }
    return conta;
}


int main(void)
{

}