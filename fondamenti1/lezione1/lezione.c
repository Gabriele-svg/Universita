#include <stdio.h> //questa è una libreria contenente varie informazioni per l'input e l'output, la importiamo chiudendola tra un minore e un maggiore per delimitare il file, e la richiamiamo con il termine include
#include <stdbool.h> //il pre-processore è la parte del compilatore che prende queste librerie e le include nel programma
/*int main(void){                                                 //intestazione della funzione,e delle variabili, il termine void tra parentesi indica che non ci sono parametri, tutti i programmi restituiscono lo stato d'uscita, un numero che indica che è andato a buon fine
    int a = 3;
    int b = 2;
    float c = 1.5;
    float p = a / b;      //l'operatore di divisione se applicato a due interi restituisce la divisione intera e non con la virgola
    printf("Ciao mondo! \n");                                   //l'istruzione printf(f sta per formattato) serve per stampare sullo schermo un qualcosa, queto contenuto va delimitato dai doppi apici, \n serve per andare a capo
    printf("Siamo gli studenti di Fondamenti 1 (corso B) \n");     //l'interno della funzione si chiama corpo, in c bisogna indicare l'inizio e la fine di quest'ultimo
    printf("Il primo valore e' %d , il secondo e' %d, il terzo e' %f, il quarto e' %f. \n", a , b, c, p);    //%d(digit),%f(float) intica il tipo di variabile intera, che andremo a dare all'interno del printf

    //casting è l'operazione di interpretare una variabile di un tipo come se fosse di un altro

    float due = 2; //essendo inizializato come float risulterà 2.0
    float y = b; //casting implicito
    float r = (float)3 / 2; //casting di due da int a float
    float d = 3 / (float)b;
    int resto = a & b; // l'operazione del resto si chiama modulo
    printf("%f \n", r);
    printf("%f", d);


    return 0;                                                   //il punto e virgola indica la fine di un'istruzione
}  */

int main(void){
    int a = 5;
    int b = 5;
    int c = 5;
    a = 7;
    b = a = 7; // no
    a = 7;
    b = 7;
    c = 7;
    a++;
    a*=2; //moltiplica per due

    //vero in c è ogni numero diverso da 0, falso è lo zero

    int x = 3 < 5;
    printf ("%d", x);

    bool z = true;
    bool y = false;
    return 0;
    //per compilare da terminale entrare nella directory della cartella, ed eseguire il comando gcc nome file.c -o nome file (senza estensione)
}