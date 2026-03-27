import razionale

def rapporto_sequenza_fibonacci(n):
    a = 0
    b = 1
    for _ in range(n):
        c = a + b
        a = b
        b = c
        print(f'{c}\n')
        rap = razionale.Razionale(b, a)
        print(f'{float(rap)}\n \n')


rapporto_sequenza_fibonacci(5)