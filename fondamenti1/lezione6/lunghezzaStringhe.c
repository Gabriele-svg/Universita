#include <stdio.h>
#include <stdbool.h>

int main(void){
    char saluto[] = "Ciao!";
    bool trovatoTerminatore = false;
    int i = 0;
    int len = 0;

    while (!trovatoTerminatore){
        if(saluto[i] != '\0'){
            len++;
            i++;
        }
        else{
            trovatoTerminatore = true;
        }
    }
    printf("%d\n", len);

    int c = 0;
    for( char *p = saluto; p!= '\0'; p++){
        c++;
    }
    printf("%d", c);
}