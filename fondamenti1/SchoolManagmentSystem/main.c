#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>
#include <string.h>

typedef struct 
{   char nome[15];
    char cognome[15];
    int matricola;
} Studente;

typedef struct 
{   char nomeCorso[15];
    Studente *studentiIscritti;
    int numStudentiIscritti;
} Corso;


typedef struct 
{   Studente *studenti;
    int numStudenti;
    Corso *corsi;
    int numCorsi;
} Scuola;

void aggiungiStudente(Scuola s, Studente stud);
void cercaStudenteDaMatricola(Scuola s, int numMatricola);
void cercaStudenteDaNome(Scuola s, char nome[]);
void trovaStudentiIscrittiCorso(Scuola s, char nomeCorso[]);

void aggiungiStudente(Scuola s, Studente stud)
{   s.numStudenti += 1; //nuova dimensione studenti
    realloc(s.studenti, (s.numStudenti * sizeof(Studente)));
    int indiceNuovoStudente = s.numStudenti - 1;
    strcpy(s.studenti[indiceNuovoStudente].nome , stud.nome);
    strcpy(s.studenti[indiceNuovoStudente].cognome , stud.cognome);
    strcpy(s.studenti[indiceNuovoStudente].matricola , stud.matricola);
}

void cercaStudenteDaMatricola(Scuola s, int numMatricola)
{   for(int i = 0; i < s.numStudenti; i++)
    {   if(s.studenti[i].matricola == numMatricola)
        {   printf("Lo studente da te cercato è %s, %s\n ", 
            s.studenti[i].nome, s.studenti[i].cognome);
        }
    }   
}

void cercaStudenteDaNome(Scuola s, char nome[])
{   for(int i = 0; i < s.numStudenti; i++)
    {   if(s.studenti[i].nome == nome)
        {   printf("Lo studente da te cercato ha come numero matricola %d", 
            s.studenti[i].matricola);
        }
    }   
}

void trovaStudentiIscrittiCorso(Scuola s, char nomeCorso[])
{   for(int i = 0; i < s.numCorsi; i++)
    {   if(s.corsi[i].nomeCorso == nomeCorso)
        {   for(int j = 0; j < s.corsi[i].numStudentiIscritti; j++)
            {   printf("Studente %d = %s , %s, %d\n", j, s.corsi->studentiIscritti[j].nome, 
                s.corsi->studentiIscritti[j].cognome, s.corsi->studentiIscritti[j].matricola);
            }
        }
    }
}



