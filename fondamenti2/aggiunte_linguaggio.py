def main():
    lista = [1, 2, 3, 4, 5]

    doppi = list(map(lambda n : n * 2, lista)) #funzione map per applicare una funzione a tutti gli elementi di una lista
    #funzioni anonime, funzioni lambda, con questa sintassi, senza nome, diciamo solo cosa devono fare

    #abbiamo anche filter che prende solo i valori che rispettano una condizione

    positivi = list(filter(lambda n : n > 0, lista))