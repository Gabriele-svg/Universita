#include "utilita.h"

bool eAnagramma(const char *s1, const char *s2);
int contaCarattere(char c, const char *s);

bool eAnagramma(const char *s1, const char *s2){
    int lunghezza = strlen(s1);
    if (lunghezza != strlen(s2)){
        return false;
    }
    for(int i = 0; i < lunghezza; i++){
        char c = s1[i];
        if(contaCarattere(c, s1) != contaCarattere(c, s2)){
            return false;
        }
    }
    return true;
}

int contaCarattere(char c, const char *s){
    int contatore = 0;
    for(int i = 0; i < strlen(s)-1 ; i++){
        if(c == s[i]){
            contatore++;
        }
    }
    return contatore;
}

int main(void){
    char *prima = "a";
    char *seconda = "b";
    printf(eAnagramma(prima, seconda) ? "true" : "false");

    return EXIT_SUCCESS;
}