#include "utilita.h"

//inserimento di un operatore che permette di ampliare lo spazio di un array


int main(void)
{   int *a = malloc(5 * sizeof(int));
    
    for(int i = 0; i < 5; i++)
    {   a[i] = (i + 1) * 10;
    }

    printf("Puntatore 'a' prima di realloc %zu\n", a);

    a = realloc(a, 10 * sizeof(int));

    printf("Puntatore 'a' dopo il realloc %zu\n", a);

    for(int i = 0; i < 10; i++)
    {   printf("a[%d] = %d \n", i, a[i]);
    }
    free(a);

    return EXIT_SUCCESS;
}