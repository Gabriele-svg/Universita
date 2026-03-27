#include <stdio.h>

int main(void){
    int eta = 60;

    if (eta<40){
        puts("Sei giovane");
    }
    else if(eta<70){
        puts("Sei vecchio");
    }
    else{
        puts("Sei vecchissimo!!");
    }


    return 0;
}