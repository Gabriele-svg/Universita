#include <stdio.h>
#include <stdbool.h>

int main(void){
//l'array in c è un puntatore
//l'array ha tre caratteristiche: dimensione fissa, elementi omogenei(tutti dello stesso tipo),
int a[4] = {1, 3, 4, 5}; // il simbolo a è un puntatore al primo elemento dell'array

printf("%d", *a); // questo stampa il valore del primo elemento dell'array

//con gli array non è possibile mutare il puntatore, in questo caso a non è mutabile
//a è un puntatore costante al primo elemento dell'array, immutabile

int *b = a + 1; //indirizzo di a + sizeof(int)
printf("a : %zu\n", a);
printf("b : %zu\n", b);

printf("%d ", *(a+1));
//scrivere a[1] <=> *a(a+1) sono sempre equivalenti
// funziona anche scrivere 1[a] ma è brutto

printf("%zu\n", a);   //le prime due sono equivalenti
printf("%zu\n", &a[0]);
printf("%zu\n", &a); //questa è diversa ma stampa sempre lo stesso valore

return 0;
}