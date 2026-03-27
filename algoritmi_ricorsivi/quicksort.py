import random
import time

def quick_sort(lista):
    l = len(lista)
    if l <= 1:
        return lista
    minori = []
    maggiori = []
    uguali_pivot = []
    pivot = lista[l - 1]
    for elemento in lista:
        if elemento < pivot:
            minori.append(elemento)
        elif elemento > pivot:
            maggiori.append(elemento)
        elif elemento == pivot:
            uguali_pivot.append(elemento)
    return quick_sort(minori) + uguali_pivot + quick_sort(maggiori)

start_time = time.time()
random.seed()
lista = []
for _ in range(1000):
    lista.append(random.random())
quick_sort(lista, 0, len(lista) - 1)
end_time = time.time()
time = end_time - start_time
print(f'{time:6f} secondi')
    