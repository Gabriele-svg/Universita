#include <stdio.h>
#include <stdbool.h>
#include <string.h>
#include <stdlib.h>
#include <math.h>
#include <time.h>

int **creaTabellaTris(void);
void stampaTabellaTris(int **tabella);
bool inserisciPedina(int **tabella, int i, int j, int turno);
bool controllaVittoria(int **tabella);
bool controllaRighe(int **tabella);
bool controllaColonne(int **tabella);
bool controllaDiagonali(int **tabella);
void eliminaTabellaTris(int **tabella);

int **creaTabellaTris(void)
{   int **ret = calloc(3, sizeof(char*));   
    for(int i = 0; i < 3; i++)
    {   ret[i] = calloc(3, sizeof(char));
    }
    return ret;
}

void stampaTabellaTris(int **tabella)
{   for(int i = 0; i < 3; i++)
    {   for(int j = 0; j < 3; j++)
        {   if(tabella[i][j] == 0)
            {   printf("_ ");
            }
            else if(tabella[i][j] == 1)
            {   printf("X ");
            }
            else if(tabella[i][j] == 2)
            {   printf("O ");
            }
        }
        puts("");
    }

}

bool inserisciPedina(int **tabella, int i, int j, int turno)
{   if(tabella[i][j] != 0)
    {   return false;
    }
    if(turno % 2 == 0)
    {   if(tabella[i][j] == 0)
        {   tabella[i][j] = 1;
            return true;
        }       
    }
    if(turno % 2 != 0)
    {   if(tabella[i][j] == 0)
        {   tabella[i][j] = 2;
            return true;
        }
    }
    return false;
}

bool controllaVittoria(int **tabella)
{   return controllaRighe(tabella) || controllaColonne(tabella) || controllaDiagonali(tabella);
}

bool controllaRighe(int **tabella)
{   for(int i = 0; i < 3; i++)
    {   if((tabella[i][0] == tabella[i][1]) && (tabella[i][0] == tabella[i][2]) && (tabella[i][0] == 1 || tabella[i][0] == 2))
        {   return true;
        }
    }
    return false;
}

bool controllaColonne(int **tabella)
{   for(int j = 0; j < 3; j++)
    {   if((tabella[0][j] == tabella[1][j]) && (tabella[0][j] == tabella[2][j]) && (tabella[0][j] == 1 || tabella[0][j] == 2))
        {   return true;
        }
    }
    return false;
}

bool controllaDiagonali(int **tabella)
{   if((tabella[0][0] == tabella[1][1]) && (tabella[0][0] == tabella[2][2]) && (tabella[0][0] == 1 || tabella[0][0] == 2))
    {   return true;
    }
    if((tabella[0][2] == tabella[1][1]) && (tabella[0][2] == tabella[1][3]) && (tabella[0][2] == 1 || tabella[0][2] == 2))
    {   return true;
    }
    return false;
}

void eliminaTabellaTris(int **tabella)
{   for(int i = 0; i < 3; i++)
    {   free(tabella[i]);
    }
    free(tabella);
}


int main(void)
{   int **campoGioco = creaTabellaTris();
    int turno = 0;
    while(!controllaVittoria(campoGioco))
    {   int i = 0;
        int j = 0;
        printf("Inserire in che slot si vuole inserire la pedina\n");
        scanf("%d", &i);
        scanf("%d", &j);
        if(i <= 2 && j <= 2) 
        {   if(inserisciPedina(campoGioco, i, j, turno))
            {   turno++;
                stampaTabellaTris(campoGioco);
            }
            else if(!inserisciPedina(campoGioco, i, j, turno))
            {   printf("Lo slot selezionato e' gia pieno\n");
                printf("Riprovare");
            }
        }
        else
        {   printf("Slot non valido, riprovare\n");
        }
    }

    if(controllaVittoria(campoGioco) && turno % 2 != 0)
    {   printf("La vittoria va al giocatore 1\n");
    }
    else if(controllaVittoria(campoGioco) && turno % 2 == 0)
    {   printf("La vittoria va al giocatore 2\n");
    }

    return EXIT_SUCCESS;
}
