#include "utilita.h"

#define GRANDEZZA_CAMPO 70
#define TARTARUGA 1 
#define LEPRE 2
#define PASSO_VELOCE 3 //avanti
#define SCIVOLATA 6    //indietro
#define PASSO_LENTO 1   //avanti
#define GRANDE_SALTO 9  //avanti
#define GRANDE_SCIVOLATA 12 //dietro
#define PICCOLO_SALTO 1 //avanti
#define PICCOLA_SCIVOLATA 2 //dietro

int generazioneNumeroCasuale(void);
int **generaGrigliaGioco(void);
void stampaGrigliaGioco(int **griglia);
void eliminaGrigliaGioco(int **griglia);
void spostamentoTartaruga(int **griglia, int numeroGenerato);
void spostamentoLepre(int **griglia, int numeroGenerato);
bool controlloVittoria(int **griglia);

int generazioneNumeroCasuale(void)
{   srand(time(NULL));
    int r;
    return r = rand() % 11;
}

int **generaGrigliaGioco(void)
{   int **griglia = creaMatriceNulla(2, GRANDEZZA_CAMPO);
    return griglia;
}

void stampaGrigliaGioco(int **griglia)
{   for(int i = 0; i < 2; i++)
    {   for(int j = 0; j < 70; j++)
        {   if(griglia[i][j] == 0)
            {   printf("_");
            }
            if(griglia[i][j] == TARTARUGA)
            {   printf("T");
            }
            if(griglia[i][j] == LEPRE)
            {   printf("H");
            }
        }
        puts("");
    }
}

void eliminaGrigliaGioco(int **griglia)
{   for(int i = 0; i < 2; i++)
    {   free(griglia[i]);
    }
    free(griglia);
}

void spostamentoTartaruga(int **griglia, int numeroGenerato)
{   for(int j = 0; j < 70; j++)
    {   if(griglia[0][j] == TARTARUGA)
        {   griglia[0][j] = 0;
            if(numeroGenerato >= 1 && numeroGenerato<= 5)
            {   if(j + PASSO_VELOCE <= 69)
                {   griglia[0][j + PASSO_VELOCE] = TARTARUGA;
                    break;
                }
                else
                {   griglia[0][69] = LEPRE;
                    break;
                }
            }

            if(numeroGenerato >= 6 && numeroGenerato<= 7)
            {   griglia[0][j - SCIVOLATA] = TARTARUGA;
                break;
            }

            if(numeroGenerato >= 8 && numeroGenerato<= 10)
            {   if( j + PASSO_LENTO <= 69)
                {   griglia[0][j + PASSO_LENTO] = TARTARUGA;
                    break;
                }
                else
                {   griglia[0][69] = LEPRE;
                    break;
                }
            }

        }
    }
}

void spostamentoLepre(int **griglia, int numeroGenerato)
{   for(int j = 0; j < 70; j++)
    {   if(griglia[1][j] == LEPRE)
        {   if(numeroGenerato >= 1 && numeroGenerato<= 2)
            {   break;
            }

            griglia[1][j] = 0;

            if(numeroGenerato >= 3 && numeroGenerato<= 4)
            {   if(j + GRANDE_SALTO <= 69)
                {   griglia[1][j + GRANDE_SALTO] = LEPRE;
                    break;
                }
                else
                {   griglia[1][69] = LEPRE;
                    break;
                }
            }

            if(numeroGenerato >= 5 && numeroGenerato<= 6)
            {   griglia[1][j - GRANDE_SCIVOLATA] = LEPRE;
                break;
            }

            if(numeroGenerato >= 7 && numeroGenerato<= 8)
            {   if(j + PICCOLO_SALTO <= 69)
                {   griglia[1][j + PICCOLO_SALTO] = LEPRE;
                    break;
                }
                else
                {   griglia[1][69] = LEPRE;
                    break;
                }
            }

            if(numeroGenerato >= 9 && numeroGenerato<= 10)
            {   griglia[1][j - PICCOLA_SCIVOLATA] = LEPRE;
                break;
            }
        }
    }

}

bool controlloVittoria(int **griglia)
{   if(griglia[0][69] != 0 || griglia[1][69] != 0)  
    {   return true;
    }
    return false;
}

int main(void)
{   int **griglia = generaGrigliaGioco();
    printf("ON YOUR MARK, GET SET\n");
    printf("BANG              !!!\n");
    printf("AND THEY ARE OFF  !!!\n");

    bool vinto = false;

    while(!vinto)
    {   int numeroRandom = generazioneNumeroCasuale();
        if(numeroRandom > 0)
        {   spostamentoTartaruga(griglia, numeroRandom);
            spostamentoLepre(griglia, numeroRandom);
            stampaGrigliaGioco(griglia);
        }
        vinto = controlloVittoria(griglia);
    }

    eliminaGrigliaGioco(griglia);
}   