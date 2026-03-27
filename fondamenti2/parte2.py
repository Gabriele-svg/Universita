import pygame
import sympy as sp
import scipy

x = sp.sympify('x') #per non mettere gli apici dobbiamo fare il sympify di una lettera

f_2 = sp.sympify(x * x**2)

print(f_2)

f_3 = sp.expand((x - 1) * (x + 1))

print(f_3)

f_4 = sp.solve(x ** 2 + 6 + x - 3)

print(f_4)

f_5 = sp.diff(x ** 2 + x ** 3 + 1)

print(f_5)


f = x ** 2 * sp.cos(x) + 2*x*sp.sin(x) + 2*sp.cos(x)

sp.plot(f)
