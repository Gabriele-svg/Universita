import listaconcatenata

class Nodo:
    def __init__(self, info):
        self.info = info
        self.figlio_sinistro = None
        self.figlio_destro = None
    
    def __repr__(self):
        return str(self.info)
    
class AlberoBinarioRicerca:
    def __init__(self, albero = None):
        self._inizializza()
        if albero is not None:
            self._card = albero._card
            self._radice = self._copia_ric(albero._radice)

    def _copia_ric(self, nodo):
        if nodo is None:
            return None
        copia = Nodo(nodo.info)
        copia.figlio_sinstro = self.copia_ric(nodo.figlio_sinistro)
        copia.figlio_destro = self.copia_ric(nodo.figlio_destro)
        return copia
    
    def _inizializza(self):
        self._card = 0 #cardinalità
        self._radice = None

    def svuota(self):
        self._inizializza()

    def e_vuoto(self):
        return self._card == 0
    
    def aggiungi(self, valore):
        self._radice = self._aggiungi_da(valore, self._radice)
        self._card += 1

    #restituisco il nodo modificato in modo che il sottoalbero radicato nel nodo
    #contenga il valore
    def _aggiungi_da(self, valore, nodo):
        if nodo is None:
            return Nodo(valore)
        else:
            if valore <= nodo.info:
                nodo.figlio_sinistro = self._aggiungi_da(valore, nodo.figlio_sinistro)
            else:
                nodo.figlio_destro = self._aggiungi_da(valore, nodo.figlio_destro)
            return nodo
    
    def converti_in_lista_semplice(self):
        return self._converti_in_lista_semplice_da(self._radice)

    def _converti_in_lista_semplice_da(self, nodo):
        if nodo is None:
            return []
        ret = self._converti_in_lista_semplice_da(nodo.figlio_sinistro)
        ret.append(nodo.info)
        ret.extend(self._converti_in_lista_semplice_da(nodo.figlio_destro))
    
    def calcolo_minimo(self): #minimo per albero di ricerca ordinata
        if self.e_vuoto():
            raise Exception('Albero vuoto.')
        self._calcolo_minimo_da(self._radice)

    def _calcolo_minimo_da(self, nodo):
        if nodo.figlio_sinistro is None:
            return nodo.info
        else:
            return self._calcolo_minimo_da(nodo.figlio_sinistro)
        
    def calcolo_massimo(self): #massimo per albero di ricerca ordinata
        if self.e_vuoto():
            raise Exception('Albero vuoto.')
        self._calcolo_massimo_da(self._radice)

    def _calcolo_massimo_da(self, nodo):
        if nodo.figlio_destro is None:
            return nodo.info
        else:
            return self._calcolo_massimo_da(nodo.figlio_destro)
    
    def conta_occorrenze(self, valore):
        return self._conta_occorrenze_da(self._radice)

    def _conta_occorrenze_da(self, nodo, valore):
        if nodo is None:
            return 0 
        c = 0
        if nodo.info == valore:
            c = 1
        if nodo.info < valore:
            c += self.conta_occorrenze_da(self.figlio_destro, valore)
        else:
            c += self.conta_occorrenze_da(self.figlio_sinistro, valore)
        return c
    
    def visita_per_livelli(self):
        ret = []
        coda = listaconcatenata.ListaConcatenata()
        coda.enqueue(self._radice)
        while not coda.e_vuota():
            nodo = coda.dequeue()
            ret.append(nodo.info)
            if nodo.figlio_sinistro is not None:
                coda.enqueue(nodo.figlio_sinistro)
            if nodo.figlio_destro is not None:
                coda.enqueue(nodo.figlio_destro)
        return ret
    
    def e_bilanciato(self):
        (b, _) = self._calcolo_bilanciamento(self._radice)
        return b
    
    def profondita(self):
        (_, prof) =  self._calcolo_bilanciamento(self._radice)
        return prof

    def _calcolo_bilanciamento(self, nodo):
        if nodo is None:
            return (True, 0)
        (bilanciato_sx, profondita_sx) = self._calcolo_bilanciamento(nodo.figlio_sinistro)
        (bilanciato_dx, profondita_dx) = self._calcolo_bilanciamento(nodo.figlio_destro)
        profondita = max(profondita_sx, profondita_dx) + 1
        bilanciato = bilanciato_sx and bilanciato_dx and abs(profondita_sx - profondita_dx) <= 1
        return (bilanciato, profondita)

    def minimo_iterativo(self):
        corrente = self._radice
        while corrente.figlio_sinistro is not None:
            corrente = corrente.figlio_sinistro
        return corrente
    
    def massimo_iterativo(self):
        corrente = self._radice
        while corrente.figlio_destro is not None:
            corrente = corrente.figlio_destro
        return corrente
    
    def visita_infissa_iterativa(self):
        pila = listaconcatenata.ListaConcatenata()
        pila.push(self._radice)
        ret = []
        while not pila.e_vuota():
            nodo = pila.top()
            if nodo.figlio_sinistro is not None and nodo.figlio_sinistro.info not in ret:
                pila.push(nodo.figlio_sinistro)
            else:
                ret.append(pila.pop().info)
                if nodo.figlio_destro is not None:
                    pila.push(nodo.figlio_destro)
        return ret
    
    def rimuovi(self, valore):
        self._radice = self._rimuovi_ric(valore, self._radice)
    
    def _rimuovi_ric(self, valore, nodo):
        if nodo is None:
            return None
        if valore < nodo.info:
            nodo.figlio_sinistro = self._rimuovi_ric(valore, nodo.figlio_sinistro)
        elif valore > nodo.info:
            nodo.figlio_destro = self._rimuovi_ric(valore, nodo.figlio_destro)
        else:
            if nodo.figlio_sinistro is None:
                return nodo.figlio_destro
            elif nodo.figlio_destro is None:
                return nodo.figlio_sinistro
            nodo_minimo_info = self._calcolo_minimo_da(nodo.figlio_destro)
            nodo.info = nodo.minimo_info
            nodo.figlio_destro = self._rimuovi_ric(nodo_minimo_info, nodo.figlio_destro)
            return nodo
        
    def verifica_due_nodi(self):
        if self.radice is None:
            return False
        else:
            return self.verifica_nodi_validi(self._radice, 1) >= 2
        
    def verifica_nodi_validi(self, nodo, livello):
        if nodo is None:
            return 0
        if (nodo.info + livello) < 0:
            return 1 + self.verifica_nodi_validi(nodo.figlio_sinistro, livello + 1) + self.verifica_nodi_validi(self.figlio_destro, livello + 1)
        else:
            return self.verifica_nodi_validi(nodo.figlio_sinistro, livello + 1) + self.verifica_nodi_validi(self.figlio_destro, livello + 1)

      
    def __contains__(self, valore):
        return self._contiene_da(valore, self._radice)

    def _contiene_da(self, valore, nodo):
        if nodo is None:
            return False
        elif nodo.info == valore:
            return True
        elif nodo.info <= valore:
            return self._contiene_da(valore, nodo.figlio_sinistro)
        else:
            return self.contiene_da(valore, nodo.figlio_destro)

    def __len__(self):
        return self._card

    def __repr__(self):
        ret = '< '
        ret += self._converti_in_stringa_da(self._radice)
        ret += '>'
        return ret
    
    def _converti_in_stringa_da(self, nodo):
        if nodo is None:
            return ''
        else:
            ret = self._converti_in_stringa_da(nodo.figlio_sinistro)
            ret += f'{nodo} '
            ret += self._converti_in_stringa_da(nodo.figlio_destro)
            return ret

    def __eq__(self, other):
        if other is None or not isinstance(other, AlberoBinarioRicerca):
            return False
        if other is self:
            return True
        if self._card != other._card:
            return False
        return self.converti_in_lista_semplice() == other.converti_in_lista_semplice()
    
if __name__ == '__main__':
    albero = AlberoBinarioRicerca()
    albero.aggiungi(8)
    albero.aggiungi(3)
    albero.aggiungi(1)
    albero.aggiungi(6)
    albero.aggiungi(5)
    albero.aggiungi(4)
    albero.aggiungi(7)
    albero.aggiungi(10)
    albero.aggiungi(9)
    albero.aggiungi(12)
    albero.aggiungi(13)
    print(albero)
    albero.rimuovi(1)
    print(albero)