def bubble_sort(lista: list):
    for i in range(0, len(lista) - 1):
        for j in range(len(lista) - 1, i - 1, -1):
            if(lista[j] < lista[j - 1]):
                scambio(lista, j, j - 1)

def selection_sort(lista: list):
    for i in range(0, len(lista) - 1):
        min = i
        for j in range(i + 1, len(lista)):
            if(lista[j] < lista[min]):
                min = j
        scambio(lista, i, min)  

def insertion_sort(lista: list):
    for i in range(0, len(lista) - 1):
        val = lista[i]
        j = i - 1
        while(j >= 0 and lista[j] > val):
            lista[j + 1] = lista[j]
            j -= 1
        lista[j + 1] = val

def scambio(lista, i, j):
    if i == j:
        exit
    temp = lista[i]
    lista[i] = lista[j]
    lista[j] = temp

lista = [1, 2, 6, 4, 2, 5, 6]
print(lista)
insertion_sort(lista)
print(lista)