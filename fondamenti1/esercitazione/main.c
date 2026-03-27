#include <stdio.h>
#include <stdbool.h>

int main(void){
    int num1;
    int num2;
    int num3;
    scanf("%d", &num1);
    scanf("%d", &num2);
    scanf("%d", &num3);

    float media = ((float)num1+num2+num3)/3;
    printf("%f", media);

    return 0;
}

int pariDispari(void){
    int num;
    scanf("%d", &num);
    if(num%2 == 0){
        printf("%d Il numero è pari");
    }
    else {
        printf("%d Il numero è dispari");
    }
}
