def ricerca_binaria_ric(lista : list, valore, inizio, fine):
    if fine < inizio:
        return False
    centro = (inizio + fine) // 2
    if lista[centro] == valore:
        return True
    if valore > lista[centro]:
        inizio = centro + 1
        return ricerca_binaria_ric(lista, valore, inizio, fine)
    if valore < lista[centro]:
        fine = centro - 1
        return ricerca_binaria_ric(lista, valore, inizio, fine)
    
def ricerca_binaria(lista, valore):
    return ricerca_binaria_ric(lista, valore, 0, len(lista))



def main():
    # Lista ordinata di numeri
    lista = [2, 5, 8, 12, 16, 23, 29, 35, 42, 56, 61, 72, 85, 97]
    print(ricerca_binaria(lista, 16))

main()