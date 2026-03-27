class Persona:
    def __init__(self, nome, cognome, anno_nascita):
        self._nome = nome
        self._cognome = cognome
        self._anno_nascita = anno_nascita
    
    def get_nome(self):
        return self._nome
    
    def get_cognome(self):
        return self._cognome
    
    def get_anno_nascita(self):
        return self._anno_nascita
    
    def e_giovane(self):
        return self._anno_nascita >= 1995
        
    def __repr__(self):
        return f'{self._nome} {self._cognome} nato nel {self._anno_nascita}'
    
    def __eq__(self, other):
        if other is None or not isinstance(other, Persona):
            return False
        if other is self:
            return True
        return self._nome == other._nome and self._cognome == other._cognome and self._anno_nascita == other._anno_nascita
    
class Comitiva:
    def __init__(self):
        self._partecipanti = []
    
    def aggiungi_partecipante(self, p):
        self._partecipanti.append(p)
    
    def rimuovi_partecipante(self, p):
        self._partecipanti.remove(p)
    
    def __repr__(self):
        return f'Comitiva: {self._partecipanti}'
    
    def __len__(self):
        return len(self._partecipanti)
    
    def __getitem__(self, indice):
        return self._partecipanti[indice]
    
    def __contains__(self, persona):
        return persona in self._partecipanti
    
    def __eq__(self, other):
        if other is None or not isinstance(other, Comitiva):
            return False
        if other is self:
            return True
        return self._partecipanti == other._partecipanti