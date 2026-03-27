import random
import time

def quick_sort_ric(lista, inizio, fine):
    if inizio < fine:
        posizione_partizione = partiziona(lista, inizio, fine) #verifichiamo dove si trova il pivot
        quick_sort_ric(lista, inizio, posizione_partizione - 1) #sorting della zona a sinistra del pivot
        quick_sort_ric(lista, posizione_partizione + 1, fine) #di quella a destra

def partiziona(lista, inizio, fine):
    pivot = lista[fine]
    indice_minori = inizio #indice dei numeri che saranno minori del pivot
    for i in range(inizio, fine): #scorrimento di tutta la lista tranne che dell'ultimo numero
        if i <= pivot:  #ordinamento
            scambia(lista, i, indice_minori) #scambio tra l'indice corrente e l'indice dei numeri minori
            indice_minori += 1 #incremento indice dei minori
    scambia(lista, indice_minori, lista[fine]) #scambiamo l'ultimo indice incrementato dei minori con il pivot per metterlo nel posto giusto
    return indice_minori #restituiamo l'indice dei minori

def scambia(lista, i, j):
    temp = lista[i]
    lista[i] = lista[j]
    lista[j] = temp

def quicksort(lista):
    quick_sort_ric(lista, 0, len(lista) - 1)

lista = [9, 8, 16, 12, 3, 6, 7]
quicksort(lista)
print(lista)