class Nodo:
    def __init__(self, info):
        self.info = info #informazione contenuta nel nodo
        self.successivo = None #è nulla perché non possiamo puntare a qualcosa se immaginassimo il caso in cui questo è il primo nodo 

    def __repr__(self):
        return str(self.info)
    
class ListaConcatenata:
    def __init__(self):
        self._inizializza()

    #se c'è un pezzo di codice che possiamo riutilizzare le inseriamo in un informazione

    def _inizializza(self):
        self._testa = None
        self._coda = None
        self._lunghezza = 0

    def svuota(self):
        self._inizializza()

    def aggiunta_in_coda(self, valore):
        nuovo = Nodo(valore) #creiamo un nodo con il valore ricevuto
        if self.e_vuota: #caso lista vuota
            self._testa = nuovo #la coda sarà anche la testa
        else:
            self._coda.successivo = nuovo #se non è vuota allora dovremo mettere un successivo alla coda
        self._coda = nuovo #dunque la nuova coda sarà il valore, nella vecchia coda potremo arrivare solo grazie al puntatore presente nel nodo precedente ad essa 
        lunghezza += 1

    #scrivere il metodo aggiungi in testa
    def aggiungi_in_testa(self, valore): #stesso ragionamento ma con la testa
        nuovo = Nodo(valore)
        if self.e_vuota(self):
            self._coda = nuovo
        nuovo.successivo = self._testa
        self._testa = nuovo
        lunghezza +=1
    
    def e_vuota(self):
        return self._lunghezza == 0

    def __repr__(self): #rappresentazione a stringa della nostra lista 
        ret = '['
        corrente = self._testa
        while corrente is not None:
            ret += str(corrente) #quando usiamo il costruttore a stringa richiamiamo implicitamente il metodo repr, per questo mettiamo corrente e non corrente.value
            if corrente is not self._coda:
                ret += ' -> '
            corrente = corrente.successivo
        ret += ']'
        return ret
    
    def __len__(self):
        return self._lunghezza