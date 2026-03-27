class Automa:
    def __init__(self):
        self.stato = 0

    def _transizione(self, simbolo):
        match self.stato:
            case 0:
                if simbolo == 'a':
                    self.stato = 1
                else:
                   self.stato = 2
            case 1:
                if simbolo == 'b':
                    self.stato = 3
                else:
                    self.stato = 2
            case 3:
                if simbolo == 'b':
                    self.stato = 3
                if simbolo == 'c':
                    self.stato = 4
                else:
                    self.stato = 2
            case 4:
                if simbolo == 'c':
                    self.stato = 5
                else:
                    self.stato = 2
            case 5:
                self.stato = 2

    def riconosci(self,stringa):
        self.stato = 0
        for simbolo in stringa:
            self._transizione(simbolo)
        return self.stato == 5
        