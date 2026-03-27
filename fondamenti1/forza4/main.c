#include "utilita.h"


void inserisciPedina(int **matrice, int colonna, int *turno);
bool controlloVittoria(int **matrice);
bool controlloRighe(int **matrice);
bool controlloColonne(int **matrice);
bool controlloDiagonali(int **matrice);
bool verificaGrigliaPiena(int **matrice);
void stampaMatriceForzaQuattro(int **matrice);

void inserisciPedina(int **matrice, int colonna, int *turno)
{   bool fine = false;  
    for (int i = 5; i >= 0; i--)  
    {   if(matrice[i][colonna] != 0 && i == 0)
        {   printf("La colonna è piena\n");
            *turno -= 1;
        }
        if (matrice[i][colonna] == 0)  
        {   if (*turno % 2 == 0)
                matrice[i][colonna] = 2;  
            else
                matrice[i][colonna] = 1;  
            fine = true;  
            break;
        }
    }
}

bool controlloVittoria(int **matrice)
{   if(controlloRighe(matrice) || controlloColonne(matrice) || controlloDiagonali(matrice))
    {   return true;
    }
    return false;
}

bool controlloRighe(int **matrice)
{   for(int i = 0; i < 6; i++)
    {   for(int j = 0; j < 4; j++)
        {   if((matrice[i][j] == matrice[i][j + 1]) &&
            (matrice[i][j] == matrice[i][j + 2]) && 
            (matrice[i][j] == matrice[i][j + 3]) &&
            (matrice[i][j] != 0))
            {   return true;
            }
        }
    }
    return false;
}

bool controlloColonne(int **matrice)
{   for(int j = 0; j < 7; j++)
    {   for(int i = 0; i < 3; i++)
        {   if((matrice[i][j] == matrice[i + 1][j]) && 
            (matrice[i][j] == matrice[i + 2][j]) && 
            (matrice[i][j] == matrice[i + 3][j]) && 
            (matrice[i][j] != 0))
            {   return true;
            }
        }
    }
    return false;
}

bool controlloDiagonali(int **matrice)
{   for(int i = 0; i < 3; i++)
    {   for(int j = 0; j < 3; j++)
        {   if((matrice[i][j] == matrice[i + 1][j + 1]) && 
            (matrice[i][j] == matrice[i + 2][j + 2]) && 
            (matrice[i][j] == matrice[i + 3][j + 3]) && 
            (matrice[i][j] != 0))
            {   return true;
            }
        }
    }
    for(int i = 0; i < 3; i++)
    {   for(int j = 3; j < 6; j++)
        {   if((matrice[i][j] == matrice[i + 1][j - 1]) &&
            (matrice[i][j] == matrice[i + 2][j - 2]) &&
            (matrice[i][j]== matrice[i + 3][j - 3]) &&
            (matrice[i][j] != 0))
            {   return true;
            }
        }
    }
    return false;
}

bool verificaGrigliaPiena(int **matrice)
{   for(int i = 0; i < 6; i++)
    {   for(int j = 0; j < 7; j++)
        {   if(matrice[i][j] == 0)
            {   return false;
            }
        }
    }
    return true;
}

void stampaMatriceForzaQuattro(int **matrice)
{   for(int i = 0; i < 6; i++)
    {   for(int j = 0; j < 7; j++)
        {   if(matrice[i][j] == 1)
            {   printf("X ");
            }
            else if(matrice[i][j] == 2)
            {   printf("O ");

            }
            else if(matrice[i][j] == 0)
            {   printf("_ ");
            }
        }
        puts("");
    }
}

int main(void)
{   int **M = creaMatriceNulla(6,7);
    int turno = 1;
    int vinto = false;

    while(!vinto)
    {   if(verificaGrigliaPiena(M))
        {   printf("La griglia è piena, la partita è in stallo");
            return EXIT_FAILURE;
        }
        int colonna;
        printf("Turno numero %d\n", turno);
        printf("Inserisci la pedina\n");
        scanf("%d", &colonna);
        if(colonna <= 6 && colonna >= 0)
        {
        inserisciPedina(M,colonna, &turno);                
        turno++;
        stampaMatriceForzaQuattro(M);
        
        if(controlloVittoria(M))
        {   vinto = true;
        }
        }
        else if(colonna > 6)
        {   printf("La colonna scelta non è valida, riprovare\n");
        }
    }
    if(controlloVittoria(M))
    {   if(turno % 2 != 0)
        {   printf("La vittoria va al Giocatore 2");
        }
        else
        {   printf("La vittoria va al Giocatore 1");
        }

    }
    eliminaMatrice(M,6);
    return EXIT_SUCCESS;
}