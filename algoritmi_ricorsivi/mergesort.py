def merge_sort(lista : list):
    l = len(lista)
    if l <= 1:
        return lista
    sinistra = lista[0 : l // 2]
    destra = lista[l // 2 : ]
    return merge(merge_sort(sinistra), merge_sort(destra))

def merge(sinistra, destra):
    ret = []
    i1 = 0
    i2 = 0
    while i1 < len(sinistra) and i2 < len(destra):
        if sinistra[i1] <= destra[i2]:
            ret.append(sinistra[i1])
            i1 += 1
        elif destra[i2] < sinistra[i1]:
            ret.append(destra[i2])
            i2 += 1
    ret.extend(sinistra[i1 : ])
    ret.extend(destra[i2 : ])
    return ret
