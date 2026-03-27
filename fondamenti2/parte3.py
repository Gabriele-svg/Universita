import razionale

r = razionale.Razionale(2,-3)

print(r)

b = (10, [7 ,8 ,9]) #con le parentesi tonde creo delle liste immutabili, posso stamparli, indicizzarli ma non modificarli : Tuple
#in questo caso la lista è modificabile perché è immutabile il contenuto della tupla non degli oggetti presenti nella tupla, purché questi ultimi siano mutabili
frutta = {'mela', 'fragola', 'pera', 'banana'} #insieme o set, la ricerca esistenziale è velocissima, ma perdiamo l'ordine
#non si può definire un insieme vuoto come nome = {}

x = set() #cosi si crea l'insieme vuoto 

a = set('abracadabra') #il set non salva le lettere duplicate, prende solo quelle singole, perché ordina tutti gli elementi secondo degli indirizzi ed evita problemi di collisione 


#Dictionary

#i dizionari sono formati da una chiave e un valore

diz = {1 : 'a', 2 : 'b', 3 : 'c'} #l'uso del dizionario è oriantato alle chiavi e non ai valori 

diz[4] = '0'

print(diz[3])

#il controllo in sui dizionari lavora solo sulle chiavi 
#il metodo nome_dizionario.keys() ti fa vedere solo le chiavi

s = 'ahdfkljahdkfjhakldsjfh'

def conta_lettere(str):
    ret = {}
    for carattere in str:
        if carattere not in ret:
            ret[carattere] = 1
        else:
            ret[carattere] += 1
    
    for lettera in ret:
        print(f'La lettera : {lettera} compare {ret[lettera]} volte \n')

