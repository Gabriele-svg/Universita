def strStr(haystack, needle):
    if len(needle) > len(haystack): #eliminiamo subito un caso
        return -1
    l = len(needle) #lunghezza della stringa piu piccola
    j = 0 #indice della stringa più grande
    while j + l <= len(haystack): #facciamo arrivare l'indice j all'ultimo punto dove possiamo controllare un'intera sottoparola
        c = 0
        sotto_indice = j #creiamo un sottoindice per scorrere la sotto parte della stringa inferiore
        for i in range(0, l): #scorriamo la stringa piu piccola
            if needle[i] == haystack[sotto_indice]: #controlliamo se i caratteri sono uguali
                c += 1
            sotto_indice += 1
        if c == l:
            return sotto_indice - l
        j += 1
    return -1


print(strStr('abc', 'c'))

