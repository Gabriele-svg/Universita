import gestione_comitive

mario = gestione_comitive.Persona('Mario', 'Rossi', 2005)
luigi = gestione_comitive.Persona('Luigi', 'Rossi', 2005) 

#chiedersi sempre se le operazioni sugli oggetti sono gia definite e l'operazione viene fatta in automatico 
#con l'underscore prima del nome dei metodi delle classi che abbiamo creati sono immutabili salvo la cortesia
#di chi usa la nostra classe
print(mario.get_nome())

amici = [mario, luigi]

for amico in amici:
    nome = amico.get_nome()
    eta = 2025 - amico.get_anno_nascita()
    print(f'nome : {nome}, età: {eta}')

veronica = gestione_comitive.Persona('veronica', 'magisano', 2005) #il migliore degli oggetti


n = 35
risposta = 'altro' if n > 20 else 'palle'

v = 2.912387

print(f'{v:.2f}') #:.2f serve per dire quante cifre dopo la virgola voglio rappresentare 

num = 1000000000

print(f'{num:,}') #:, serve per separare le migliaia con la virgola

n2 = 10_000_000_000 #in questo modo anche dal punto di vista del codice diamo una separazione alle migliaia

stringa = 'abcde'

print(f'{stringa:>10}') #allinea la stringa a destra di dieci, in questo caso mette 5 spazi a sinistra 

for n in range(10,26):
    print(f'{stringa:>n}')

print(f'{stringa:^10}') #con l'apice la allinea al centro

pass #la sua semantica è nessuna informazione