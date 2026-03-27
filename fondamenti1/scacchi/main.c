#include "utilita.h"

char **creaScacchiera();
void stampaScacchiera(char **M);
void eliminaScacchiera(char **M);

char **creaScacchiera()
{   char **ret = malloc(8 * sizeof(char*));
    for(int i = 0; i < 8; i++)
    {   ret[i] = malloc(8 * sizeof(char));
    }

    ret[0][0] = '♖';
    ret[0][1] = '♘';
    ret[0][2] = '♗';
    ret[0][3] = '♕';
    ret[0][4] = '♔';
    ret[0][5] = '♗';
    ret[0][6] = '♘';
    ret[0][7] = '♖';
    for(int i = 0; i < 8; i++)
    {   ret[1][i] = '♙';
    }
    ret[0][0] = '♜';
    ret[0][1] = '♞';
    ret[0][2] = '♝';
    ret[0][3] = '♚';
    ret[0][4] = '♛';
    ret[0][5] = '♝';
    ret[0][6] = '♞';
    ret[0][7] = '♜';
    for(int i = 0; i < 8; i++)
    {   ret[1][i] = '♟';
    }
    
    for(int i = 2; i < 6; i++)
    {   for(int j = 0; j < 8; j++)
        {   ret[i][j] = '□';
        }
    }
    return ret;
}

void stampaScacchiera(char **M)
{   for(int i = 0; i < 8; i++)
    {   for(int j = 0; j < 8; j++)
        {   printf("%c", M[i][j]);
        }
        puts("");
    }
}

void eliminaScacchiera(char **M)
{   for(int i = 0; i < 8; i++)
    {   free(M[i]);
    }
    free(M);
}

int main(void)
{   char **M = creaScacchiera();
    void stampaScacchiera(M);
    void eliminaScacchiera(M);
}