class Node:
    def __init__(self, value):
        self.value = value
        self.next_address = None

    def __repr__(self):
        return str(self.value)

class LinkedList: #creando una classe stiamo dichiarando i metodi degli oggetti che andremo a creare, per questo li richiamiamo come self.metodo()
    def __init__(self, l = None):
        self._initialize()

        if isinstance(l,list):
            ret = LinkedList()
            for element in l:
                self.add_tail(element)

        if isinstance(l, LinkedList):
            current = l._root
            while current is not None:
                self.add_tail(current.info)

    def _initialize(self):
        self._root : Node = None #root è il nome del primo nodo
        self._tail : Node = None #tail è il nome dell'ultimo nodo
        self._lenght = 0
    
    def add_tail(self, value):
        new = Node(value)
        if self.is_empty():
            self._root = new
        else:
            self._tail.next_address = new #puntiamo a tutto il nuovo nodo creato perché il puntatore punta a tutto l'address dell'oggetto
        self._tail = new
        self._lenght += 1
    
    def add_root(self, value):
        new = Node(value)
        if self.is_empty():
            self._tail = new
        new.next_address = self._root #se la lista non è nulla, prima spostiamo l'indirizzo e solo dopo modifichiamo la coda,
        self._root = new #se no non avremmo modo di raggiungere la coda 
        self._lenght += 1
    
    def remove_root(self):
        if self.is_empty():
            raise Exception('Lista vuota')
        if self._lenght == 1:
            self.empty()
        self._tail = self._tail.next_address
        self._lenght -= 1

    def remove_tail(self):
        if self.is_empty():
            raise Exception("Lista vuota")
        if self._lenght == 1:
            self.empty()
        current = self._root
        while current is not None:
            if current.next_address == self._tail:
                self._tail = current
                current.next_address = None
            current = current.next_address
        self._lenght -= 1

    def remove(self, i):
        if i < 0 or i > self._lenght:
            raise IndexError('Index not valid')
        if i == 0:
            self.remove_root()
        if i == self._lenght - 1:
            self.remove_tail()
        current = self._root
        for _ in range(i - 1):
            current = current.next_address
        current.next_address = current.next_address.next_address
        self._lentht -= 1 

    def remove_value(self, value):
        if self.is_empty():
            raise Exception('Lista vuota')
        if self._root.value == value:
            self.remove_root()
        current = self._root
        while current is not None:
            if current.next_address is not None and current.next_address.info == value:
                if current.next_address == self._root:
                    self._root = current
                current.next_address = current.next_address.next_address
                self._lentht -= 1
                return True
            current = current.next_address     
        return False 

    def add(self, value, i):
        if i < 0 or i > self._lenght:
            raise IndexError('Index not valid')
        new = Node(value)
        if i == 0:
            self.add_root(value)
        current = self._root
        for _ in range(i - 1):
            current = current.next_address
        new.next_address = current.next_address
        current.next_address = new
        lenght += 1
    
    def reverse_list(self):
        ret = LinkedList()
        current = self._root
        while current is not None:
            ret.add_root(current.value)
            current = current.next_address
        return ret

    def linked_to_list(self):
        ret = []
        current = self._root
        while current is not None:
            ret.append(current.info)
            current = current.next_address
        return ret

    def empty(self):
        self._initialize()

    def is_empty(self):
        return self._lenght == 0
    
    def index_of(self, value):
        i = 0
        current = self._root
        while current is not None:
            if current.info == value:
                return i
            current = current.next_address
            i += 1
        return -1
    
    def count_occourences(self, value): #conteggio delle occorenze in modo ricorsivo
        return self._count_from(value, self._root)

    def _count_from(self, value, node): #conta quante volte appare il valore dal nodo dato
        if node is None:
            return 0
        if node.info == value:
            return 1 + self.count_from(value, node.next_address)
        if node.info != value:
            return self._count_from(value, node._next_address)

    def sum_value_occourences(self, value): #somma di tutte le occorrenze di un valore in modo ricorsivo
        return self._count_from(value, self._root)

    def _sum_from(self, value, node): #somma a partire da un nodo
        if node is None:
            return 0
        if node.info == value:
            return value + self._sum_from(value, node.next_address)
        if node.info != value:
            return self._sum_from(value, node.next_address)
    
    ###USO IN MODALITA' LIFO###
    
    def push(self, value):
        self.add_root(value)

    def top(self):
        if self._lenght == 0:
            raise Exception('Sa cazz i lista un tena nente')
        return str(self._root)
    
    def pop(self):
        if self._lenght == 0:
            raise Exception('Sa cazz i lista un tena nente')
        ret = self._root
        self.remove_root()
        return str(ret)  
    
    ###USO IN MODALITA' FIFO###

    def enqueue(self, value):
        self.add_tail(value)

    def peek(self):
        return self.top()

    def dequeue(self):
        if self._lenght == 0:
            raise Exception('Sa cazz i lista un tena nente')
        ret = self._root
        self.remove_root()
        return str(ret)  

    def __repr__(self):
        ret = '['
        current = self._root
        while(current is not None): #non abbiamo una struttura tutta unita dunque non ci sono indici, per arrivare alla fine verifichiamo quando superiamo l'ultimo nodo e arriviamo in none
            ret += str(current) #diamo il valore da aggiungere, usiamo solo current e non las.value perché il costrutture usa implicitamente il metodo __repr__ dell'oggetto 
            if current is not self._tail:
                ret += ' -> '
            current = current.next_address
        ret += ']'
        return ret
    
    def __len__(self):
        return self._lenght
    
    def __contains__(self, value):
        return self.index_of(self, value) != -1
    
    def __eq__(self, other):
        if other is None or not isinstance(other, LinkedList):
            return False
        if other is self:
            return True
        
        if self._lenght != other._lenght:
            return False
        current1 = self._root
        current2 = other._root

        while current1 is not None:
            if current1.info != current2.info:
                return False
            current1 = current1.next_address
            current2 = current2.next_address
        return True
    
    def __getitem__(self, i): #sconsigliato da usare per via del costo
        if i < 0 or i > self._lenght - 1:
            raise IndexError('Indice non valido')
        current = self._root
        for _ in range(i):
            current = current.next_address
        return current.info

    def __iter__(self):
        return Iterator(self)
    
class Iterator: #gli iteratori si usano per rendere delle sequenze/ strutture dati iterabili 
    def __init__(self, sequence):
        self._sequence = sequence
        self._current = sequence._root

    def __iter__(self):
        return self
    
    def __next__(self): #per il metodo next, raiso l'eccezione stop iteration se il nodo che stiamo analizzando supera i limiti della linked list
        if self.finished():
            raise StopIteration
        ret = self._current.value #prendiamo il valore del nodo corrente per restituirlo
        self._current = self._current.next_address #mandiamo avanti il corrente
        return ret #il metodo dunder next necessita di un valore di ritorno 

    def finished(self):
        if self._current is None:
            return True

if __name__ == '__main__':
    lista = LinkedList([1, 2, 3, 4, 5, 6, 7, 8, 9])
    print(lista)
    for elemento in lista:
        print(elemento)