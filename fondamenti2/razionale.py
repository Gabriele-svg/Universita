class Razionale:
    def __init__(self, numeratore = 0, denominatore = 1):
        if denominatore == 0:
            raise ZeroDivisionError('Impossibile inserire zero come denominatore')
        self._numeratore = numeratore
        self._denominatore = denominatore
        # Denominatore sempre positivo
        if self._denominatore < 0:
            self._numeratore *= -1
            self._denominatore *= -1
        # Sempre ridotto ai minimi termini
        self._semplifica()
    
    def _semplifica(self):
        if self._numeratore == 0:
            self._denominatore = 1
            return
        x = abs(self._numeratore)
        y = self._denominatore
        m = 1
        for d in range(min(x, y), 1, -1):
            if x % d == 0 and y % d == 0:
                m = d
                break 
        self._numeratore //= m
        self._denominatore //= m
    
    def get_numeratore(self):
        return self._numeratore
    
    def get_denominatore(self):
        return self._denominatore
    
    def reciproco(self):
        return Razionale(self._denominatore, self._numeratore)
    
    def __repr__(self):
        ret = str(self._numeratore)
        if self._denominatore != 1:
            ret += f'/{self._denominatore}'
        return ret
    
    def __eq__(self, other):
        if other is None or not isinstance(other, Razionale):
            return False
        if other is self:
            return True
        return self._numeratore == other._numeratore and self._denominatore == other._denominatore
        
    def __float__(self):
        return self._numeratore / self._denominatore
    
    def __abs__(self):
        if self._numeratore >= 0:
            return self
            # Se gli oggetti fossero mutabili:
            # return Razionale(self._numeratore, self._denominatore)
        return Razionale(- self._numeratore, self._denominatore)
    
    def __neg__(self):
        return Razionale(- self._numeratore, self._denominatore)
    
    def __add__(self, other):
        return Razionale(self._numeratore * other._denominatore 
                         + other._numeratore * self._denominatore, 
                         self._denominatore * other._denominatore)
    
    def __sub__(self, other):
        return self + (- other)

    def __mul__(self, other):
        return Razionale(self._numeratore * other._numeratore,
                         self._denominatore * other._denominatore)
        
    def __truediv__(self, other):
        return self * other.reciproco()
    
    def __lt__(self, other):
        sinistra = self._numeratore * other._denominatore
        destra = other._numeratore * self._denominatore
        return sinistra < destra
    
    def __gt__(self, other):
        return other < self
    
    def __le__(self, other):
        return not self > other
    
    def __ge__(self, other):
        return not self < other
    

if __name__ == '__main__': # questa variabile __name__ viene importato automaticamente come attributo del modulo
    print('Sono il modulo sui razionali')