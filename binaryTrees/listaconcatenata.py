class Nodo:
    def __init__(self, info):
        self.info = info
        self.successivo = None
    
    def __repr__(self):
        return str(self.info)
    
class ListaConcatenata:
    def __init__(self, lista = None):
        self._inizializza()
        if lista is not None:
            if isinstance(lista,ListaConcatenata):
                corrente = lista._testa
                while corrente is not None:
                    self.aggiungi_in_coda(corrente.info)
                    corrente = corrente.successivo
            else:
                for valore in lista:
                    self.aggiungi_in_coda(valore)
    
    def _inizializza(self):
        self._testa = None
        self._coda = None
        self._lunghezza = 0
        
    def svuota(self):
        self._inizializza()
    
    def e_vuota(self):
        return self._lunghezza == 0
    
    def aggiungi_in_coda(self, valore):
        nuovo = Nodo(valore)
        if self.e_vuota():
            self._testa = nuovo
        else:
            self._coda.successivo = nuovo
        self._coda = nuovo
        self._lunghezza += 1
        
    def aggiungi_in_testa(self, valore):
        nuovo = Nodo(valore)
        nuovo.successivo = self._testa
        self._testa = nuovo
        if self.e_vuota():
            self._coda = nuovo
        self._lunghezza += 1
            
    def rimuovi_testa(self):
        if self.e_vuota():
            raise Exception('Lista vuota.')
        if self._lunghezza == 1:
            self.svuota()
            return
        self._testa = self._testa.successivo
        self._lunghezza -= 1
    
    def rimuovi_coda(self):
        if self.e_vuota():
            raise Exception('Lista vuota.')
        if self._lunghezza == 1:
            self.svuota()
            return
        corrente = self._testa
        while corrente is not None:
            if corrente.successivo is self._coda:
                corrente.successivo = None
                self._coda = corrente
            corrente = corrente.successivo
        self._lunghezza -= 1
        
    def rimuovi(self, i):
        if i < 0 or i > self._lunghezza - 1:
            raise IndexError('Indice non valido.')
        if i == 0:
            self.rimuovi_testa()
            return
        if i == self._lunghezza - 1:
            self.rimuovi_coda()
            return
        corrente = self._testa
        for _ in range(1, i):
            corrente = corrente.successivo
        corrente.successivo = corrente.successivo.successivo
        self._lunghezza -= 1
    
    def inserisci(self, i, valore):
        if i < 0 or i > self._lunghezza - 1:
            raise IndexError('Indice non valido.')
        if i == 0:
            self.aggiungi_in_testa(valore)
            return
        corrente = self._testa
        for _ in range(1, i):
            corrente = corrente.successivo
        nuovo = Nodo(valore)
        nuovo.successivo = corrente.successivo
        corrente.successivo = nuovo
        self._lunghezza += 1
    
    def rimuovi_primo(self, valore):
        if self.e_vuota():
            raise Exception('Lista vuota.')
        if self._testa.info == valore:
            self.rimuovi_testa()
            return True
        corrente = self._testa
        while corrente is not None:
            if corrente.successivo is not None and corrente.successivo.info == valore:
                if corrente.successivo is self._coda:
                    self._coda = corrente
                corrente.successivo = corrente.successivo.successivo
                self._lunghezza -= 1
                return True     
            corrente = corrente.successivo
        return False
    
    def lista_invertita(self):
        ret = ListaConcatenata()
        corrente = self._testa
        while corrente is not None:
            ret.aggiungi_in_testa(corrente.info)
            corrente = corrente.successivo
        return ret
    
    def converti_in_lista_semplice(self):
        ret = []
        corrente = self._testa
        while corrente is not None:
            ret.append(corrente.info)
            corrente = corrente.successivo
        return ret
    
    def indice_di(self, valore):
        i = 0
        corrente = self._testa
        while corrente is not None:
            if corrente.info == valore:
                return i
            corrente = corrente.successivo
            i += 1
        return -1
    
    def _conta_da(self, valore, nodo):
        if nodo is None:
            return 0
        if nodo.info == valore:
            return 1 + self._conta_da(valore, nodo.successivo)
        return self._conta_da(valore, nodo.successivo)
    
    def conta(self, valore):
        return self._conta_da(valore, self._testa)
    
    def _somma_da(self, nodo):
        if nodo is None:
            return 0
        return nodo.info + self._somma_da(nodo.successivo)
    
    def somma(self):
        return self._somma_da(self._testa)
    
    def _minimo_da(self, nodo):
        if nodo is self._coda:
            return nodo.info
        return min(nodo.info, self._minimo_da(nodo.successivo))
    
    def minimo(self):
        if self.e_vuota():
            raise Exception('Lista vuota.')
        return self._minimo_da(self._testa)
    
    def _massimo_da(self, nodo):
        if nodo is self._coda:
            return nodo.info
        return max(nodo.info, self._massimo_da(nodo.successivo))
    
    def massimo(self):
        if self.e_vuota():
            raise Exception('Lista vuota.')
        return self._massimo_da(self._testa)
    
    ### USO IN MODALITA' LIFO ###
    
    def push(self, valore):
        self.aggiungi_in_testa(valore)
    
    def top(self):
        if self.e_vuota():
            raise Exception('Lista vuota.')
        return self._testa.info
    
    def pop(self):
        if self.e_vuota():
            raise Exception('Lista vuota.')
        ret = self._testa.info
        self.rimuovi_testa()
        return ret
    
    ### USO IN MODALITA' FIFO ###
    
    def enqueue(self, valore):
        self.aggiungi_in_coda(valore)
        
    def peek(self):
        return self.top()
    
    def dequeue(self):
        return self.pop()
    
    ### METODI DUNDER ###
    
    def __repr__(self):
        ret = '['
        corrente = self._testa
        while corrente is not None:
            ret += str(corrente)
            if corrente is not self._coda:
                ret += ' -> '
            corrente = corrente.successivo
        ret += ']'
        return ret

    def __len__(self):
        return self._lunghezza
        
    def __eq__(self, other):
        if other is None or not isinstance(other, ListaConcatenata):
            return False
        if other is self:
            return True
        if self._lunghezza != other._lunghezza:
            return False
        corrente = self._testa
        corrente_o = other._testa
        while corrente is not None:
            if corrente.info != corrente_o.info:
                return False
            corrente = corrente.successivo
            corrente_o = corrente_o.successivo
        return True
    
    def __getitem__(self, i):
        if i < 0 or i > self._lunghezza - 1:
            raise IndexError('Indice non valido.')
        corrente = self._testa
        for _ in range(i):
            corrente = corrente.successivo
        return corrente.info
    
    def __contains__(self, valore):
        return self.indice_di(valore) != -1
    
    def __iter__(self):
        return Iteratore(self)
    
class Iteratore:
    def __init__(self, lista):
        self._corrente = lista._testa
    
    def __next__(self):
        if self._corrente is None:
            raise StopIteration('Non ci sono altri elementi.')
        ret = self._corrente.info
        self._corrente = self._corrente.successivo
        return ret
    
    def finito(self):
        return self._corrente is None

    