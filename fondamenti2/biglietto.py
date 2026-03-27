class Biglietto:
    #in una classe posso anche mettere un attributo proprio della classe
    _numero_biglietti_venduti = 0

    def __init__(self):
        #conteggio delle istanze, ovvero tenere da parte il numero di istanze create fino a questo momento
        Biglietto._numero_biglietti_venduti += 1 #per chiamare questo oggetto che è presente nella classe, nome_classe.oggetto
        self._numero = Biglietto._numero_biglietti_venduti

    #devo dire a python che questo è un metodo statico, i decoratori iniziano con la chiocciola
    @staticmethod
    def azzera(self): #metodi statici sono i metodi che vengono invocati sulla classe e non sugli oggetti
        Biglietto._numero_biglietti_venduti = 0
    
    def __repr__(self):
        return f'Biglietto numero {self._numero}'