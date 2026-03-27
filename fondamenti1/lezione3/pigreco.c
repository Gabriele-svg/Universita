#include <stdio.h>
#include <stdbool.h>

int main(void){
    double pi = 4;
    bool positivo= false;

    for(int denominatore = 3; denominatore < 35 ; denominatore+=2){ 
        double sommatoria = pi/denominatore;
        if(!positivo){
            sommatoria *= -1;
        }
        pi +=sommatoria;
        printf("Ho aggiunto %f, pi diventa %f \n", sommatoria, pi);
        positivo=!positivo;
    }

    return 0;
}