#include "utilita.h"

int main(void)
{   srand(time(NULL)); //come seed per farlo variare sempre universalmente si usa l'ora, ma questa è una soluzione poco sicura
    //la funzione time si invoca in questo modo per ottenere solo l'orario
    for(int i = 0; i < 10; i++)
    {   int numero = rand() %101;
        printf("%d\n", numero);
    }

    int **mat = creaMatriceCasuale(5, 8);
    stampaMatrice(mat, 5, 8);
    eliminaMatrice(mat, 5);
}