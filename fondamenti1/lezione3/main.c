#include <stdio.h>
#include <stdint.h>

/* int main(void){
    int a = 0;
    if(a = 1){ //con un solo uguale si prende il valore dell'assegnamento, quindi se a = 0 risulta falso perchè bool falso, se a = 1 risulta vero perché a !=0 è bool vero
        puts("OK");
    }
    else{
        puts("NO");
    }
} */

int main(void){
    int a = 0;
    float b = 0;

    int dimensioneA = sizeof(a); //questo operatore ci serve per vedere quanti byte occupa in memoria un elemento

    int dimensioneB = sizeof(b);

    int dimensioneInt = sizeof(int); //questo fa vedere la dimensione di un tipo di variabile

    double c = 0.00;

    int dimensioneC = sizeof(c);
    
    long double d = 0; // questo serve per dichiarare variabili più lunghe ovvero con più byte 

    int dimensioneD = sizeof(d);

    printf("%d\n", dimensioneA);

    printf("%d\n", dimensioneB);

    printf("%d\n", dimensioneC);

    printf("%d\n", dimensioneD);

    unsigned int variabileUInt = 0; //le variabili unsigned servono per rappresentare numeri solo positivi, possiamo quindi scrivere numeri il doppio più grandi

    printf("%d \n", sizeof(variabileUInt));

    short int variabileSInt = 0;
    
    printf("%d \n", sizeof(variabileSInt));

    long int VariabileLongInt = 0;

    printf("%d \n", sizeof(VariabileLongInt));

    long long variabileLongLong = 0; // questo tipo può essere usato solo per gli int 

    printf("%d \n", sizeof(variabileLongLong));

    int32_t variabileInt32 = 0; //questo tipo di int occupa sempre 4 byte

    char variabileChar = 'x'; //variabile che contiene un carattere

    
    long double %lf
    double %f
    float %f
    /*
    unsigned long long %llu
    long long int %lld
    unsigned long int %lu
    long int %ld
    unsigned int %u
    int %d
    unsigned short %hu
    short %hd
    char %c
    */


    return 0;
} 


int pigreco(void){
    double pi = 4;
    
    for(int i = 3; i<=11; i+=4){
        double primo = -pi / (double)i;
        double secondo = pi / (double)i+2;
        pi = pi+primo+secondo;
        printf("%f", pi);

    }

    return 0;
}